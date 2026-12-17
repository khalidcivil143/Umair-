package com.example.model

import androidx.annotation.DrawableRes

enum class Occasion(val label: String) {
    ALL("All Occasions"),
    CONGRATULATIONS("Congratulations"),
    BIRTHDAY("Birthday"),
    ANNIVERSARY("Anniversary"),
    WEDDING("Wedding"),
    THANK_YOU("Thank You"),
    HOUSEWARMING("Housewarming")
}

enum class PriceTier(
    val label: String,
    val range: ClosedFloatingPointRange<Float>
) {
    ALL("All Prices", 500f..6000f),
    UNDER_1500("Under ₹1,500", 500f..1500f),
    MID_1500_3000("₹1,500 – ₹3,000", 1500f..3000f),
    LUXURY_3000_PLUS("₹3,000+", 3000f..6000f)
}

enum class PaymentMethod(
    val title: String,
    val subtitle: String
) {
    UPI(
        title = "UPI Instant Pay",
        subtitle = "Google Pay, PhonePe, Paytm or any UPI ID"
    ),
    COD(
        title = "Cash on Delivery",
        subtitle = "Pay via cash or doorstep QR upon delivery"
    )
}

enum class DrawerStep {
    BAG,
    CHECKOUT,
    CONFIRMED
}

data class GiftProduct(
    val id: String,
    val name: String,
    val tagline: String,
    val description: String,
    val priceInr: Int,
    val originalPriceInr: Int? = null,
    val occasions: List<Occasion>,
    @DrawableRes val imageRes: Int,
    val badge: String? = null,
    val rating: Double,
    val reviewCount: Int,
    val deliveryInfo: String,
    val whatsInside: List<String>,
    val suggestedMessages: List<String>
)

data class CartItem(
    val id: String,
    val product: GiftProduct,
    val quantity: Int,
    val customMessage: String
) {
    val lineTotalInr: Int get() = product.priceInr * quantity
}

data class CheckoutFormState(
    val fullName: String = "",
    val phone: String = "",
    val address: String = "",
    val paymentMethod: PaymentMethod = PaymentMethod.UPI,
    val upiId: String = "",
    val nameError: String? = null,
    val phoneError: String? = null,
    val addressError: String? = null
)

data class PlacedOrder(
    val orderId: String,
    val customerName: String,
    val phone: String,
    val address: String,
    val paymentMethod: PaymentMethod,
    val itemCount: Int,
    val totalInr: Int,
    val summaryLines: List<String>
)

object ShopConfig {
    const val SHOP_NAME = "Laras Buy"
    const val SHOP_TAGLINE = "Curated Florals & Keepsake Gifting"
    const val WHATSAPP_NUMBER = "919876543210"
    const val DISPLAY_PHONE = "+91 98765 43210"
    const val EMAIL = "care@larasbuy.in"
    const val ADDRESS = "24, 12th Main Road, Indiranagar, Bengaluru 560038"
    const val HOURS = "Mon – Sun · 9:00 AM – 9:00 PM"
    const val INSTAGRAM_URL = "https://instagram.com/larasbuy.in"
    const val PINTEREST_URL = "https://pinterest.com/larasbuy"
    const val FACEBOOK_URL = "https://facebook.com/larasbuy"
    const val FREE_DELIVERY_THRESHOLD_INR = 1999
    const val STANDARD_DELIVERY_FEE_INR = 149
}
