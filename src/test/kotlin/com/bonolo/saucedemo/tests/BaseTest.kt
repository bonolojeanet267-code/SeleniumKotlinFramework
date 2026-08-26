package com.bonolo.saucedemo.tests

import com.bonolo.saucedemo.base.DriverFactory
import com.bonolo.saucedemo.pages.LoginPage
import org.openqa.selenium.WebDriver
import org.testng.annotations.AfterMethod
import org.testng.annotations.BeforeMethod

abstract class BaseTest {

    protected lateinit var driver: WebDriver
    protected lateinit var loginPage: LoginPage

    object Users {
        const val STANDARD = "standard_user"
        const val LOCKED_OUT = "locked_out_user"
        const val PROBLEM = "problem_user"
        const val PERFORMANCE_GLITCH = "performance_glitch_user"
        const val ERROR = "error_user"
        const val VISUAL = "visual_user"
        const val PASSWORD = "secret_sauce"
    }

    @BeforeMethod
    fun setUp() {
        driver = DriverFactory.createDriver()
        loginPage = LoginPage(driver).open()
    }

    @AfterMethod
    fun tearDown() {
        DriverFactory.quitDriver()
    }

    fun currentDriverOrNull(): WebDriver? = if (::driver.isInitialized) driver else null
}
