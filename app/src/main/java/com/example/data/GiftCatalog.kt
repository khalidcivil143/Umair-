package com.example.data

import com.example.R
import com.example.model.GiftProduct
import com.example.model.Occasion

object GiftCatalog {
    val products: List<GiftProduct> = listOf(
        GiftProduct(
            id = "peony-congrats-bouquet",
            name = "Apricot Peony Celebration Bouquet",
            tagline = "Blush peonies, apricot garden roses & golden craspedia",
            description = "Hand-tied in small batches for milestone moments. Wrapped in textured organic kraft paper and finished with frayed terracotta silk ribbon and complimentary botanical flower food.",
            priceInr = 2490,
            originalPriceInr = 2890,
            occasions = listOf(Occasion.CONGRATULATIONS, Occasion.BIRTHDAY, Occasion.ANNIVERSARY),
            imageRes = R.drawable.img_gift_congrats_bouquet_1797531404691,
            badge = "Bestseller",
            rating = 4.9,
            reviewCount = 184,
            deliveryInfo = "Same-day hand delivery available",
            whatsInside = listOf(
                "5 Blush Sarah Bernhardt Peonies",
                "6 Apricot David Austin Garden Roses",
                "Golden Billy Buttons & Waxflower",
                "Linen keepsake message card"
            ),
            suggestedMessages = listOf(
                "Heartfelt congratulations on your incredible milestone!",
                "So proud of everything you've achieved. Cheers to what's next!",
                "Wishing you joy, success, and bright new beginnings!"
            )
        ),
        GiftProduct(
            id = "curated-milestone-hamper",
            name = "The Curated Celebration Hamper",
            tagline = "Botanical soy candle, truffle box & wax-sealed card",
            description = "A tactile keepsake box crafted to mark promotions, graduations, and joyous life wins. Each item is nestled in shredded cream parchment and sealed with our signature brass botanical stamp.",
            priceInr = 3290,
            originalPriceInr = 3650,
            occasions = listOf(Occasion.CONGRATULATIONS, Occasion.THANK_YOU, Occasion.HOUSEWARMING),
            imageRes = R.drawable.img_gift_artisan_hamper_1797531403348,
            badge = "Signature Box",
            rating = 4.9,
            reviewCount = 142,
            deliveryInfo = "Express courier · Free delivery",
            whatsInside = listOf(
                "Hand-poured Rose & Cedar Soy Candle (200g)",
                "4 Single-Origin Dark Chocolate Truffles",
                "Dried Provence Lavender Bundle",
                "Gold wax-sealed calligraphy note card"
            ),
            suggestedMessages = listOf(
                "Congratulations on this well-deserved triumph!",
                "Thank you for making every moment extraordinary.",
                "Warmest wishes as you settle into your beautiful new chapter!"
            )
        ),
        GiftProduct(
            id = "ivory-orchid-ceramic-vase",
            name = "White Phalaenopsis & Stoneware Vase",
            tagline = "Arching white orchids with silver dollar eucalyptus",
            description = "A serene living centerpiece styled in a wheel-thrown matte stoneware vessel. Designed to grace desks, entryways, and sunlit living rooms for weeks to come.",
            priceInr = 3850,
            occasions = listOf(Occasion.CONGRATULATIONS, Occasion.HOUSEWARMING, Occasion.WEDDING),
            imageRes = R.drawable.img_gift_orchid_vase_1797531403693,
            badge = "Luxury Pick",
            rating = 4.8,
            reviewCount = 96,
            deliveryInfo = "White-glove delivery · Free shipping",
            whatsInside = listOf(
                "Double-stem White Phalaenopsis Orchid",
                "Fresh Silver Dollar Eucalyptus Foliage",
                "Handcrafted Matte Cream Ceramic Vase",
                "Care guide & personalised gift tag"
            ),
            suggestedMessages = listOf(
                "Congratulations on your new home and radiant new chapter!",
                "Wishing you both a lifetime of grace, warmth, and laughter.",
                "Celebrating your big achievement with timeless blooms!"
            )
        ),
        GiftProduct(
            id = "morning-garden-gift-set",
            name = "Peach Rose & Keepsake Ribbon Set",
            tagline = "Garden roses, ranunculus & ribbon-tied gift box",
            description = "Our signature atelier pairing: an airy hand-tied bouquet of peach roses and ivory ranunculus accompanied by a satin-ribboned sweet box and handwritten note.",
            priceInr = 4450,
            originalPriceInr = 4990,
            occasions = listOf(Occasion.ANNIVERSARY, Occasion.WEDDING, Occasion.CONGRATULATIONS),
            imageRes = R.drawable.img_hero_boutique_1797531403713,
            badge = "Atelier Pairing",
            rating = 5.0,
            reviewCount = 73,
            deliveryInfo = "Scheduled morning or evening slot",
            whatsInside = listOf(
                "12 Peach Garden Roses & White Ranunculus",
                "Jasmine Vine & Olive Leaf Accents",
                "Ribbon-tied Artisan Praline Box",
                "Deckle-edge cotton calligraphy card"
            ),
            suggestedMessages = listOf(
                "Happy Anniversary—every year with you blooms brighter.",
                "With all my love on your wedding day and always.",
                "Congratulations on an unforgettable milestone!"
            )
        ),
        GiftProduct(
            id = "petite-blush-posies",
            name = "Petite Blush & Honey Posy",
            tagline = "Sweet spray roses, chamomile & linen wrap",
            description = "Thoughtful, effortless, and brimming with charm. This compact hand-tied posy brightens desks and bedside tables for birthdays, thank-yous, and spontaneous cheer.",
            priceInr = 1190,
            occasions = listOf(Occasion.BIRTHDAY, Occasion.THANK_YOU, Occasion.CONGRATULATIONS),
            imageRes = R.drawable.img_gift_congrats_bouquet_1797531404691,
            badge = "Under ₹1,500",
            rating = 4.7,
            reviewCount = 215,
            deliveryInfo = "2-hour local express available",
            whatsInside = listOf(
                "7 Peach & Blush Spray Roses",
                "Fresh Chamomile & Eucalyptus Sprigs",
                "Kraft wrap with terracotta cotton ribbon",
                "Printed message enclosure card"
            ),
            suggestedMessages = listOf(
                "A little bouquet to say a huge thank you!",
                "Happy Birthday! Hope your day is filled with sunshine.",
                "Bravo! Sending a cheerful congrats your way!"
            )
        ),
        GiftProduct(
            id = "amber-candle-lavender-trio",
            name = "Botanical Candle & Truffle Trio",
            tagline = "Soy wax apothecary jar, lavender & artisan cocoa",
            description = "An intimate, ready-to-gift keepsake box pairing our calming rose-and-lavender candle with small-batch dark chocolate truffles—ideal for thank-you gestures and cozy birthdays.",
            priceInr = 1450,
            occasions = listOf(Occasion.THANK_YOU, Occasion.BIRTHDAY, Occasion.HOUSEWARMING),
            imageRes = R.drawable.img_gift_artisan_hamper_1797531403348,
            badge = "Under ₹1,500",
            rating = 4.8,
            reviewCount = 131,
            deliveryInfo = "Dispatched within 24 hours",
            whatsInside = listOf(
                "Amber Jar Botanical Soy Candle (150g)",
                "Artisan Dark Chocolate Truffle Quartet",
                "Twine-tied Dried Lavender Sprig",
                "Gold-embossed greeting card"
            ),
            suggestedMessages = listOf(
                "Thank you for your kindness and warmth.",
                "Wishing you a calm, cozy, and joyful birthday!",
                "Happy Housewarming! May your new space always smell wonderful."
            )
        ),
        GiftProduct(
            id = "golden-hour-birthday-blooms",
            name = "Golden Hour Birthday Blooms",
            tagline = "Warm peach roses, craspedia & lush eucalyptus",
            description = "Radiating celebratory warmth with sunny yellow billy buttons, creamy peonies, and fragrant garden roses wrapped in signature boutique kraft paper.",
            priceInr = 1990,
            occasions = listOf(Occasion.BIRTHDAY, Occasion.CONGRATULATIONS),
            imageRes = R.drawable.img_gift_congrats_bouquet_1797531404691,
            rating = 4.8,
            reviewCount = 167,
            deliveryInfo = "Free same-day delivery",
            whatsInside = listOf(
                "4 Blush Peonies & 4 Apricot Roses",
                "5 Sunny Craspedia Stems",
                "Seeded Eucalyptus & Baby's Breath",
                "Custom birthday card included"
            ),
            suggestedMessages = listOf(
                "Happy Birthday! Wishing you a golden year ahead.",
                "Here's to celebrating you today and always!",
                "Congratulations and happy birthday—double the joy!"
            )
        ),
        GiftProduct(
            id = "minimalist-orchid-desk-stem",
            name = "Serene Orchid Table Arrangement",
            tagline = "Single white orchid stem in ceramic pot",
            description = "Compact architectural beauty tailored for studio apartments, work desks, and thoughtful congratulatory or thank-you surprises.",
            priceInr = 2250,
            occasions = listOf(Occasion.HOUSEWARMING, Occasion.THANK_YOU, Occasion.CONGRATULATIONS),
            imageRes = R.drawable.img_gift_orchid_vase_1797531403693,
            rating = 4.9,
            reviewCount = 88,
            deliveryInfo = "Free delivery · Care card included",
            whatsInside = listOf(
                "Single Cascading White Phalaenopsis Orchid",
                "Eucalyptus Accent Stems",
                "Matte Stoneware Pot (14cm)",
                "Personalised note card"
            ),
            suggestedMessages = listOf(
                "Congratulations on the new role—may your desk bloom!",
                "Thank you for your thoughtful support.",
                "Warm wishes for your beautiful new home!"
            )
        )
    )
}
