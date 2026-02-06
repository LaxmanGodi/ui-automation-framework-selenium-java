package com.laxman.uiautomation.tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.laxman.uiautomation.utils.ExtentManager;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class ExtentTestManager {

    private static final ConcurrentMap<Long, ExtentTest> tests = new ConcurrentHashMap<>();
    private static final ExtentReports extent = ExtentManager.getExtent();

    private ExtentTestManager() {}

    static ExtentTest startTest(String name, String description) {
        ExtentTest test = extent.createTest(name, description);
        tests.put(Thread.currentThread().getId(), test);
        return test;
    }

    public static ExtentTest getTest() {
        return tests.get(Thread.currentThread().getId());
    }

    public static void logInfo(String message) {
        getTest().log(Status.INFO, message);
    }
}
