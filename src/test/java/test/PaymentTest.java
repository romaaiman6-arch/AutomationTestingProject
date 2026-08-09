package test;

import base.BaseTest;
import org.example.Pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PaymentTest extends BaseTest {
    @Test
    public void PaymentTest() {
        homePage.clicksignlogin();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginEmail("mariam45666@gmail.com");
        loginPage.loginpassword("123456");
        loginPage.clickLogin();

        ProductPage productPage = homePage.clickproducts();
        productPage.hoverOnFirstProduct();
        productPage.clickAddToCart();
        CartPage cartPage = productPage.clickViewCart();
        CheckOutPage checkOutPage = cartPage.clickprocescheckout();
        PaymentPage paymentPage = checkOutPage.clickPlaceOrder();
        paymentPage.enterNameOnCard("mariam ");
        paymentPage.enterExpiryMonth("12");
        paymentPage.enterExpiryYear("12");
        paymentPage.enterCVC("123");
        paymentPage.enterCardNumber("2543987323676396");
        paymentPage.clickPayAndConfirm();

        Assert.assertTrue(paymentPage.isOrderPlacedSuccessfully1());
        Assert.assertTrue(paymentPage.isOrderPlacedSuccessfully2());
        paymentPage.clickContinue();
    }
}
