package com.bonolo.saucedemo.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver

class CheckoutStepOnePage(driver: WebDriver) : BasePage(driver) {

    private val firstNameField = By.id("first-name")
    private val lastNameField = By.id("last-name")
    private val postalCodeField = By.id("postal-code")
    private val continueButton = By.id("continue")
    private val errorMessage = By.cssSelector("h3[data-test='error']")

    fun fillInfo(firstName: String, lastName: String, postalCode: String): CheckoutStepOnePage {
        type(firstNameField, firstName)
        type(lastNameField, lastName)
        type(postalCodeField, postalCode)
        return this
    }

    fun continueCheckout(): CheckoutStepTwoPage {
        click(continueButton)
        return CheckoutStepTwoPage(driver)
    }

    fun getErrorMessage(): String = text(errorMessage)
}
