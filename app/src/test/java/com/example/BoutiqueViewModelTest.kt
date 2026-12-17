package com.example

import android.app.Application
import androidx.test.core.app.ApplicationProvider
import com.example.data.GiftCatalog
import com.example.model.DrawerStep
import com.example.model.Occasion
import com.example.model.PaymentMethod
import com.example.util.IntentHelper
import com.example.viewmodel.BoutiqueViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class BoutiqueViewModelTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `filter by congratulations and price range returns matching gifts`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = BoutiqueViewModel(app)

        vm.selectOccasion(Occasion.CONGRATULATIONS)
        vm.updatePriceRange(1000f..2500f)

        val expected = GiftCatalog.products.filter {
            it.occasions.contains(Occasion.CONGRATULATIONS) && it.priceInr in 1000..2500
        }
        assertTrue("Expected non-empty filtered list", expected.isNotEmpty())
        assertEquals(expected.map { it.id }, vm.filteredProducts.value.map { it.id })
    }

    @Test
    fun `cart calculates total and validates checkout with UPI or COD`() {
        val app = ApplicationProvider.getApplicationContext<Application>()
        val vm = BoutiqueViewModel(app)
        val product = GiftCatalog.products.first()

        vm.addToCart(product, quantity = 2, customMessage = "Heartfelt Congratulations!")
        assertEquals(2, vm.cartItems.value.sumOf { it.quantity })
        assertEquals(product.priceInr * 2, vm.cartItems.value.sumOf { it.lineTotalInr })
        assertEquals("Heartfelt Congratulations!", vm.cartItems.value.first().customMessage)

        assertFalse(vm.submitOrder())
        assertNotNull(vm.checkoutForm.value.nameError)

        vm.updateFullName("Rohan Verma")
        vm.updatePhone("9876543210")
        vm.updateAddress("12 MG Road, Bengaluru 560001")
        vm.selectPaymentMethod(PaymentMethod.COD)

        assertTrue(vm.submitOrder())
        assertEquals(DrawerStep.CONFIRMED, vm.drawerStep.value)
        assertTrue(vm.cartItems.value.isEmpty())
        assertEquals(PaymentMethod.COD, vm.lastPlacedOrder.value?.paymentMethod)
    }

    @Test
    fun `whatsapp quick order message includes product and custom note`() {
        val product = GiftCatalog.products.first()
        val msg = IntentHelper.buildWhatsAppProductMessage(
            product = product,
            quantity = 2,
            customMessage = "Congrats on the promotion!",
            occasion = Occasion.CONGRATULATIONS
        )
        assertTrue(msg.contains(product.name))
        assertTrue(msg.contains("Congratulations"))
        assertTrue(msg.contains("Congrats on the promotion!"))
        assertTrue(msg.contains("2"))
    }
}
