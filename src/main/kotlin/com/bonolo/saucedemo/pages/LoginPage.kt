package com.bonolo.saucedemo.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver

class LoginPage(driver: WebDriver) : BasePage(driver) {

    private val usernameField = By.id("user-name")
    private val passwordField = By.id("password")
    private val loginButton = By.id("login-button")
    private val errorMessage = By.cssSelector("h3[data-test='error']")

    companion object {
        const val URL = "https://www.saucedemo.com/"
    }

    fun open(): LoginPage {
        driver.get(URL)
        return this
    }

    fun login(username: String, password: String): ProductsPage {
        type(usernameField, username)
        type(passwordField, password)
        click(loginButton)
        return ProductsPage(driver)
    }

    fun getErrorMessage(): String = text(errorMessage)

    fun isErrorDisplayed(): Boolean = isDisplayed(errorMessage)
}
