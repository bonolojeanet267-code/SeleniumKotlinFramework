package com.bonolo.saucedemo.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver

class CheckoutStepTwoPage(driver: WebDriver) : BasePage(driver) {

    private val itemTotalLabel = By.className("summary_subtotal_label")
    private val taxLabel = By.className("summary_tax_label")
    private val totalLabel = By.className("summary_total_label")
    private val finishButton = By.id("finish")
    private val cancelButton = By.id("cancel")

    fun getItemTotal(): Double =
        text(itemTotalLabel).substringAfter("$").toDouble()

    fun getTax(): Double =
        text(taxLabel).substringAfter("$").toDouble()

    fun getTotal(): Double =
        text(totalLabel).substringAfter("$").toDouble()

    fun finish(): CheckoutCompletePage {
        click(finishButton)
        return CheckoutCompletePage(driver)
    }

    fun cancel(): ProductsPage {
        click(cancelButton)
        return ProductsPage(driver)
    }
}
