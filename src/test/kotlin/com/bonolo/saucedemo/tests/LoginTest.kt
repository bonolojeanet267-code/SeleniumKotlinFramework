package com.bonolo.saucedemo.tests

import org.testng.Assert.assertEquals
import org.testng.Assert.assertTrue
import org.testng.annotations.Test

class LoginTest : BaseTest() {

    @Test(description = "Standard user can log in successfully")
    fun standardUserLoginSucceeds() {
        val productsPage = loginPage.login(Users.STANDARD, Users.PASSWORD)
        assertTrue(productsPage.isLoaded(), "Products page should load after login")
    }

    @Test(description = "Locked out user sees an error message")
    fun lockedOutUserSeesError() {
        loginPage.login(Users.LOCKED_OUT, Users.PASSWORD)
        assertTrue(loginPage.isErrorDisplayed(), "Error message should be shown")
        assertEquals(
            loginPage.getErrorMessage(),
            "Epic sadface: Sorry, this user has been locked out."
        )
    }

    @Test(description = "Invalid credentials are rejected")
    fun invalidCredentialsRejected() {
        loginPage.login("invalid_user", "wrong_password")
        assertTrue(loginPage.isErrorDisplayed(), "Error message should be shown")
        assertEquals(
            loginPage.getErrorMessage(),
            "Epic sadface: Username and password do not match any user in this service"
        )
    }

    @Test(description = "Blank username is rejected")
    fun blankUsernameRejected() {
        loginPage.login("", Users.PASSWORD)
        assertTrue(loginPage.isErrorDisplayed())
        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username is required")
    }

    @Test(description = "Blank password is rejected")
    fun blankPasswordRejected() {
        loginPage.login(Users.STANDARD, "")
        assertTrue(loginPage.isErrorDisplayed())
        assertEquals(loginPage.getErrorMessage(), "Epic sadface: Password is required")
    }
}
