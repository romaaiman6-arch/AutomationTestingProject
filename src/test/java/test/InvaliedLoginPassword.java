package test;

import base.BaseTest;
import org.example.Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvaliedLoginPassword extends BaseTest {
    @Test
    public void InvaliedLoginPassword() {
        LoginPage loginPage = homePage.clicksignlogin();
        loginPage.loginEmail("mariam45666@gmail.com");
        loginPage.loginpassword("128666");
        loginPage.clickLogin();

        Assert.assertEquals(loginPage.getIncorrectLoginMessage(),
                "Your email or password is incorrect!");
    }
}
