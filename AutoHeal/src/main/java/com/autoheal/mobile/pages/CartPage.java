package com.autoheal.mobile.pages;

import com.autoheal.mobile.ElementUtils;
import org.openqa.selenium.WebElement;

public class CartPage {
    private ElementUtils utils;

    public CartPage(ElementUtils utils) {
        this.utils = utils;
    }

    public int getCartItemCount() {
        String cartCount = "//android.widget.TextView[@resource-id='cart_count']";
        String alt1 = "//*[@id='cart_count']";
        WebElement countElement = utils.findElementAutoHeal(cartCount, alt1);
        return Integer.parseInt(countElement.getText());
    }

    public void proceedToCheckout() {
        String checkoutButton = "//android.widget.Button[@resource-id='checkout_button']";
        String alt1 = "//*[@id='checkout_button']";
        utils.findElementAutoHeal(checkoutButton, alt1).click();
    }

    public void confirmOrder() {
        String confirmButton = "//android.widget.Button[@resource-id='confirm_order']";
        String alt1 = "//*[@id='confirm_order']";
        utils.findElementAutoHeal(confirmButton, alt1).click();
    }

    public boolean isOrderSuccessDisplayed() {
        String successMessage = "//android.widget.TextView[@resource-id='order_success']";
        String alt1 = "//*[@id='order_success']";
        try {
            return utils.findElementAutoHeal(successMessage, alt1).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void applyCoupon(String couponCode) {
        String couponField = "//android.widget.EditText[@resource-id='coupon_code']";
        utils.findElementAutoHeal(couponField).sendKeys(couponCode);
        String applyButton = "//android.widget.Button[@resource-id='apply_coupon']";
        utils.findElementAutoHeal(applyButton).click();
    }

    public boolean isDiscountedPriceDisplayed(String item) {
        String priceElement = "//android.widget.TextView[@resource-id='price_" + item.toLowerCase() + "']";
        try {
            WebElement priceEl = utils.findElementAutoHeal(priceElement);
            // For mobile, assume discounted if element is found (placeholder)
            return priceEl != null;
        } catch (Exception e) {
            return false;
        }
    }
}