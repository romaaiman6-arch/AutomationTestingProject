package test;

import base.BaseTest;
import org.example.Pages.ContactUsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidContactUsSubmission extends BaseTest {
    @Test
    public void submitContactUsFormWithoutEmail() {
        ContactUsPage contactUsPage = homePage.clickcontactus();
        contactUsPage.enterName("Mariam");
        contactUsPage.enterEmail("mariam@gmail.com");
        contactUsPage.enterSubject("Website speed issue");
        contactUsPage.submitWithoutEmail();

        Assert.assertFalse(contactUsPage.isSuccessMessageVisible(),
                "Contact form should not be submitted without email");
    }
}
