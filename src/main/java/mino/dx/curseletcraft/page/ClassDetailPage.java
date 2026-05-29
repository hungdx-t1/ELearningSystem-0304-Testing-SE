package mino.dx.curseletcraft.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class ClassDetailPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Selector cho ô nhập tin nhắn
    private By messageInput = By.name("msgInput");
    
    // Selector cho nút Gửi
    private By sendButton = By.cssSelector("form button[type='submit']");
    
    // Selector cho danh sách các tin nhắn (bubble chat)
    private By messageBubbles = By.xpath("//div[contains(@class, 'flex-1')]//p[contains(@class, 'whitespace-pre-wrap')]");

    // Modal thêm sinh viên
    private By addStudentButton = By.xpath("//button[contains(., 'Thêm tay')]");
    private By emailOrCodeInput = By.cssSelector("input[formControlName='emailOrCode']");
    private By submitStudentButton = By.xpath("//button[contains(text(), 'Thêm ngay')]");

    public ClassDetailPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigateToClass(String classId) {
        // driver.get("http://localhost:4200/instructor/classes/" + classId + "/details");
        driver.get("http://localhost:4200/instructor/classes/" + classId);
        wait.until(ExpectedConditions.visibilityOfElementLocated(messageInput));
    }

    public void sendMessage(String message) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(messageInput));
        input.clear();
        input.sendKeys(message);

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(sendButton));
        btn.click();
    }

    public String getLastMessage() {
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(messageBubbles, 0));
        List<WebElement> messages = driver.findElements(messageBubbles);
        return messages.get(messages.size() - 1).getText();
    }

    public void clickAddStudentManually() {
        wait.until(ExpectedConditions.elementToBeClickable(addStudentButton)).click();
    }

    public void fillStudentEmail(String email) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(emailOrCodeInput));
        input.clear();
        input.sendKeys(email);
    }

    public void clickSubmitAddStudent() {
        wait.until(ExpectedConditions.elementToBeClickable(submitStudentButton)).click();
    }
}
