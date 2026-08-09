package test;

import base.BaseTest;
import org.example.Pages.Accountinformationpage;
import org.example.Pages.HomePage;
import org.example.Pages.SignUpPage;
import org.testng.annotations.Test;

public class RegisterTest extends BaseTest {
    @Test
    public void Resitesrtestcase() throws InterruptedException {
        HomePage homePage1 = new HomePage(driver);
        homePage1.clicksignlogin();

        SignUpPage signUpPage = new SignUpPage(driver);
        signUpPage.fillName("Mariam123678");
        signUpPage.fillEmail("mariam45666@gmail.com");
        signUpPage.clickSignup();
        Thread.sleep(3000);

        Accountinformationpage accountInformationPage = new Accountinformationpage(driver);
        accountInformationPage.enterPassword("123456");
        accountInformationPage.enterAddress("33 cairo ");
        accountInformationPage.enterZipCode("1286");
        accountInformationPage.enterCity("cairo");
        accountInformationPage.enterMobileNumber("01211798852");
        accountInformationPage.enterLastName("ayman");
        accountInformationPage.enterFirstName("mariam ");
        accountInformationPage.enterState("canda ");
        accountInformationPage.clickCreateAccount();
        Thread.sleep(5000);
    }
}
