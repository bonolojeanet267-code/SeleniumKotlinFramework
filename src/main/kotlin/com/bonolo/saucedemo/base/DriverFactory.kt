package com.bonolo.saucedemo.base

import io.github.bonigarcia.wdm.WebDriverManager
import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions
import org.openqa.selenium.firefox.FirefoxDriver
import org.openqa.selenium.firefox.FirefoxOptions
import java.time.Duration

object DriverFactory {

    private val driverThreadLocal = ThreadLocal<WebDriver>()

    val driver: WebDriver
        get() = driverThreadLocal.get()
            ?: throw IllegalStateException("Driver not initialized. Call createDriver() first.")

    fun createDriver(browser: String = System.getProperty("browser", "chrome")): WebDriver {
        val newDriver: WebDriver = when (browser.lowercase()) {
            "firefox" -> {
                WebDriverManager.firefoxdriver().setup()
                val options = FirefoxOptions()
                if (isHeadless()) options.addArguments("-headless")
                FirefoxDriver(options)
            }
            else -> {
                WebDriverManager.chromedriver().setup()
                val options = ChromeOptions()
                options.addArguments("--remote-allow-origins=*")
                options.addArguments("--window-size=1920,1080")
                if (isHeadless()) options.addArguments("--headless=new")
                ChromeDriver(options)
            }
        }

        newDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5))
        newDriver.manage().window().maximize()
        driverThreadLocal.set(newDriver)
        return newDriver
    }

    fun quitDriver() {
        driverThreadLocal.get()?.quit()
        driverThreadLocal.remove()
    }

    private fun isHeadless(): Boolean =
        System.getProperty("headless", "false").toBoolean()
}
