package mino.dx.curseletcraft.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * Page Object for Login Page.
 */
@SuppressWarnings({"FieldMayBeFinal", "FieldCanBeLocal", "CanBeFinal", "unused"})
public class LoginPage {
    private static final Logger logger = LoggerFactory.getLogger(LoginPage.class);
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(css = "input[formControlName='email']")
    private WebElement usernameField;

    @FindBy(css = "input[formControlName='password']")
    private WebElement passwordField;

    @FindBy(css = "button[type='submit']")
    private WebElement submitButton;

    @FindBy(xpath = "//button[contains(text(), 'Quên mật khẩu?')]")
    private WebElement forgotPasswordLink;

    @FindBy(css = "input[formControlName='otpCode']")
    private WebElement otpInputField;

    @FindBy(xpath = "//h2[contains(text(), 'Xác minh OTP')]")
    private WebElement verifyOtpHeading;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOf(usernameField));
        usernameField.clear();
        usernameField.sendKeys(username);
        logger.info("Entered username: {}", username);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
        logger.info("Entered password.");
    }

    public void clickSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        submitButton.click();
        logger.info("Clicked submit button.");
    }

    public boolean isSubmitButtonEnabled() {
        return submitButton.isEnabled();
    }

    public void clickForgotPassword() {
        wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink));
        forgotPasswordLink.click();
        logger.info("Clicked 'Quên mật khẩu?' link.");
    }

    public boolean isOtpScreenDisplayed() {
        try {
            // Chờ tối đa 10s xem dòng chữ 'Xác minh OTP' có hiện lên không
            wait.until(ExpectedConditions.visibilityOf(verifyOtpHeading));
            wait.until(ExpectedConditions.visibilityOf(otpInputField));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLoginSuccessful() {
        try {
            // Sau khi đăng nhập thành công, URL sẽ rời khỏi trang /login
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/login")));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
