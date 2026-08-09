package test;

import base.BaseTest;
import org.example.Pages.HomePage;
import org.example.Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogOutTest extends BaseTest {
    @Test
    public void LogoutTest() {
        LoginPage loginPage = homePage.clicksignlogin();
        loginPage.loginEmail("mariam45666@gmail.com");
        loginPage.loginpassword("123456");
        loginPage.clickLogin();

        Assert.assertTrue(homePage.isUserLoggedIn(), "User was not logged in successfully");
        Assert.assertEquals(homePage.getLoggedInText(), "Logged in as Mariam123678",
                "Logged-in username is incorrect");

        LoginPage loginPageAfterLogout = homePage.clickLogout();
        Assert.assertTrue(loginPageAfterLogout.isLoginPageDisplayed(),
                "Login section was not displayed after logout");
        Assert.assertTrue(loginPageAfterLogout.isSignupSectionDisplayed(),
                "Signup section was not displayed after logout");
        Assert.assertTrue(loginPageAfterLogout.getCurrentUrl().contains("/login"),
                "User was not redirected to Login/Signup page");
    }
}
