package com.example.util

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import com.example.model.GiftProduct
import com.example.model.Occasion
import com.example.model.PlacedOrder
import com.example.model.ShopConfig
import java.text.NumberFormat
import java.util.Locale

fun formatInr(amount: Int): String {
    val formatter = NumberFormat.getNumberInstance(Locale("en", "IN"))
    return "₹${formatter.format(amount)}"
}

object IntentHelper {

    fun buildWhatsAppProductMessage(
        product: GiftProduct,
        quantity: Int,
        customMessage: String,
        occasion: Occasion
    ): String {
        val total = product.priceInr * quantity
        val occasionText = if (occasion == Occasion.ALL) {
            product.occasions.firstOrNull()?.label ?: "Celebration"
        } else {
            occasion.label
        }
        val giftNote = customMessage.trim().ifBlank { "No custom gift card note" }
        return buildString {
            appendLine("Hello ${ShopConfig.SHOP_NAME}! I'd like to place a Quick Order:")
            appendLine()
            appendLine("*Product:* ${product.name}")
            appendLine("*Occasion:* $occasionText")
            appendLine("*Quantity:* $quantity")
            appendLine("*Unit Price:* ${formatInr(product.priceInr)}")
            appendLine("*Estimated Total:* ${formatInr(total)}")
            appendLine("*Gift Card Message:* \"$giftNote\"")
            appendLine()
            append("Please confirm availability and share delivery slots.")
        }
    }

    fun buildWhatsAppOrderSummary(order: PlacedOrder): String {
        return buildString {
            appendLine("Hello ${ShopConfig.SHOP_NAME}! My order is confirmed:")
            appendLine("*Order ID:* ${order.orderId}")
            appendLine("*Name:* ${order.customerName}")
            appendLine("*Phone:* ${order.phone}")
            appendLine("*Address:* ${order.address}")
            appendLine("*Payment:* ${order.paymentMethod.title}")
            appendLine("*Items:*")
            order.summaryLines.forEach { appendLine("• $it") }
            append("*Total:* ${formatInr(order.totalInr)}")
        }
    }

    fun openWhatsApp(context: Context, message: String): Boolean {
        val encoded = Uri.encode(message)
        val uri = Uri.parse("https://wa.me/${ShopConfig.WHATSAPP_NUMBER}?text=$encoded")
        return openUrl(context, uri.toString(), copyFallbackText = message, contextLabel = "WhatsApp order details")
    }

    fun openUrl(
        context: Context,
        url: String,
        copyFallbackText: String? = null,
        contextLabel: String = "Link"
    ): Boolean {
        return try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        } catch (_: Exception) {
            if (copyFallbackText != null) {
                copyToClipboard(context, contextLabel, copyFallbackText)
            }
            false
        }
    }

    fun dialPhone(context: Context, phone: String): Boolean {
        return try {
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone")).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        } catch (_: Exception) {
            copyToClipboard(context, "Shop Phone", phone)
            false
        }
    }

    fun sendEmail(context: Context, email: String, subject: String): Boolean {
        return try {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:$email?subject=${Uri.encode(subject)}")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        } catch (_: Exception) {
            copyToClipboard(context, "Shop Email", email)
            false
        }
    }

    fun copyToClipboard(context: Context, label: String, text: String) {
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as? ClipboardManager
        clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
    }
}
