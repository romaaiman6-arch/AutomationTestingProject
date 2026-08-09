package test;

import base.BaseTest;
import org.example.Pages.CartPage;
import org.example.Pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidCheckOUt extends BaseTest {
    @Test
    public void InvalidCheckOut() {
        ProductPage productPage = homePage.clickproducts();
        productPage.hoverOnFirstProduct();
        productPage.clickAddToCart();

        Assert.assertTrue(productPage.isAddedMessageDisplayed(), "Product was not added to cart");
        CartPage cartPage = productPage.clickViewCart();
        cartPage.clickprocescheckout();

        Assert.assertTrue(cartPage.isLoginRequiredMessageDisplayed(),
                "Register / Login message was not displayed");
    }
}
