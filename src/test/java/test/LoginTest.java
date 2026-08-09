package test;

import base.BaseTest;
import org.example.Pages.HomePage;
import org.example.Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void logintest() {
        HomePage homePage1 = new HomePage(driver);
        homePage1.clicksignlogin();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginEmail("mariam45666@gmail.com");
        loginPage.loginpassword("123456");
        loginPage.clickLogin();

        Assert.assertTrue(homePage.isUserLoggedIn());
        Assert.assertEquals(homePage.getLoggedInText(), "Logged in as Mariam123678");
    }
}
