package test;

import base.BaseTest;
import org.example.Pages.*;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {
    @Test
    public void CartTest() {
        homePage.clicksignlogin();

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginEmail("mariam45666@gmail.com");
        loginPage.loginpassword("123456");
        loginPage.clickLogin();
        ProductPage productPage = homePage.clickproducts();
        productPage.hoverOnFirstProduct();
        productPage.clickAddToCart();
        CartPage cartPage = productPage.clickViewCart();
        cartPage.clickprocescheckout();
    }
}
