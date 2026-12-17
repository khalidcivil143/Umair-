package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.Occasion
import com.example.model.ShopConfig
import com.example.ui.components.BoutiqueTopBar
import com.example.ui.components.CartDrawerOverlay
import com.example.ui.components.GiftProductCard
import com.example.ui.components.OccasionAndPriceFilterSection
import com.example.ui.components.ProductDetailScreen
import com.example.ui.components.ShopFooter
import com.example.ui.components.StorefrontHeroBanner
import com.example.ui.theme.BloomRibbonTheme
import com.example.util.IntentHelper
import com.example.viewmodel.BoutiqueViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BloomRibbonTheme {
                BloomRibbonApp()
            }
        }
    }
}

@Composable
fun BloomRibbonApp(
    viewModel: BoutiqueViewModel = viewModel()
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val gridState = rememberLazyGridState()

    val selectedOccasion by viewModel.selectedOccasion.collectAsStateWithLifecycle()
    val priceRange by viewModel.priceRange.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val filteredProducts by viewModel.filteredProducts.collectAsStateWithLifecycle()
    val selectedProduct by viewModel.selectedProduct.collectAsStateWithLifecycle()
    val cartItems by viewModel.cartItems.collectAsStateWithLifecycle()
    val cartItemCount by viewModel.cartItemCount.collectAsStateWithLifecycle()
    val subtotalInr by viewModel.cartSubtotalInr.collectAsStateWithLifecycle()
    val deliveryFeeInr by viewModel.deliveryFeeInr.collectAsStateWithLifecycle()
    val grandTotalInr by viewModel.cartGrandTotalInr.collectAsStateWithLifecycle()
    val isCartDrawerOpen by viewModel.isCartDrawerOpen.collectAsStateWithLifecycle()
    val drawerStep by viewModel.drawerStep.collectAsStateWithLifecycle()
    val checkoutForm by viewModel.checkoutForm.collectAsStateWithLifecycle()
    val lastPlacedOrder by viewModel.lastPlacedOrder.collectAsStateWithLifecycle()

    fun showNotice(message: String) {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(message)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        val currentProduct = selectedProduct
        if (currentProduct != null) {
            ProductDetailScreen(
                product = currentProduct,
                cartItemCount = cartItemCount,
                onBack = { viewModel.closeProduct() },
                onOpenCart = { viewModel.openCartDrawer() },
                onAddToBag = { qty, customNote ->
                    viewModel.addToCart(currentProduct, qty, customNote)
                    viewModel.openCartDrawer()
                },
                onOrderViaWhatsApp = { qty, customNote ->
                    val message = IntentHelper.buildWhatsAppProductMessage(
                        product = currentProduct,
                        quantity = qty,
                        customMessage = customNote,
                        occasion = selectedOccasion
                    )
                    val opened = IntentHelper.openWhatsApp(context, message)
                    if (!opened) {
                        showNotice("WhatsApp not installed—order details copied to clipboard!")
                    }
                }
            )
        } else {
            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                topBar = {
                    BoutiqueTopBar(
                        cartItemCount = cartItemCount,
                        searchQuery = searchQuery,
                        onSearchQueryChange = viewModel::updateSearchQuery,
                        onOpenCart = { viewModel.openCartDrawer() },
                        onBrandClick = {
                            scope.launch { gridState.animateScrollToItem(0) }
                        }
                    )
                }
            ) { innerPadding ->
                LazyVerticalGrid(
                    state = gridState,
                    columns = GridCells.Adaptive(minSize = 290.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(top = 8.dp, bottom = 0.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        StorefrontHeroBanner(
                            onShopCongratulations = {
                                viewModel.selectOccasion(Occasion.CONGRATULATIONS)
                                scope.launch { gridState.animateScrollToItem(1) }
                            },
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                    }

                    item(span = { GridItemSpan(maxLineSpan) }) {
                        OccasionAndPriceFilterSection(
                            selectedOccasion = selectedOccasion,
                            priceRange = priceRange,
                            resultCount = filteredProducts.size,
                            onSelectOccasion = viewModel::selectOccasion,
                            onPriceRangeChange = viewModel::updatePriceRange,
                            onSelectPriceTier = viewModel::selectPriceTier,
                            onResetFilters = viewModel::resetFilters
                        )
                    }

                    if (filteredProducts.isEmpty()) {
                        item(span = { GridItemSpan(maxLineSpan) }) {
                            EmptyFilterState(
                                onResetFilters = viewModel::resetFilters,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
                            )
                        }
                    } else {
                        items(
                            items = filteredProducts,
                            key = { it.id }
                        ) { product ->
                            GiftProductCard(
                                product = product,
                                onOpenProduct = { viewModel.openProduct(product.id) },
                                onQuickAdd = {
                                    viewModel.addToCart(
                                        product = product,
                                        quantity = 1,
                                        customMessage = product.suggestedMessages.firstOrNull().orEmpty()
                                    )
                                    showNotice("Added ${product.name} to your gift bag")
                                },
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                        }
                    }

                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Column(modifier = Modifier.padding(top = 12.dp)) {
                            ShopFooter(
                                onNavigateOccasion = { occasion ->
                                    viewModel.selectOccasion(occasion)
                                    scope.launch { gridState.animateScrollToItem(1) }
                                },
                                onOpenCart = { viewModel.openCartDrawer() },
                                onOpenCheckout = {
                                    if (cartItems.isEmpty()) {
                                        viewModel.openCartDrawer()
                                        showNotice("Add a gift to your bag to proceed to checkout")
                                    } else {
                                        viewModel.openCartDrawer(startAtCheckout = true)
                                    }
                                },
                                onPhoneClick = {
                                    val opened = IntentHelper.dialPhone(context, ShopConfig.DISPLAY_PHONE)
                                    if (!opened) showNotice("Phone number copied: ${ShopConfig.DISPLAY_PHONE}")
                                },
                                onEmailClick = {
                                    val opened = IntentHelper.sendEmail(
                                        context,
                                        ShopConfig.EMAIL,
                                        "Order Inquiry — ${ShopConfig.SHOP_NAME}"
                                    )
                                    if (!opened) showNotice("Email copied: ${ShopConfig.EMAIL}")
                                },
                                onWhatsAppClick = {
                                    val opened = IntentHelper.openWhatsApp(
                                        context,
                                        "Hello ${ShopConfig.SHOP_NAME}! I'd like assistance choosing a gift."
                                    )
                                    if (!opened) showNotice("WhatsApp greeting copied to clipboard!")
                                },
                                onSocialClick = { name, url ->
                                    val opened = IntentHelper.openUrl(
                                        context = context,
                                        url = url,
                                        copyFallbackText = url,
                                        contextLabel = "$name URL"
                                    )
                                    if (!opened) showNotice("$name link copied: $url")
                                },
                                modifier = Modifier.navigationBarsPadding()
                            )
                        }
                    }
                }
            }
        }

        // Slide-Out Cart & Checkout Drawer
        CartDrawerOverlay(
            isOpen = isCartDrawerOpen,
            drawerStep = drawerStep,
            cartItems = cartItems,
            subtotalInr = subtotalInr,
            deliveryFeeInr = deliveryFeeInr,
            grandTotalInr = grandTotalInr,
            checkoutForm = checkoutForm,
            lastPlacedOrder = lastPlacedOrder,
            onClose = viewModel::closeCartDrawer,
            onUpdateQuantity = viewModel::updateCartQuantity,
            onUpdateItemMessage = viewModel::updateCartItemMessage,
            onRemoveItem = viewModel::removeCartItem,
            onProceedToCheckout = viewModel::goToCheckout,
            onBackToBag = viewModel::backToBag,
            onNameChange = viewModel::updateFullName,
            onPhoneChange = viewModel::updatePhone,
            onAddressChange = viewModel::updateAddress,
            onPaymentMethodSelect = viewModel::selectPaymentMethod,
            onUpiIdChange = viewModel::updateUpiId,
            onPlaceOrder = {
                viewModel.submitOrder()
            },
            onShareOrderWhatsApp = { order ->
                val summary = IntentHelper.buildWhatsAppOrderSummary(order)
                val opened = IntentHelper.openWhatsApp(context, summary)
                if (!opened) {
                    showNotice("Order confirmation copied for WhatsApp!")
                }
            }
        )
    }
}

@Composable
private fun EmptyFilterState(
    onResetFilters: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(20.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(28.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.LocalFlorist,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(36.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "No gifts match these filters",
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Try widening your price range or choosing another occasion.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(14.dp))
            Button(
                onClick = onResetFilters,
                shape = RoundedCornerShape(50)
            ) {
                Text("Show All Gifts")
            }
        }
    }
}
