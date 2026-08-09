package test;

import base.BaseTest;
import org.example.Pages.HomePage;
import org.example.Pages.ProductDetails;
import org.example.Pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductDetailstest extends BaseTest {
    @Test
    public void ProductDetailstest() {
        HomePage homePage = new HomePage(driver);
        ProductPage productPage = homePage.clickproducts();

        Assert.assertTrue(driver.getCurrentUrl().contains("/products"),
                "Products page did not open successfully");
        productPage.openFirstProduct();

        ProductDetails productDetails = new ProductDetails(driver);
        Assert.assertEquals(productDetails.getProductName(), "Blue Top");
        Assert.assertTrue(productDetails.isProductDetailsDisplayed(),
                "Product details were not displayed");
        Assert.assertEquals(productDetails.getProductPrice(), "Rs. 500");
    }
}
