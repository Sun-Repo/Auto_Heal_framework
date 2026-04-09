package com.autoheal.mobile.pages;

import com.autoheal.mobile.ElementUtils;
import org.openqa.selenium.WebElement;

public class LoginPage {
    private ElementUtils utils;

    public LoginPage(ElementUtils utils) {
        this.utils = utils;
    }

    public void selectEmailLogin() {
        String emailTab = "//android.widget.Button[@text='Email Login']";
        utils.findElementAutoHeal(emailTab).click();
    }

    public void enterEmail(String email) {
        String emailField = "//android.widget.EditText[@resource-id='email']";
        utils.findElementAutoHeal(emailField).sendKeys(email);
    }

    public void enterPassword(String password) {
        String passField = "//android.widget.EditText[@resource-id='password']";
        utils.findElementAutoHeal(passField).sendKeys(password);
    }

    public void selectMobileLogin() {
        String mobileTab = "//android.widget.Button[@text='Mobile Login']";
        utils.findElementAutoHeal(mobileTab).click();
    }

    public void enterMobile(String mobile) {
        String mobileField = "//android.widget.EditText[@resource-id='mobile']";
        utils.findElementAutoHeal(mobileField).sendKeys(mobile);
    }

    public void enterOTP(String otp) {
        String otpField = "//android.widget.EditText[@resource-id='otp']";
        utils.findElementAutoHeal(otpField).sendKeys(otp);
    }

    public void selectSSOLogin(String provider) {
        String ssoButton = "//android.widget.Button[@text='" + provider + " SSO']";
        utils.findElementAutoHeal(ssoButton).click();
    }

    public void enterSSOToken(String token) {
        String tokenField = "//android.widget.EditText[@resource-id='sso_token']";
        utils.findElementAutoHeal(tokenField).sendKeys(token);
    }

    public void clickLogin() {
        String loginButton = "//android.widget.Button[@resource-id='login_button']";
        utils.findElementAutoHeal(loginButton).click();
    }
}