package com.example.ui.components

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.CartItem
import com.example.model.CheckoutFormState
import com.example.model.DrawerStep
import com.example.model.PaymentMethod
import com.example.model.PlacedOrder
import com.example.model.ShopConfig
import com.example.ui.theme.PlayfairDisplayFamily
import com.example.ui.theme.WhatsAppEmerald
import com.example.util.formatInr

@Composable
fun CartDrawerOverlay(
    isOpen: Boolean,
    drawerStep: DrawerStep,
    cartItems: List<CartItem>,
    subtotalInr: Int,
    deliveryFeeInr: Int,
    grandTotalInr: Int,
    checkoutForm: CheckoutFormState,
    lastPlacedOrder: PlacedOrder?,
    onClose: () -> Unit,
    onUpdateQuantity: (itemId: String, delta: Int) -> Unit,
    onUpdateItemMessage: (itemId: String, newMessage: String) -> Unit,
    onRemoveItem: (itemId: String) -> Unit,
    onProceedToCheckout: () -> Unit,
    onBackToBag: () -> Unit,
    onNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onAddressChange: (String) -> Unit,
    onPaymentMethodSelect: (PaymentMethod) -> Unit,
    onUpiIdChange: (String) -> Unit,
    onPlaceOrder: () -> Unit,
    onShareOrderWhatsApp: (PlacedOrder) -> Unit
) {
    if (isOpen) {
        BackHandler {
            if (drawerStep == DrawerStep.CHECKOUT) {
                onBackToBag()
            } else {
                onClose()
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        AnimatedVisibility(
            visible = isOpen,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.45f))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onClose
                    )
            )
        }

        AnimatedVisibility(
            visible = isOpen,
            enter = slideInHorizontally(initialOffsetX = { fullWidth -> fullWidth }),
            exit = slideOutHorizontally(targetOffsetX = { fullWidth -> fullWidth }),
            modifier = Modifier.align(Alignment.CenterEnd)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.background,
                tonalElevation = 6.dp,
                shadowElevation = 16.dp,
                shape = RoundedCornerShape(topStart = 24.dp, bottomStart = 24.dp),
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(0.92f)
                    .widthIn(max = 430.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {}
                    )
                    .testTag("cart_drawer_panel")
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .windowInsetsPadding(WindowInsets.safeDrawing)
                ) {
                    // Drawer Header
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            if (drawerStep == DrawerStep.CHECKOUT) {
                                IconButton(
                                    onClick = onBackToBag,
                                    modifier = Modifier.testTag("drawer_back_to_bag")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = "Back to bag",
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                            } else {
                                Spacer(modifier = Modifier.width(8.dp))
                            }
                            Column {
                                Text(
                                    text = when (drawerStep) {
                                        DrawerStep.BAG -> "Your Gift Bag"
                                        DrawerStep.CHECKOUT -> "Express Checkout"
                                        DrawerStep.CONFIRMED -> "Order Confirmed"
                                    },
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                if (drawerStep == DrawerStep.BAG && cartItems.isNotEmpty()) {
                                    val count = cartItems.sumOf { it.quantity }
                                    Text(
                                        text = "$count ${if (count == 1) "item" else "items"} selected",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }

                        IconButton(
                            onClick = onClose,
                            modifier = Modifier.testTag("close_cart_drawer_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Close gift bag",
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    when (drawerStep) {
                        DrawerStep.BAG -> {
                            BagStepContent(
                                cartItems = cartItems,
                                subtotalInr = subtotalInr,
                                deliveryFeeInr = deliveryFeeInr,
                                grandTotalInr = grandTotalInr,
                                onUpdateQuantity = onUpdateQuantity,
                                onUpdateItemMessage = onUpdateItemMessage,
                                onRemoveItem = onRemoveItem,
                                onProceedToCheckout = onProceedToCheckout,
                                onBrowseShop = onClose
                            )
                        }

                        DrawerStep.CHECKOUT -> {
                            CheckoutStepContent(
                                cartItems = cartItems,
                                subtotalInr = subtotalInr,
                                deliveryFeeInr = deliveryFeeInr,
                                grandTotalInr = grandTotalInr,
                                form = checkoutForm,
                                onNameChange = onNameChange,
                                onPhoneChange = onPhoneChange,
                                onAddressChange = onAddressChange,
                                onPaymentMethodSelect = onPaymentMethodSelect,
                                onUpiIdChange = onUpiIdChange,
                                onPlaceOrder = onPlaceOrder
                            )
                        }

                        DrawerStep.CONFIRMED -> {
                            ConfirmedStepContent(
                                order = lastPlacedOrder,
                                onShareWhatsApp = onShareOrderWhatsApp,
                                onContinueShopping = onClose
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BagStepContent(
    cartItems: List<CartItem>,
    subtotalInr: Int,
    deliveryFeeInr: Int,
    grandTotalInr: Int,
    onUpdateQuantity: (String, Int) -> Unit,
    onUpdateItemMessage: (String, String) -> Unit,
    onRemoveItem: (String) -> Unit,
    onProceedToCheckout: () -> Unit,
    onBrowseShop: () -> Unit
) {
    if (cartItems.isEmpty()) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(28.dp)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                shape = CircleShape,
                modifier = Modifier.size(84.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Filled.ShoppingBag,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(38.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(18.dp))
            Text(
                text = "Your gift bag is empty",
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Explore curated bouquets and hampers—each comes with a custom enclosure card.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(20.dp))
            Button(
                onClick = onBrowseShop,
                shape = RoundedCornerShape(50),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
            ) {
                Text("Browse Gifts")
            }
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(cartItems, key = { it.id }) { item ->
                CartItemCard(
                    item = item,
                    onIncrement = { onUpdateQuantity(item.id, 1) },
                    onDecrement = { onUpdateQuantity(item.id, -1) },
                    onRemove = { onRemoveItem(item.id) },
                    onUpdateMessage = { newMsg -> onUpdateItemMessage(item.id, newMsg) }
                )
            }
        }

        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 4.dp,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                PriceSummaryRow("Subtotal", formatInr(subtotalInr))
                Spacer(modifier = Modifier.height(4.dp))
                PriceSummaryRow("Custom Gift Card & Ribbon", "Free", highlightGreen = true)
                Spacer(modifier = Modifier.height(4.dp))
                PriceSummaryRow(
                    label = if (deliveryFeeInr == 0) "Hand Delivery (Free above ₹1,999)" else "Standard Delivery",
                    value = if (deliveryFeeInr == 0) "Free" else formatInr(deliveryFeeInr),
                    highlightGreen = deliveryFeeInr == 0
                )
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outlineVariant,
                    modifier = Modifier.padding(vertical = 10.dp)
                )
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Total",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = formatInr(grandTotalInr),
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = onProceedToCheckout,
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(vertical = 14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("proceed_to_checkout_button")
                ) {
                    Text(
                        text = "Proceed to Checkout · ${formatInr(grandTotalInr)}",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

@Composable
private fun CartItemCard(
    item: CartItem,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    onRemove: () -> Unit,
    onUpdateMessage: (String) -> Unit
) {
    var editingNote by remember(item.id) { mutableStateOf(false) }
    var draftNote by remember(item.id, item.customMessage) { mutableStateOf(item.customMessage) }

    Surface(
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Image(
                    painter = painterResource(id = item.product.imageRes),
                    contentDescription = item.product.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(72.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.product.name,
                        style = MaterialTheme.typography.titleSmall,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "${formatInr(item.product.priceInr)} each · Line: ${formatInr(item.lineTotalInr)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            shape = RoundedCornerShape(50),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(
                                    onClick = onDecrement,
                                    modifier = Modifier.testTag("cart_qty_minus_${item.id}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Remove,
                                        contentDescription = "Decrease quantity",
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                                Text(
                                    text = item.quantity.toString(),
                                    style = MaterialTheme.typography.labelLarge,
                                    modifier = Modifier.padding(horizontal = 6.dp)
                                )
                                IconButton(
                                    onClick = onIncrement,
                                    modifier = Modifier.testTag("cart_qty_plus_${item.id}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Add,
                                        contentDescription = "Increase quantity",
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        IconButton(
                            onClick = onRemove,
                            modifier = Modifier.testTag("cart_remove_${item.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.DeleteOutline,
                                contentDescription = "Remove item",
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Custom Message Preview Box
            Surface(
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.42f),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.3f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.CardGiftcard,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.tertiary,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Gift Message Preview",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.tertiary
                            )
                        }
                        IconButton(
                            onClick = { editingNote = !editingNote },
                            modifier = Modifier.testTag("edit_note_${item.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Edit,
                                contentDescription = "Edit custom message",
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    if (editingNote) {
                        OutlinedTextField(
                            value = draftNote,
                            onValueChange = { if (it.length <= 180) draftNote = it },
                            placeholder = { Text("Add a personal gift note...") },
                            minLines = 2,
                            maxLines = 3,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Row(
                            horizontalArrangement = Arrangement.End,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            TextButton(onClick = {
                                draftNote = item.customMessage
                                editingNote = false
                            }) {
                                Text("Cancel")
                            }
                            TextButton(onClick = {
                                onUpdateMessage(draftNote)
                                editingNote = false
                            }) {
                                Text("Save Note")
                            }
                        }
                    } else {
                        Text(
                            text = if (item.customMessage.isNotBlank()) {
                                "\"${item.customMessage}\""
                            } else {
                                "No custom note added — tap pencil to include one"
                            },
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontFamily = if (item.customMessage.isNotBlank()) PlayfairDisplayFamily else MaterialTheme.typography.bodySmall.fontFamily,
                                fontStyle = FontStyle.Italic
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CheckoutStepContent(
    cartItems: List<CartItem>,
    subtotalInr: Int,
    deliveryFeeInr: Int,
    grandTotalInr: Int,
    form: CheckoutFormState,
    onNameChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onAddressChange: (String) -> Unit,
    onPaymentMethodSelect: (PaymentMethod) -> Unit,
    onUpiIdChange: (String) -> Unit,
    onPlaceOrder: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Delivery Details",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(
            value = form.fullName,
            onValueChange = onNameChange,
            label = { Text("Recipient / Your Name *") },
            placeholder = { Text("e.g., Ananya Sharma") },
            isError = form.nameError != null,
            supportingText = form.nameError?.let { { Text(it) } },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("checkout_name_input")
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = form.phone,
            onValueChange = onPhoneChange,
            label = { Text("Phone Number *") },
            placeholder = { Text("10-digit mobile number") },
            isError = form.phoneError != null,
            supportingText = form.phoneError?.let { { Text(it) } },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("checkout_phone_input")
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = form.address,
            onValueChange = onAddressChange,
            label = { Text("Delivery Address *") },
            placeholder = { Text("Flat / House No., Street, Landmark, Pincode") },
            isError = form.addressError != null,
            supportingText = form.addressError?.let { { Text(it) } },
            minLines = 3,
            maxLines = 4,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("checkout_address_input")
        )

        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Payment Method",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(10.dp))

        PaymentMethod.entries.forEach { method ->
            val selected = form.paymentMethod == method
            Surface(
                onClick = { onPaymentMethodSelect(method) },
                color = if (selected) {
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                } else {
                    MaterialTheme.colorScheme.surface
                },
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(
                    width = if (selected) 1.5.dp else 1.dp,
                    color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
                    .testTag("payment_method_${method.name.lowercase()}")
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(14.dp)
                ) {
                    Icon(
                        imageVector = if (method == PaymentMethod.UPI) {
                            Icons.Filled.AccountBalanceWallet
                        } else {
                            Icons.Filled.Payments
                        },
                        contentDescription = null,
                        tint = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = method.title,
                            style = MaterialTheme.typography.titleSmall
                        )
                        Text(
                            text = method.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Icon(
                        imageVector = if (selected) Icons.Filled.RadioButtonChecked else Icons.Filled.RadioButtonUnchecked,
                        contentDescription = null,
                        tint = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }

        AnimatedVisibility(visible = form.paymentMethod == PaymentMethod.UPI) {
            OutlinedTextField(
                value = form.upiId,
                onValueChange = onUpiIdChange,
                label = { Text("UPI ID (optional)") },
                placeholder = { Text("yourname@okaxis or pay via link") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
                    .testTag("checkout_upi_input")
            )
        }

        Spacer(modifier = Modifier.height(6.dp))
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "Order Summary (${cartItems.sumOf { it.quantity }} items)",
                    style = MaterialTheme.typography.titleSmall
                )
                Spacer(modifier = Modifier.height(6.dp))
                PriceSummaryRow("Subtotal", formatInr(subtotalInr))
                PriceSummaryRow(
                    "Delivery",
                    if (deliveryFeeInr == 0) "Free" else formatInr(deliveryFeeInr),
                    highlightGreen = deliveryFeeInr == 0
                )
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outlineVariant,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Total Payable", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = formatInr(grandTotalInr),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onPlaceOrder,
            shape = RoundedCornerShape(14.dp),
            contentPadding = PaddingValues(vertical = 15.dp),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("place_order_button")
        ) {
            Text(
                text = if (form.paymentMethod == PaymentMethod.UPI) {
                    "Confirm UPI Order · ${formatInr(grandTotalInr)}"
                } else {
                    "Place COD Order · ${formatInr(grandTotalInr)}"
                },
                style = MaterialTheme.typography.labelLarge
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun ConfirmedStepContent(
    order: PlacedOrder?,
    onShareWhatsApp: (PlacedOrder) -> Unit,
    onContinueShopping: () -> Unit
) {
    if (order == null) return

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        Surface(
            color = MaterialTheme.colorScheme.primaryContainer,
            shape = CircleShape,
            modifier = Modifier.size(80.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = "Order confirmed",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(44.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Thank you, ${order.customerName}!",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = "Order #${order.orderId} is confirmed. Our atelier is preparing your curated gift wrap.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))
        Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(18.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                PriceSummaryRow("Order ID", "#${order.orderId}")
                Spacer(modifier = Modifier.height(6.dp))
                PriceSummaryRow("Payment", order.paymentMethod.title)
                Spacer(modifier = Modifier.height(6.dp))
                PriceSummaryRow("Phone", order.phone)
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    verticalAlignment = Alignment.Top,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        imageVector = Icons.Filled.LocalShipping,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = order.address,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outlineVariant,
                    modifier = Modifier.padding(vertical = 10.dp)
                )
                order.summaryLines.forEach { line ->
                    Text(
                        text = "• $line",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                PriceSummaryRow("Total", formatInr(order.totalInr))
            }
        }

        Spacer(modifier = Modifier.height(18.dp))
        Button(
            onClick = { onShareWhatsApp(order) },
            colors = ButtonDefaults.buttonColors(
                containerColor = WhatsAppEmerald,
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(14.dp),
            contentPadding = PaddingValues(vertical = 14.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.Chat,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Send Order Slip on WhatsApp")
        }

        Spacer(modifier = Modifier.height(10.dp))
        OutlinedButton(
            onClick = onContinueShopping,
            shape = RoundedCornerShape(14.dp),
            contentPadding = PaddingValues(vertical = 14.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Continue Shopping")
        }
    }
}

@Composable
private fun PriceSummaryRow(
    label: String,
    value: String,
    highlightGreen: Boolean = false
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
            color = if (highlightGreen) WhatsAppEmerald else MaterialTheme.colorScheme.onSurface
        )
    }
}
