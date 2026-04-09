package com.autoheal.mobile;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ElementUtils {
    private AppiumDriver driver;

    public ElementUtils(AppiumDriver driver) {
        this.driver = driver;
    }

    public WebElement findElementAutoHeal(String primary, String... alternatives) {
        try {
            return driver.findElement(By.xpath(primary));
        } catch (Exception e) {
            for (String alt : alternatives) {
                try {
                    return driver.findElement(By.xpath(alt));
                } catch (Exception ex) {
                    // Continue to next
                }
            }
            throw new RuntimeException("Element not found with any locator: " + primary);
        }
    }
}