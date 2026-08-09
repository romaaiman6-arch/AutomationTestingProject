package test;

import base.BaseTest;
import org.example.Pages.CartPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutEmptyCart extends BaseTest {
    @Test
    public void CheckoutEmptyCart() {
        CartPage cartPage = homePage.clickcart();
        Assert.assertTrue(cartPage.isCartEmpty(), "Cart was expected to be empty");
        Assert.assertTrue(cartPage.getEmptyCartMessage().contains("Cart is empty!"),
                "Incorrect empty cart message");
        Assert.assertFalse(cartPage.isProceedToCheckoutDisplayed(),
                "Checkout button should not be displayed for an empty cart");
    }
}
