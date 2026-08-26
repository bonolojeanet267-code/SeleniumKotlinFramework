package com.bonolo.saucedemo.listeners

import com.aventstack.extentreports.ExtentTest
import com.aventstack.extentreports.Status
import com.bonolo.saucedemo.tests.BaseTest
import org.openqa.selenium.OutputType
import org.openqa.selenium.TakesScreenshot
import org.testng.ITestContext
import org.testng.ITestListener
import org.testng.ITestResult
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date

class ExtentTestListener : ITestListener {

    private val extentTestThreadLocal = ThreadLocal<ExtentTest>()

    override fun onTestStart(result: ITestResult) {
        val test = ExtentManager.instance.createTest(
            result.method.methodName,
            result.method.description ?: ""
        )
        test.assignCategory(result.testClass.name.substringAfterLast("."))
        extentTestThreadLocal.set(test)
    }

    override fun onTestSuccess(result: ITestResult) {
        extentTestThreadLocal.get().log(Status.PASS, "Test passed")
    }

    override fun onTestFailure(result: ITestResult) {
        val test = extentTestThreadLocal.get()
        test.log(Status.FAIL, result.throwable)

        val screenshotPath = captureScreenshot(result)
        if (screenshotPath != null) {
            test.addScreenCaptureFromPath(screenshotPath)
        }
    }

    override fun onTestSkipped(result: ITestResult) {
        val test = extentTestThreadLocal.get()
        if (result.throwable != null) {
            test.log(Status.SKIP, result.throwable)
        } else {
            test.log(Status.SKIP, "Test skipped")
        }
    }

    override fun onFinish(context: ITestContext) {
        ExtentManager.instance.flush()
    }

    private fun captureScreenshot(result: ITestResult): String? {
        val instance = result.instance as? BaseTest ?: return null
        val driver = instance.currentDriverOrNull() ?: return null

        return try {
            val screenshotDir = File("target/extent-reports/screenshots")
            if (!screenshotDir.exists()) screenshotDir.mkdirs()

            val timestamp = SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS").format(Date())
            val fileName = "${result.method.methodName}_$timestamp.png"
            val destination = File(screenshotDir, fileName)

            val sourceFile = (driver as TakesScreenshot).getScreenshotAs(OutputType.FILE)
            sourceFile.copyTo(destination, overwrite = true)

            "screenshots/${destination.name}"
        } catch (e: Exception) {
            null
        }
    }
}