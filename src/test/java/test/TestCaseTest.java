package test;

import base.BaseTest;
import org.example.Pages.TestCasesPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestCaseTest extends BaseTest {
    @Test
    public void TestCaseTest() {
        TestCasesPage testCasesPage = new TestCasesPage(driver);
        testCasesPage.TestcaseButton();

        Assert.assertTrue(testCasesPage.isTestCasesPageDisplayed(),
                "Test Cases page was not displayed");
        Assert.assertTrue(testCasesPage.getCurrentUrl().contains("/test_cases"),
                "Test Cases page did not load successfully");
    }
}
