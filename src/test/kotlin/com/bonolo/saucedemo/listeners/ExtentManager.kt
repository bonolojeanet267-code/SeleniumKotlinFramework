package com.bonolo.saucedemo.listeners

import com.aventstack.extentreports.ExtentReports
import com.aventstack.extentreports.reporter.ExtentSparkReporter
import java.text.SimpleDateFormat
import java.util.Date

object ExtentManager {

    val instance: ExtentReports by lazy { createInstance() }

    private fun createInstance(): ExtentReports {
        val timestamp = SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(Date())
        val reportPath = "target/extent-reports/SauceDemo-TestReport-$timestamp.html"

        val sparkReporter = ExtentSparkReporter(reportPath)
        sparkReporter.config().apply {
            documentTitle = "SauceDemo Automation Report"
            reportName = "SauceDemo Selenium (Kotlin) Test Results"
            theme = com.aventstack.extentreports.reporter.configuration.Theme.DARK
        }

        val extent = ExtentReports()
        extent.attachReporter(sparkReporter)
        extent.setSystemInfo("Project", "saucedemo-selenium-kotlin")
        extent.setSystemInfo("Environment", "QA")
        extent.setSystemInfo("Browser", System.getProperty("browser", "chrome"))
        extent.setSystemInfo("OS", System.getProperty("os.name"))

        return extent
    }
}