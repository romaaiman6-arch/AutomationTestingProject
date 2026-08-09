package test;

import base.BaseTest;
import org.example.Pages.HomePage;
import org.example.Pages.SignUpPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidSignupTest extends BaseTest {
    @Test
    public void signupWithExistingEmail() {
        HomePage homePage1 = new HomePage(driver);
        homePage1.clicksignlogin();
        SignUpPage signUpPage = new SignUpPage(driver);
        signUpPage.fillName("Mariam");
        signUpPage.fillEmail("mariam45666@gmail.com");
        signUpPage.clickSignup();

        Assert.assertTrue(signUpPage.isExistingEmailErrorDisplayed(),
                "Email Address already exist!");
    }
}
