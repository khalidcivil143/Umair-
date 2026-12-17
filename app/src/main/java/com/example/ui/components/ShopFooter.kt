package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.Occasion
import com.example.model.ShopConfig
import com.example.ui.theme.FooterDeepCharcoal
import com.example.ui.theme.FooterTextMuted
import com.example.ui.theme.FooterTextWarm

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ShopFooter(
    onNavigateOccasion: (Occasion) -> Unit,
    onOpenCart: () -> Unit,
    onOpenCheckout: () -> Unit,
    onPhoneClick: () -> Unit,
    onEmailClick: () -> Unit,
    onWhatsAppClick: () -> Unit,
    onSocialClick: (name: String, url: String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(FooterDeepCharcoal)
            .padding(horizontal = 20.dp, vertical = 28.dp)
            .testTag("shop_footer")
    ) {
        // Brand Identity
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(
                color = FooterTextWarm.copy(alpha = 0.14f),
                shape = CircleShape,
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.LocalFlorist,
                    contentDescription = null,
                    tint = FooterTextWarm,
                    modifier = Modifier.padding(9.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = ShopConfig.SHOP_NAME,
                    style = MaterialTheme.typography.headlineSmall,
                    color = FooterTextWarm
                )
                Text(
                    text = ShopConfig.SHOP_TAGLINE,
                    style = MaterialTheme.typography.bodySmall,
                    color = FooterTextMuted
                )
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        // Quick Navigation Links
        Text(
            text = "QUICK NAVIGATION",
            style = MaterialTheme.typography.labelSmall,
            color = FooterTextMuted
        )
        Spacer(modifier = Modifier.height(10.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FooterNavPill("Congratulations") { onNavigateOccasion(Occasion.CONGRATULATIONS) }
            FooterNavPill("Birthday") { onNavigateOccasion(Occasion.BIRTHDAY) }
            FooterNavPill("Anniversary") { onNavigateOccasion(Occasion.ANNIVERSARY) }
            FooterNavPill("Wedding") { onNavigateOccasion(Occasion.WEDDING) }
            FooterNavPill("All Gifts") { onNavigateOccasion(Occasion.ALL) }
            FooterNavPill("Gift Bag") { onOpenCart() }
            FooterNavPill("Checkout") { onOpenCheckout() }
        }

        Spacer(modifier = Modifier.height(22.dp))
        HorizontalDivider(color = FooterTextWarm.copy(alpha = 0.14f))
        Spacer(modifier = Modifier.height(20.dp))

        // Contact Details
        Text(
            text = "STUDIO & CONTACT",
            style = MaterialTheme.typography.labelSmall,
            color = FooterTextMuted
        )
        Spacer(modifier = Modifier.height(10.dp))

        FooterContactRow(
            icon = Icons.Filled.Phone,
            text = ShopConfig.DISPLAY_PHONE,
            onClick = onPhoneClick,
            testTag = "footer_phone"
        )
        FooterContactRow(
            icon = Icons.Filled.Email,
            text = ShopConfig.EMAIL,
            onClick = onEmailClick,
            testTag = "footer_email"
        )
        FooterContactRow(
            icon = Icons.Filled.LocationOn,
            text = ShopConfig.ADDRESS,
            onClick = null,
            testTag = "footer_address"
        )
        FooterContactRow(
            icon = Icons.Filled.AccessTime,
            text = ShopConfig.HOURS,
            onClick = null,
            testTag = "footer_hours"
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Social Media Links
        Text(
            text = "CONNECT WITH US",
            style = MaterialTheme.typography.labelSmall,
            color = FooterTextMuted
        )
        Spacer(modifier = Modifier.height(10.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SocialActionButton(
                icon = Icons.AutoMirrored.Filled.Chat,
                label = "WhatsApp",
                onClick = onWhatsAppClick,
                testTag = "social_whatsapp"
            )
            SocialActionButton(
                icon = Icons.Filled.CameraAlt,
                label = "Instagram",
                onClick = { onSocialClick("Instagram", ShopConfig.INSTAGRAM_URL) },
                testTag = "social_instagram"
            )
            SocialActionButton(
                icon = Icons.Filled.Share,
                label = "Pinterest",
                onClick = { onSocialClick("Pinterest", ShopConfig.PINTEREST_URL) },
                testTag = "social_pinterest"
            )
            SocialActionButton(
                icon = Icons.Filled.Public,
                label = "Facebook",
                onClick = { onSocialClick("Facebook", ShopConfig.FACEBOOK_URL) },
                testTag = "social_facebook"
            )
        }

        Spacer(modifier = Modifier.height(24.dp))
        HorizontalDivider(color = FooterTextWarm.copy(alpha = 0.12f))
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = "© 2026 ${ShopConfig.SHOP_NAME}. Handcrafted daily in Bengaluru.",
            style = MaterialTheme.typography.bodySmall,
            color = FooterTextMuted
        )
    }
}

@Composable
private fun FooterNavPill(
    label: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        color = FooterTextWarm.copy(alpha = 0.08f),
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, FooterTextWarm.copy(alpha = 0.18f))
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = FooterTextWarm,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
        )
    }
}

@Composable
private fun FooterContactRow(
    icon: ImageVector,
    text: String,
    onClick: (() -> Unit)?,
    testTag: String
) {
    val rowModifier = if (onClick != null) {
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp, horizontal = 4.dp)
            .testTag(testTag)
    } else {
        Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 4.dp)
            .testTag(testTag)
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = rowModifier
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = FooterTextMuted,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = FooterTextWarm
        )
    }
}

@Composable
private fun SocialActionButton(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        onClick = onClick,
        color = FooterTextWarm.copy(alpha = 0.12f),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, FooterTextWarm.copy(alpha = 0.22f)),
        modifier = Modifier.testTag(testTag)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = FooterTextWarm,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = FooterTextWarm
            )
        }
    }
}
