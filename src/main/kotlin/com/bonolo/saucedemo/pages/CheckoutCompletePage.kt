package com.bonolo.saucedemo.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver

class CheckoutCompletePage(driver: WebDriver) : BasePage(driver) {

    private val completeHeader = By.className("complete-header")
    private val backHomeButton = By.id("back-to-products")

    fun getConfirmationMessage(): String = text(completeHeader)

    fun isOrderComplete(): Boolean =
        isDisplayed(completeHeader) && getConfirmationMessage() == "Thank you for your order!"

    fun backToProducts(): ProductsPage {
        click(backHomeButton)
        return ProductsPage(driver)
    }
}
