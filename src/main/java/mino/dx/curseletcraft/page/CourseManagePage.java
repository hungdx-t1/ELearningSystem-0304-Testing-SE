package mino.dx.curseletcraft.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CourseManagePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Nút Thêm bài học của Chương đầu tiên
    private By addLessonButton = By.xpath("(//button[contains(text(), '+ Thêm Bài học')])[1]");
    
    // Modal selectors
    private By typeSelect = By.cssSelector("select[formControlName='type']");
    private By titleInput = By.cssSelector("input[formControlName='title']");
    private By fileInput = By.cssSelector("input[type='file']");
    private By saveButton = By.xpath("//button[normalize-space()='Lưu Bài Học']");

    // Nút xuất bảng điểm (lấy nút đầu tiên tìm thấy)
    private By exportGradesButton = By.xpath("(//button[contains(., 'Xuất bảng điểm')])[1]");

    public CourseManagePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void navigateToManageCourse(String courseId) {
        driver.get("http://localhost:4200/instructor/courses/" + courseId + "/manage");
        wait.until(ExpectedConditions.visibilityOfElementLocated(addLessonButton));
    }

    public void clickAddLessonFirstChapter() {
        wait.until(ExpectedConditions.elementToBeClickable(addLessonButton)).click();
    }

    public void fillLessonInfoAndUpload(String typeValue, String title, String absoluteFilePath) {
        WebElement selectElem = wait.until(ExpectedConditions.visibilityOfElementLocated(typeSelect));
        Select select = new Select(selectElem);
        select.selectByValue(typeValue); 

        WebElement titleElem = driver.findElement(titleInput);
        titleElem.clear();
        titleElem.sendKeys(title);

        WebElement fileElem = driver.findElement(fileInput);
        fileElem.sendKeys(absoluteFilePath);
    }

    public void clickSaveLesson() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    public void clickExportGradesFirstLesson() {
        wait.until(ExpectedConditions.elementToBeClickable(exportGradesButton)).click();
    }
}
