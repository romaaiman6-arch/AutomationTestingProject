package test;

import base.BaseTest;
import org.example.Pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvaliedProdctSearch extends BaseTest {
    @Test
    public void InvaliedProductSearch() {
        ProductPage productPage = homePage.clickproducts();
        productPage.searchForProduct("invalid-product-12345");

        Assert.assertEquals(productPage.getSearchResultsCount(), 0,
                "Products appeared for invalid search text");
    }
}
