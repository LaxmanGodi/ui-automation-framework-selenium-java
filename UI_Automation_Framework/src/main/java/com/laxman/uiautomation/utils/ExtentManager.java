package com.laxman.uiautomation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentManager {

    private static ExtentReports extent;

    private ExtentManager() {
        // utility
    }

    public static ExtentReports getExtent() {
        if (extent == null) {
            extent = createInstance();
        }
        return extent;
    }

    private static ExtentReports createInstance() {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String reportPath = System.getProperty("user.dir")
                + "/reports/ExtentReport_" + timestamp + ".html";

        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
        spark.config().setDocumentTitle("UI Automation Report");
        spark.config().setReportName("E‑Commerce UI Test Results");
        spark.config().setTheme(Theme.STANDARD);

        ExtentReports extentReports = new ExtentReports();
        extentReports.attachReporter(spark);

        // Optional system info
        extentReports.setSystemInfo("Project", "E‑Commerce UI");
        extentReports.setSystemInfo("Tester", "Laxman");
        extentReports.setSystemInfo("Environment", ConfigReader.getProperty("env", "QA"));

        //Here I used ConfigReader.get("env", "QA"); if you don’t have this overload yet, just remove that line

        return extentReports;
    }
}
