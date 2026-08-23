# SauceDemo Selenium Framework (Kotlin)

Page Object Model automation framework for [saucedemo.com](https://www.saucedemo.com/), built with Kotlin, Selenium WebDriver, TestNG, and WebDriverManager.

## Stack
- Kotlin 1.9
- Selenium WebDriver 4.23
- TestNG 7.10
- WebDriverManager (auto driver binaries, no manual chromedriver setup)
- Maven

## Project structure
```
src/main/kotlin/com/bonolo/saucedemo/
  base/DriverFactory.kt        # thread-safe WebDriver creation/teardown
  pages/                       # Page Object classes
    BasePage.kt
    LoginPage.kt
    ProductsPage.kt
    CartPage.kt
    CheckoutStepOnePage.kt
    CheckoutStepTwoPage.kt
    CheckoutCompletePage.kt

src/test/kotlin/com/bonolo/saucedemo/tests/
  BaseTest.kt                  # @BeforeMethod/@AfterMethod driver lifecycle + user constants
  LoginTest.kt
  CartTest.kt
  CheckoutTest.kt

testng.xml                     # suite definition, runs tests in parallel
```

## Running the tests

Standard run (Chrome):
```bash
mvn test
```

Firefox:
```bash
mvn test -Dbrowser=firefox
```

Headless (CI):
```bash
mvn test -Dheadless=true
```

## Design notes
- **Page Object Model**: every page returns the next page object from its action methods (e.g. `loginPage.login(...)` returns `ProductsPage`), so tests read like a user journey and stay decoupled from locators.
- **DriverFactory** uses a `ThreadLocal<WebDriver>` so `parallel="methods"` in testng.xml runs safely without tests stepping on each other's driver instance.
- **BaseTest.Users** centralizes the SauceDemo test accounts (`standard_user`, `locked_out_user`, etc.) so tests reference them by name instead of hardcoded strings.
- Locators use `id`/`className` where SauceDemo's DOM is stable; add-to-cart/remove buttons use the product slug pattern (`add-to-cart-<slug>`, `remove-<slug>`) that the site generates per product.

## Extending
- Add a new page: extend `BasePage`, define locators as `private val`, expose actions that return the next page.
- Add new users/tests: add constants to `BaseTest.Users` and a new `@Test` method.
- Swap assertion style: TestNG's `Assert` is used throughout — easy to swap for AssertJ or Kotest if you'd rather use fluent assertions later.
