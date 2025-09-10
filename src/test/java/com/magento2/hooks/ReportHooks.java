package com.magento2.hooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.magento2.core.BaseTest;   // ✅ use BaseTest.driver
import com.magento2.core.ExtentReportManager;
import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.util.Base64;

public class ReportHooks {
    private static ExtentReports report;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Before
    public void beforeScenario(Scenario scenario) {
        if (report == null) {
            report = ExtentReportManager.getReportInstance();
            System.out.println("Extent Report initialized...");
        }
        ExtentTest extentTest = report.createTest(scenario.getName());
        test.set(extentTest);
        extentTest.info("Scenario started: " + scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {
        ExtentTest extentTest = test.get();
        if (extentTest != null) {
            if (scenario.isFailed()) {
                try {
                    File screenshotFile = ((TakesScreenshot) BaseTest.getDriver()).getScreenshotAs(OutputType.FILE);
                    String screenshotDir = "src/main/resources/FailedTCScreenshots/";
                    new File(screenshotDir).mkdirs();

                    String filePath = screenshotDir + scenario.getName().replaceAll("[^a-zA-Z0-9]", "_")
                            + "_" + System.currentTimeMillis() + ".png";

                    java.nio.file.Files.copy(screenshotFile.toPath(), new File(filePath).toPath());

                    byte[] fileContent = java.nio.file.Files.readAllBytes(screenshotFile.toPath());
                    String base64Screenshot = "data:image/png;base64," +
                            Base64.getEncoder().encodeToString(fileContent);

                    extentTest.fail("❌ Scenario failed: " + scenario.getName(),
                            MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());

                    System.out.println("❌ Scenario failed: " + scenario.getName() +
                            " (Screenshot saved at: " + filePath + ")");

                } catch (Exception e) {
                    e.printStackTrace();
                    extentTest.fail("❌ Failed to capture screenshot due to: " + e.getMessage());
                }
            } else {
                extentTest.pass("✅ Scenario passed: " + scenario.getName());
                System.out.println("✅ Scenario passed: " + scenario.getName());
            }
        }
    }

    @AfterAll
    public static void afterAll() {
        if (report != null) {
            report.flush();
            System.out.println("Extent Report flushed after ALL scenarios...");
        }
    }
}
