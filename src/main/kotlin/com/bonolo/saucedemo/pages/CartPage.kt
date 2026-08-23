package com.bonolo.saucedemo.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver

class CartPage(driver: WebDriver) : BasePage(driver) {

    private val cartItemNames = By.className("inventory_item_name")
    private val checkoutButton = By.id("checkout")
    private val continueShoppingButton = By.id("continue-shopping")

    fun getCartItemNames(): List<String> = visibleAll(cartItemNames).map { it.text }

    fun isItemInCart(name: String): Boolean = getCartItemNames().contains(name)

    fun checkout(): CheckoutStepOnePage {
        click(checkoutButton)
        return CheckoutStepOnePage(driver)
    }

    fun continueShopping(): ProductsPage {
        click(continueShoppingButton)
        return ProductsPage(driver)
    }
}
