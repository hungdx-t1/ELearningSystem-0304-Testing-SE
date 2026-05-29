package mino.dx.curseletcraft.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AssignmentManagePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Filters
    private By classSelect = By.xpath("(//select)[1]");
    private By lessonSelect = By.xpath("(//select)[2]");
    private By filterButton = By.xpath("//button[contains(text(), 'Lọc dữ liệu')]");

    // Nút "Chấm bài" của sinh viên đầu tiên trong bảng
    private By gradeButton = By.xpath("(//button[contains(text(), 'Chấm bài')])[1]");

    // Modal Chấm điểm
    private By scoreInput = By.cssSelector("input[formControlName='score']");
    private By feedbackTextarea = By.cssSelector("textarea[formControlName='feedback']");
    private By saveGradeButton = By.xpath("//button[contains(text(), 'Lưu Điểm')]");

    public AssignmentManagePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigateToAssignments() {
        driver.get("http://localhost:4200/instructor/assignments");
        wait.until(ExpectedConditions.visibilityOfElementLocated(classSelect));
    }

    public void selectClassAndLessonByText(String classText, String lessonText) throws InterruptedException {
        WebElement cSelectElem = wait.until(ExpectedConditions.visibilityOfElementLocated(classSelect));
        Select cSelect = new Select(cSelectElem);
        cSelect.selectByVisibleText(classText);

        // Chờ call API lấy danh sách bài tập của lớp
        Thread.sleep(1500); 

        WebElement lSelectElem = wait.until(ExpectedConditions.elementToBeClickable(lessonSelect));
        Select lSelect = new Select(lSelectElem);
        lSelect.selectByVisibleText(lessonText);

        wait.until(ExpectedConditions.elementToBeClickable(filterButton)).click();
    }

    public void clickGradeFirstStudent() {
        wait.until(ExpectedConditions.elementToBeClickable(gradeButton)).click();
    }

    public void fillGradeAndFeedback(String score, String feedback) {
        WebElement scoreElem = wait.until(ExpectedConditions.visibilityOfElementLocated(scoreInput));
        scoreElem.clear();
        scoreElem.sendKeys(score);

        WebElement feedbackElem = driver.findElement(feedbackTextarea);
        feedbackElem.clear();
        feedbackElem.sendKeys(feedback);
    }

    public void clickSaveGrade() {
        wait.until(ExpectedConditions.elementToBeClickable(saveGradeButton)).click();
    }
}
