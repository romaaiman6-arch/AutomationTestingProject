package org.example.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;
    public HomePage(WebDriver driver) {
        this.driver=driver;
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

    }
   //locators
   private By products = By.cssSelector("a[href='/products']");
    private  By carts = By.linkText("Cart");
    private  By signuplogin = By.linkText("Signup / Login");
    private By Testcases =By.linkText("Test Cases");
    private By contactus =By.linkText("Contact us");
    private By loggedInText = By.xpath("//a[contains(text(),'Logged in as')]");
    private By logoutButton = By.xpath("//a[contains(normalize-space(.),'Logout')]");

    //ACTIOS
    public ProductPage clickproducts (){
        driver.findElement(products).click();
        return new ProductPage(driver);
    }
    public CartPage clickcart(){
        driver.findElement(carts).click();
        return new CartPage(driver);
    }
    public LoginPage clicksignlogin(){
        wait.until(
                ExpectedConditions.elementToBeClickable(signuplogin)
        ).click();
        return new LoginPage(driver);

    }


    public ContactUsPage clickcontactus(){
        driver.findElement(contactus).click();
        return new ContactUsPage(driver);

    }
    public String getLoggedInText() {
        return driver.findElement(loggedInText).getText();
    }

    public boolean isUserLoggedIn() {
        return driver.findElement(loggedInText).isDisplayed();
    }
    public LoginPage clickLogout() {
        wait.until(
                ExpectedConditions.elementToBeClickable(logoutButton)
        ).click();
        return new LoginPage(driver);
    }
    }








