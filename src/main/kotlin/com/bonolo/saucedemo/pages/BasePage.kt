package com.bonolo.saucedemo.pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

abstract class BasePage(protected val driver: WebDriver) {

    protected val wait: WebDriverWait = WebDriverWait(driver, Duration.ofSeconds(10))

    protected fun visible(locator: By): WebElement =
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator))

    protected fun clickable(locator: By): WebElement =
        wait.until(ExpectedConditions.elementToBeClickable(locator))

    protected fun visibleAll(locator: By): List<WebElement> =
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator))

    protected fun click(locator: By) = clickable(locator).click()

    protected fun type(locator: By, text: String) {
        val el = visible(locator)
        el.clear()
        el.sendKeys(text)
    }

    protected fun text(locator: By): String = visible(locator).text

    protected fun isDisplayed(locator: By): Boolean =
        try {
            driver.findElement(locator).isDisplayed
        } catch (e: Exception) {
            false
        }

    fun currentUrl(): String = driver.currentUrl
}
