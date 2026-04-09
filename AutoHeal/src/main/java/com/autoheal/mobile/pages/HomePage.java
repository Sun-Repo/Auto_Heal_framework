package com.autoheal.mobile.pages;

import com.autoheal.mobile.ElementUtils;
import org.openqa.selenium.WebElement;

public class HomePage {
    private ElementUtils utils;

    public HomePage(ElementUtils utils) {
        this.utils = utils;
    }

    public void addItemToCart(String item) {
        String primary = "//android.widget.TextView[@text='" + item + "']";
        String alt1 = "//*[@text='" + item + "']";
        utils.findElementAutoHeal(primary, alt1).click();
    }

    public boolean isPrivilegedBadgeDisplayed() {
        String privilegedBadge = "//android.widget.TextView[@resource-id='privileged_badge']";
        try {
            return utils.findElementAutoHeal(privilegedBadge).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isHomeElementDisplayed() {
        String homeElement = "//android.widget.TextView[@resource-id='home_title']";
        try {
            return utils.findElementAutoHeal(homeElement).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}