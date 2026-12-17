package com.example.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.GiftCatalog
import com.example.model.CartItem
import com.example.model.CheckoutFormState
import com.example.model.DrawerStep
import com.example.model.GiftProduct
import com.example.model.Occasion
import com.example.model.PaymentMethod
import com.example.model.PlacedOrder
import com.example.model.PriceTier
import com.example.model.ShopConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import org.json.JSONArray
import org.json.JSONObject
import kotlin.math.roundToInt
import kotlin.random.Random

class BoutiqueViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = application.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val allProducts: List<GiftProduct> = GiftCatalog.products

    private val _selectedOccasion = MutableStateFlow(Occasion.ALL)
    val selectedOccasion: StateFlow<Occasion> = _selectedOccasion.asStateFlow()

    private val _priceRange = MutableStateFlow(MIN_PRICE..MAX_PRICE)
    val priceRange: StateFlow<ClosedFloatingPointRange<Float>> = _priceRange.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedProductId = MutableStateFlow<String?>(null)
    val selectedProduct: StateFlow<GiftProduct?> = _selectedProductId
        .map { id -> allProducts.find { it.id == id } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = null
        )

    private val _cartItems = MutableStateFlow<List<CartItem>>(loadCartFromPrefs())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    private val _isCartDrawerOpen = MutableStateFlow(false)
    val isCartDrawerOpen: StateFlow<Boolean> = _isCartDrawerOpen.asStateFlow()

    private val _drawerStep = MutableStateFlow(DrawerStep.BAG)
    val drawerStep: StateFlow<DrawerStep> = _drawerStep.asStateFlow()

    private val _checkoutForm = MutableStateFlow(CheckoutFormState())
    val checkoutForm: StateFlow<CheckoutFormState> = _checkoutForm.asStateFlow()

    private val _lastPlacedOrder = MutableStateFlow<PlacedOrder?>(null)
    val lastPlacedOrder: StateFlow<PlacedOrder?> = _lastPlacedOrder.asStateFlow()

    val filteredProducts: StateFlow<List<GiftProduct>> = combine(
        _selectedOccasion,
        _priceRange,
        _searchQuery
    ) { occasion, range, query ->
        val minVal = range.start.roundToInt()
        val maxVal = range.endInclusive.roundToInt()
        val trimmed = query.trim().lowercase()

        allProducts.filter { product ->
            val matchesOccasion = occasion == Occasion.ALL || product.occasions.contains(occasion)
            val matchesPrice = product.priceInr in minVal..maxVal
            val matchesQuery = trimmed.isEmpty() ||
                product.name.lowercase().contains(trimmed) ||
                product.tagline.lowercase().contains(trimmed) ||
                product.occasions.any { it.label.lowercase().contains(trimmed) }
            matchesOccasion && matchesPrice && matchesQuery
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = allProducts
    )

    val cartItemCount: StateFlow<Int> = _cartItems
        .map { items -> items.sumOf { it.quantity } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = _cartItems.value.sumOf { it.quantity }
        )

    val cartSubtotalInr: StateFlow<Int> = _cartItems
        .map { items -> items.sumOf { it.lineTotalInr } }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = _cartItems.value.sumOf { it.lineTotalInr }
        )

    val deliveryFeeInr: StateFlow<Int> = cartSubtotalInr
        .map { subtotal ->
            if (subtotal == 0 || subtotal >= ShopConfig.FREE_DELIVERY_THRESHOLD_INR) 0
            else ShopConfig.STANDARD_DELIVERY_FEE_INR
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = 0
        )

    val cartGrandTotalInr: StateFlow<Int> = combine(cartSubtotalInr, deliveryFeeInr) { sub, fee ->
        sub + fee
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = 0
    )

    fun selectOccasion(occasion: Occasion) {
        _selectedOccasion.value = occasion
    }

    fun updatePriceRange(range: ClosedFloatingPointRange<Float>) {
        val clampedStart = range.start.coerceIn(MIN_PRICE, MAX_PRICE)
        val clampedEnd = range.endInclusive.coerceIn(clampedStart, MAX_PRICE)
        _priceRange.value = clampedStart..clampedEnd
    }

    fun selectPriceTier(tier: PriceTier) {
        _priceRange.value = tier.range
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun resetFilters() {
        _selectedOccasion.value = Occasion.ALL
        _priceRange.value = MIN_PRICE..MAX_PRICE
        _searchQuery.value = ""
    }

    fun openProduct(productId: String) {
        _selectedProductId.value = productId
    }

    fun closeProduct() {
        _selectedProductId.value = null
    }

    fun addToCart(
        product: GiftProduct,
        quantity: Int = 1,
        customMessage: String = ""
    ) {
        val cleanMessage = customMessage.trim()
        _cartItems.update { current ->
            val existingIndex = current.indexOfFirst {
                it.product.id == product.id && it.customMessage == cleanMessage
            }
            val updated = if (existingIndex >= 0) {
                current.toMutableList().apply {
                    val existing = this[existingIndex]
                    this[existingIndex] = existing.copy(
                        quantity = (existing.quantity + quantity).coerceAtMost(20)
                    )
                }
            } else {
                current + CartItem(
                    id = "${product.id}_${System.nanoTime()}",
                    product = product,
                    quantity = quantity.coerceIn(1, 20),
                    customMessage = cleanMessage
                )
            }
            saveCartToPrefs(updated)
            updated
        }
    }

    fun updateCartQuantity(itemId: String, delta: Int) {
        _cartItems.update { current ->
            val updated = current.mapNotNull { item ->
                if (item.id == itemId) {
                    val nextQty = item.quantity + delta
                    if (nextQty <= 0) null else item.copy(quantity = nextQty.coerceAtMost(20))
                } else {
                    item
                }
            }
            saveCartToPrefs(updated)
            updated
        }
    }

    fun updateCartItemMessage(itemId: String, newMessage: String) {
        _cartItems.update { current ->
            val updated = current.map { item ->
                if (item.id == itemId) item.copy(customMessage = newMessage.trim()) else item
            }
            saveCartToPrefs(updated)
            updated
        }
    }

    fun removeCartItem(itemId: String) {
        _cartItems.update { current ->
            val updated = current.filterNot { it.id == itemId }
            saveCartToPrefs(updated)
            updated
        }
    }

    fun openCartDrawer(startAtCheckout: Boolean = false) {
        _drawerStep.value = if (startAtCheckout && _cartItems.value.isNotEmpty()) {
            DrawerStep.CHECKOUT
        } else {
            DrawerStep.BAG
        }
        _isCartDrawerOpen.value = true
    }

    fun closeCartDrawer() {
        _isCartDrawerOpen.value = false
        if (_drawerStep.value == DrawerStep.CONFIRMED) {
            _drawerStep.value = DrawerStep.BAG
        }
    }

    fun goToCheckout() {
        if (_cartItems.value.isNotEmpty()) {
            _drawerStep.value = DrawerStep.CHECKOUT
        }
    }

    fun backToBag() {
        _drawerStep.value = DrawerStep.BAG
    }

    fun updateFullName(value: String) {
        _checkoutForm.update { it.copy(fullName = value, nameError = null) }
    }

    fun updatePhone(value: String) {
        val filtered = value.filter { it.isDigit() || it == '+' || it == ' ' }.take(15)
        _checkoutForm.update { it.copy(phone = filtered, phoneError = null) }
    }

    fun updateAddress(value: String) {
        _checkoutForm.update { it.copy(address = value, addressError = null) }
    }

    fun selectPaymentMethod(method: PaymentMethod) {
        _checkoutForm.update { it.copy(paymentMethod = method) }
    }

    fun updateUpiId(value: String) {
        _checkoutForm.update { it.copy(upiId = value) }
    }

    fun submitOrder(): Boolean {
        val form = _checkoutForm.value
        val nameTrimmed = form.fullName.trim()
        val digitsOnly = form.phone.filter { it.isDigit() }
        val addressTrimmed = form.address.trim()

        val nameErr = if (nameTrimmed.length < 2) "Please enter recipient's full name" else null
        val phoneErr = if (digitsOnly.length < 10) "Enter a valid 10-digit mobile number" else null
        val addressErr = if (addressTrimmed.length < 8) "Enter complete delivery street & landmark" else null

        if (nameErr != null || phoneErr != null || addressErr != null) {
            _checkoutForm.update {
                it.copy(nameError = nameErr, phoneError = phoneErr, addressError = addressErr)
            }
            return false
        }

        val currentItems = _cartItems.value
        if (currentItems.isEmpty()) return false

        val subtotal = currentItems.sumOf { it.lineTotalInr }
        val fee = if (subtotal >= ShopConfig.FREE_DELIVERY_THRESHOLD_INR) 0 else ShopConfig.STANDARD_DELIVERY_FEE_INR
        val total = subtotal + fee

        val order = PlacedOrder(
            orderId = "LB-${Random.nextInt(1000, 9999)}",
            customerName = nameTrimmed,
            phone = form.phone.trim(),
            address = addressTrimmed,
            paymentMethod = form.paymentMethod,
            itemCount = currentItems.sumOf { it.quantity },
            totalInr = total,
            summaryLines = currentItems.map { item ->
                val notePart = if (item.customMessage.isNotBlank()) " [Note: \"${item.customMessage}\"]" else ""
                "${item.quantity}× ${item.product.name}$notePart"
            }
        )

        _lastPlacedOrder.value = order
        _cartItems.value = emptyList()
        saveCartToPrefs(emptyList())
        _checkoutForm.value = CheckoutFormState(paymentMethod = form.paymentMethod)
        _drawerStep.value = DrawerStep.CONFIRMED
        return true
    }

    private fun saveCartToPrefs(items: List<CartItem>) {
        val array = JSONArray()
        items.forEach { item ->
            val obj = JSONObject().apply {
                put("id", item.id)
                put("productId", item.product.id)
                put("quantity", item.quantity)
                put("customMessage", item.customMessage)
            }
            array.put(obj)
        }
        prefs.edit().putString(KEY_CART_JSON, array.toString()).apply()
    }

    private fun loadCartFromPrefs(): List<CartItem> {
        val raw = prefs.getString(KEY_CART_JSON, null) ?: return emptyList()
        return try {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    val productId = obj.getString("productId")
                    val product = allProducts.find { it.id == productId } ?: continue
                    add(
                        CartItem(
                            id = obj.optString("id", "${productId}_$i"),
                            product = product,
                            quantity = obj.optInt("quantity", 1).coerceIn(1, 20),
                            customMessage = obj.optString("customMessage", "")
                        )
                    )
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    companion object {
        const val MIN_PRICE = 500f
        const val MAX_PRICE = 6000f
        private const val PREFS_NAME = "bloom_ribbon_cart_prefs"
        private const val KEY_CART_JSON = "saved_cart_items"
    }
}
