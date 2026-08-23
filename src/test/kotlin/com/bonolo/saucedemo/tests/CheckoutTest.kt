package com.bonolo.saucedemo.tests

import com.bonolo.saucedemo.pages.ProductsPage
import org.testng.Assert.assertEquals
import org.testng.Assert.assertTrue
import org.testng.annotations.BeforeMethod
import org.testng.annotations.Test
import kotlin.math.abs

class CheckoutTest : BaseTest() {

    @BeforeMethod(dependsOnMethods = ["setUp"])
    fun loginAndAddItem() {
        loginPage.login(Users.STANDARD, Users.PASSWORD)
        ProductsPage(driver).addToCart("sauce-labs-backpack")
    }

    @Test(description = "Full checkout flow completes successfully with valid info")
    fun completeCheckoutFlowSucceeds() {
        val cartPage = ProductsPage(driver).goToCart()
        val stepOne = cartPage.checkout()
        val stepTwo = stepOne
            .fillInfo("Bonolo", "Mohlakoane", "1501")
            .continueCheckout()

        val completePage = stepTwo.finish()
        assertTrue(completePage.isOrderComplete(), "Order should complete successfully")
    }

    @Test(description = "Order total equals item total plus tax")
    fun orderTotalMatchesItemTotalPlusTax() {
        val cartPage = ProductsPage(driver).goToCart()
        val stepTwo = cartPage.checkout()
            .fillInfo("Bonolo", "Mohlakoane", "1501")
            .continueCheckout()

        val expectedTotal = stepTwo.getItemTotal() + stepTwo.getTax()
        assertTrue(abs(expectedTotal - stepTwo.getTotal()) < 0.01, "Total should equal item total + tax")
    }

    @Test(description = "Checkout is blocked when required fields are missing")
    fun checkoutBlockedWithoutRequiredFields() {
        val cartPage = ProductsPage(driver).goToCart()
        val stepOne = cartPage.checkout()
        stepOne.fillInfo("", "", "")
        stepOne.continueCheckout()
        assertEquals(stepOne.getErrorMessage(), "Error: First Name is required")
    }

    @Test(description = "Cancelling checkout overview returns to products page")
    fun cancelCheckoutReturnsToProducts() {
        val cartPage = ProductsPage(driver).goToCart()
        val stepTwo = cartPage.checkout()
            .fillInfo("Bonolo", "Mohlakoane", "1501")
            .continueCheckout()

        val productsPage = stepTwo.cancel()
        assertTrue(productsPage.isLoaded())
    }
}
