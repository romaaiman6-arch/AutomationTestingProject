package test;

import base.BaseTest;
import org.example.Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidLoginTest extends BaseTest {
    @Test
    public void verifyLoginFailsWithIncorrectData() {
        LoginPage loginPage = homePage.clicksignlogin();
        loginPage.loginEmail("wrongemail@gmail.com");
        loginPage.loginpassword("wrongPassword123");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.isIncorrectLoginMessageDisplayed(),
                "Incorrect login error message was not displayed");
        Assert.assertEquals(loginPage.getIncorrectLoginMessage(),
                "Your email or password is incorrect!",
                "Incorrect error message was displayed");
    }
}
