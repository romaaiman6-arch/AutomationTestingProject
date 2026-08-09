package test;

import base.BaseTest;
import org.example.Pages.ContactUsPage;
import org.example.Pages.HomePage;
import org.example.Pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ContactUs extends BaseTest {
    @Test
    public void ContactUs() {
        HomePage homePage1 = new HomePage(driver);
        homePage1.clicksignlogin();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginEmail("mariam45666@gmail.com");
        loginPage.loginpassword("123456");
        loginPage.clickLogin();

        Assert.assertTrue(homePage.isUserLoggedIn(), "User was not logged in successfully");
        Assert.assertEquals(homePage.getLoggedInText(), "Logged in as Mariam123678",
                "Logged-in username is incorrect");

        ContactUsPage contactUsPage = homePage1.clickcontactus();
        contactUsPage.enterName("mariam");
        contactUsPage.enterEmail("mariam45666@gmail.com");
        contactUsPage.enterSubject("about the speed ");
        contactUsPage.enterMessage("the website spend long time to work");
        contactUsPage.uploadFile("C:\\Users\\Mega Store\\Desktop\\Hello.java");
        contactUsPage.clickSubmit();
        contactUsPage.acceptAlert();

        Assert.assertTrue(contactUsPage.isSuccessMessageDisplayed(),
                "Contact Us success message was not displayed");
        contactUsPage.clickHome();
    }
}
