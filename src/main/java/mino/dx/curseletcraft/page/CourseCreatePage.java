package mino.dx.curseletcraft.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CourseCreatePage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By titleInput = By.cssSelector("input[formControlName='title']");
    private By descriptionInput = By.cssSelector("textarea[formControlName='description']");
    private By thumbnailInput = By.cssSelector("input[formControlName='thumbnailUrl']");
    private By isPublicCheckbox = By.cssSelector("input[formControlName='isPublic']");
    private By submitButton = By.cssSelector("button[type='submit']");

    public CourseCreatePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigateToPage() {
        driver.get("http://localhost:4200/instructor/courses/create");
        wait.until(ExpectedConditions.visibilityOfElementLocated(titleInput));
    }

    public void fillCourseInfo(String title, String description, String thumbnailUrl, boolean isPublic) {
        WebElement titleElem = wait.until(ExpectedConditions.visibilityOfElementLocated(titleInput));
        titleElem.clear();
        titleElem.sendKeys(title);

        WebElement descElem = driver.findElement(descriptionInput);
        descElem.clear();
        descElem.sendKeys(description);

        if (thumbnailUrl != null && !thumbnailUrl.isEmpty()) {
            WebElement thumbElem = driver.findElement(thumbnailInput);
            thumbElem.clear();
            thumbElem.sendKeys(thumbnailUrl);
        }

        WebElement checkbox = driver.findElement(isPublicCheckbox);
        if (isPublic != checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public void clickSubmit() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        btn.click();
    }
}
