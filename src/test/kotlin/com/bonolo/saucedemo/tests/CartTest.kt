package com.bonolo.saucedemo.tests

import org.testng.Assert.assertEquals
import org.testng.Assert.assertTrue
import org.testng.annotations.BeforeMethod
import org.testng.annotations.Test

class CartTest : BaseTest() {

    @BeforeMethod(dependsOnMethods = ["setUp"])
    fun loginAsStandardUser() {
        loginPage.login(Users.STANDARD, Users.PASSWORD)
    }

    @Test(description = "Adding a product updates the cart badge count")
    fun addingProductUpdatesCartBadge() {
        val productsPage = com.bonolo.saucedemo.pages.ProductsPage(driver)
        productsPage.addToCart("sauce-labs-backpack")
        assertEquals(productsPage.cartItemCount(), 1)
    }

    @Test(description = "Adding multiple products updates the cart badge count")
    fun addingMultipleProductsUpdatesBadge() {
        val productsPage = com.bonolo.saucedemo.pages.ProductsPage(driver)
        productsPage.addToCart("sauce-labs-backpack")
        productsPage.addToCart("sauce-labs-bike-light")
        assertEquals(productsPage.cartItemCount(), 2)
    }

    @Test(description = "Removing a product from the products page decreases the badge count")
    fun removingProductDecreasesBadge() {
        val productsPage = com.bonolo.saucedemo.pages.ProductsPage(driver)
        productsPage.addToCart("sauce-labs-backpack")
        productsPage.removeFromCart("sauce-labs-backpack")
        assertEquals(productsPage.cartItemCount(), 0)
    }

    @Test(description = "Item added to cart appears in the cart page")
    fun cartPageShowsAddedItem() {
        val productsPage = com.bonolo.saucedemo.pages.ProductsPage(driver)
        productsPage.addToCart("sauce-labs-backpack")
        val cartPage = productsPage.goToCart()
        assertTrue(cartPage.isItemInCart("Sauce Labs Backpack"))
    }
}
