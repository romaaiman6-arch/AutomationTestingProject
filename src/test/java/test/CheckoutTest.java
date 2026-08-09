package test;

import base.BaseTest;
import org.example.Pages.*;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {
    @Test
    public void CheckoutTest() {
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
        checkOutPage.isDeliveryAddressDisplayed();
        checkOutPage.isBillingAddressDisplayed();
        checkOutPage.clickPlaceOrder();
    }
}
