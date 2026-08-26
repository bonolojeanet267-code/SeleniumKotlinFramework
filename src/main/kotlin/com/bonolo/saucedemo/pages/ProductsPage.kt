package com.bonolo.saucedemo.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver

class ProductsPage(driver: WebDriver) : BasePage(driver) {

    private val pageTitle = By.className("title")
    private val cartBadge = By.className("shopping_cart_badge")
    private val cartLink = By.className("shopping_cart_link")
    private val sortDropdown = By.className("product_sort_container")
    private val inventoryItemNames = By.className("inventory_item_name")
    private val inventoryItemPrices = By.className("inventory_item_price")
    private val burgerMenuButton = By.id("react-burger-menu-btn")
    private val logoutLink = By.id("logout_sidebar_link")

    fun isLoaded(): Boolean =
        try {
            visible(pageTitle).text == "Products"
        } catch (e: Exception) {
            false
        }

    private fun addToCartLocator(productSlug: String) = By.id("add-to-cart-$productSlug")
    private fun removeFromCartLocator(productSlug: String) = By.id("remove-$productSlug")

    fun addToCart(productSlug: String): ProductsPage {
        click(addToCartLocator(productSlug))
        return this
    }

    fun removeFromCart(productSlug: String): ProductsPage {
        click(removeFromCartLocator(productSlug))
        return this
    }

    fun cartItemCount(): Int =
        if (isDisplayed(cartBadge)) text(cartBadge).toInt() else 0

    fun goToCart(): CartPage {
        click(cartLink)
        return CartPage(driver)
    }

    fun sortBy(option: String): ProductsPage {
        val dropdown = org.openqa.selenium.support.ui.Select(visible(sortDropdown))
        dropdown.selectByVisibleText(option)
        return this
    }

    fun getProductNames(): List<String> = visibleAll(inventoryItemNames).map { it.text }

    fun getProductPrices(): List<Double> =
        visibleAll(inventoryItemPrices).map { it.text.removePrefix("$").toDouble() }

    fun logout() {
        click(burgerMenuButton)
        click(logoutLink)
    }
}
