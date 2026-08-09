package test;

import base.BaseTest;
import org.example.Pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class IvalidPayment extends BaseTest {
    @Test
    public void invalidPaymentInfo() {
        HomePage homePage1 = new HomePage(driver);
        homePage1.clicksignlogin();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginEmail("mariam45666@gmail.com");
        loginPage.loginpassword("123456");
        loginPage.clickLogin();

        ProductPage productPage = homePage.clickproducts();
        productPage.hoverOnFirstProduct();
        productPage.clickAddToCart();
        Assert.assertTrue(productPage.isAddedMessageDisplayed(), "Product was not added to cart");

        CartPage cartPage = productPage.clickViewCart();
        CheckOutPage checkoutPage = cartPage.clickprocescheckout();
        PaymentPage paymentPage = checkoutPage.clickPlaceOrder();

        Assert.assertTrue(driver.getCurrentUrl().contains("/payment"),
                "Payment page was not opened. Current URL: " + driver.getCurrentUrl());
        paymentPage.enterNameOnCard("Mariam");
        paymentPage.enterCVC("123");
        paymentPage.enterExpiryMonth("12");
        paymentPage.enterExpiryYear("2030");
        paymentPage.clickPayAndConfirm();

        Assert.assertTrue(paymentPage.isStillOnPaymentPage(),
                "Order should not be placed without a card number");
    }
}
