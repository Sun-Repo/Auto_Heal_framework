package com.autoheal.mobile;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {
    protected AppiumDriver driver;
    protected ElementUtils elementUtils;

    @BeforeMethod
    public void setUp() throws MalformedURLException, IOException {
        Properties props = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        props.load(fis);

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName(props.getProperty("android.platform.name"));
        options.setPlatformVersion(props.getProperty("android.platform.version"));
        options.setDeviceName(props.getProperty("android.device.name"));
        options.setAutomationName(props.getProperty("android.automation.name"));
        
        String appPath = props.getProperty("android.app.path");
        if (appPath != null && !appPath.trim().isEmpty()) {
            File appFile = new File(appPath);
            if (appFile.exists()) {
                options.setApp(appFile.getAbsolutePath());
            } else {
                System.out.println("[WARN] App APK not found at " + appPath + ". Using package/activity to launch the installed app.");
            }
        }

        options.setAppPackage(props.getProperty("android.app.package"));
        options.setAppActivity(props.getProperty("android.app.activity"));
        options.setAppWaitPackage(props.getProperty("android.app.package"));
        options.setAppWaitActivity(props.getProperty("android.app.activity"));
        options.setAutoGrantPermissions(true);
        options.setNoReset(true);

        driver = new AndroidDriver(new URL(props.getProperty("android.appium.server.url")), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        elementUtils = new ElementUtils(driver);
        System.out.println("[INFO] Appium session started, app launch attempted.");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}