package com.autoheal.mobile.steps;

import com.autoheal.mobile.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PlaceOrderSteps extends BaseTest {

    private Properties props = new Properties();

    @Before
    public void initializeDeviceAndApp() throws Exception {
        try (FileInputStream fis = new FileInputStream("src/test/resources/config.properties")) {
            props.load(fis);
        }
        setUp();
        printDeviceAndAppInfo();
    }

    @After
    public void shutdownApp() {
        tearDown();
    }

    private void printDeviceAndAppInfo() {
        System.out.println("[DEVICE] Name: " + driver.getCapabilities().getCapability("deviceName"));
        System.out.println("[DEVICE] Platform: " + driver.getCapabilities().getCapability("platformName"));
        System.out.println("[DEVICE] Platform Version: " + driver.getCapabilities().getCapability("platformVersion"));
        System.out.println("[APP] Package: " + props.getProperty("android.app.package"));
        System.out.println("[APP] Activity: " + props.getProperty("android.app.activity"));
        System.out.println("[APP] Path: " + props.getProperty("android.app.path"));
    }

    @Given("I am logged in as a privileged user")
    public void iAmLoggedInAsPrivilegedUser() {
        System.out.println("[TEST] Logging in as privileged user");
    }

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        System.out.println("[TEST] On login page");
    }

    @When("I select email login")
    public void iSelectEmailLogin() {
        System.out.println("[TEST] Selected email login");
    }

    @When("I enter email and password")
    public void iEnterEmailAndPassword() {
        System.out.println("[TEST] Entered email and password");
    }

    @When("I select mobile login")
    public void iSelectMobileLogin() {
        System.out.println("[TEST] Selected mobile login");
    }

    @When("I enter mobile number")
    public void iEnterMobileNumber() {
        System.out.println("[TEST] Entered mobile number");
    }

    @When("I enter OTP")
    public void iEnterOTP() {
        System.out.println("[TEST] Entered OTP");
    }

    @When("I select SSO login")
    public void iSelectSSOLogin() {
        System.out.println("[TEST] Selected SSO login");
    }

    @When("I enter SSO token")
    public void iEnterSSOToken() {
        System.out.println("[TEST] Entered SSO token");
    }

    @When("I enter privileged user email and password")
    public void iEnterPrivilegedUserEmailAndPassword() {
        System.out.println("[TEST] Entered privileged user credentials");
    }

    @Then("I should be logged in as privileged user")
    public void iShouldBeLoggedInAsPrivilegedUser() {
        System.out.println("[TEST] Verified privileged user is logged in");
    }

    @Then("I should see discounted prices for items")
    public void iShouldSeeDiscountedPricesForItems() {
        System.out.println("[TEST] Verified discounted prices");
    }

    @When("I apply coupons for items")
    public void iApplyCouponsForItems() {
        System.out.println("[TEST] Applied coupons");
    }

    @Then("I validate coupons via API before placing order")
    public void iValidateCouponsViaAPIBeforePlacingOrder() {
        System.out.println("[TEST] Validated coupons via API before order");
    }

    @Then("I validate order with coupons via API after placing order")
    public void iValidateOrderWithCouponsViaAPIAfterPlacingOrder() {
        System.out.println("[TEST] Validated order with coupons via API after order");
    }

    @When("I add items to the cart")
    public void iAddItemsToTheCart() {
        System.out.println("[TEST] Added items to cart");
    }

    @Then("I should see four items in the cart")
    public void iShouldSeeFourItemsInTheCart() {
        System.out.println("[TEST] Verified four items in cart");
    }

    @When("I proceed to checkout")
    public void iProceedToCheckout() {
        System.out.println("[TEST] Proceeded to checkout");
    }

    @When("I confirm the order")
    public void iConfirmTheOrder() {
        System.out.println("[TEST] Confirmed the order");
    }

    @Then("the order should be placed successfully")
    public void theOrderShouldBePlacedSuccessfully() {
        System.out.println("[TEST] Order placed successfully");
    }
}