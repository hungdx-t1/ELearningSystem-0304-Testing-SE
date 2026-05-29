package mino.dx.curseletcraft;

import mino.dx.curseletcraft.base.BaseTest;
import mino.dx.curseletcraft.page.LoginPage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for Login functionality.
 */
public class LoginTest extends BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(LoginTest.class);

    @Test
    public void testValidLogin() {
        logger.info("Starting testValidLogin");
        driver.get("http://localhost:4200/login");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("npvhien.mocking@gmail.com");
        loginPage.enterPassword("Default@123");
        loginPage.clickSubmit();

        Assert.assertTrue(loginPage.isLoginSuccessful(), "Login should be successful");
        logger.info("testValidLogin passed");
    }

    @Test
    public void testInvalidLogin() {
        logger.info("Starting testInvalidLogin");
        driver.get("http://localhost:4200/login");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("invalid@gmail.com");
        loginPage.enterPassword("WrongPassword123");
        loginPage.clickSubmit();

        Assert.assertFalse(loginPage.isLoginSuccessful(), "Login should fail");
        logger.info("testInvalidLogin passed");
    }

    @Test
    public void testMissingPassword() {
        logger.info("Starting testMissingPassword");
        driver.get("http://localhost:4200/login");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("npvhien.mocking@gmail.com");
        loginPage.enterPassword("");

        if (loginPage.isSubmitButtonEnabled()) {
            loginPage.clickSubmit();
            Assert.assertFalse(loginPage.isLoginSuccessful(), "Login should fail when password is missing");
        } else {
            Assert.assertFalse(loginPage.isSubmitButtonEnabled(),
                    "Submit button should be disabled when password is missing");
        }
        logger.info("testMissingPassword passed");
    }

    @Test
    public void testMissingEmail() {
        logger.info("Starting testMissingEmail");
        driver.get("http://localhost:4200/login");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("");
        loginPage.enterPassword("Default@123");

        if (loginPage.isSubmitButtonEnabled()) {
            loginPage.clickSubmit();
            Assert.assertFalse(loginPage.isLoginSuccessful(), "Login should fail when email is missing");
        } else {
            Assert.assertFalse(loginPage.isSubmitButtonEnabled(),
                    "Submit button should be disabled when email is missing");
        }
        logger.info("testMissingEmail passed");
    }

    @Test
    public void testMissingBoth() {
        logger.info("Starting testMissingBoth");
        driver.get("http://localhost:4200/login");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("");
        loginPage.enterPassword("");

        if (loginPage.isSubmitButtonEnabled()) {
            loginPage.clickSubmit();
            Assert.assertFalse(loginPage.isLoginSuccessful(), "Login should fail when both fields are missing");
        } else {
            Assert.assertFalse(loginPage.isSubmitButtonEnabled(),
                    "Submit button should be disabled when both fields are missing");
        }
        logger.info("testMissingBoth passed");
    }
}
