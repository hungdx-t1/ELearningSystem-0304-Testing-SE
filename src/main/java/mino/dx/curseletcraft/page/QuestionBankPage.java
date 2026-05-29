package mino.dx.curseletcraft.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

@SuppressWarnings({"FieldMayBeFinal", "FieldCanBeLocal"})
public class QuestionBankPage {
    private static final Logger logger = LoggerFactory.getLogger(QuestionBankPage.class);
    private WebDriver driver;
    private WebDriverWait wait;

    // Nút "Tạo bằng AI"
    @FindBy(xpath = "//button[contains(., 'Tạo bằng AI')]")
    private WebElement openAiModalBtn;

    // Textarea nhập chủ đề
    @FindBy(xpath = "//textarea[@placeholder='VD: Khái niệm OOP...']")
    private WebElement aiTopicTextarea;

    // Input số lượng câu hỏi
    @FindBy(xpath = "//input[@type='number']")
    private WebElement aiCountInput;

    // Nút Bắt đầu tạo câu hỏi
    @FindBy(xpath = "//button[contains(., 'Bắt đầu tạo câu hỏi')]")
    private WebElement startGenerateBtn;

    // Loading overlay của AI
    @FindBy(xpath = "//p[contains(text(), 'AI đang suy nghĩ')]")
    private WebElement aiLoadingText;

    // --- MANUAL QUESTION CREATION ---
    @FindBy(xpath = "//button[contains(., '+ Thêm thủ công')]")
    private WebElement manualAddBtn;

    @FindBy(css = "textarea[formControlName='content']")
    private WebElement contentTextarea;

    @FindBy(css = "input[formControlName='optionA']")
    private WebElement optionAInput;

    @FindBy(css = "input[formControlName='optionB']")
    private WebElement optionBInput;

    @FindBy(css = "input[formControlName='optionC']")
    private WebElement optionCInput;

    @FindBy(css = "input[formControlName='optionD']")
    private WebElement optionDInput;

    @FindBy(css = "select[formControlName='correctOption']")
    private WebElement correctOptionSelect;

    @FindBy(xpath = "//button[normalize-space()='Lưu Câu Hỏi']")
    private WebElement saveQuestionBtn;

    public QuestionBankPage(WebDriver driver) {
        this.driver = driver;
        // Chờ lâu hơn vì AI sinh câu hỏi có thể mất tới 30 giây
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(45));
        PageFactory.initElements(driver, this);
    }

    public void clickOpenAiModal() {
        wait.until(ExpectedConditions.elementToBeClickable(openAiModalBtn)).click();
        logger.info("Đã bấm nút 'Tạo bằng AI'");
    }

    public void enterAiTopic(String topic) {
        wait.until(ExpectedConditions.visibilityOf(aiTopicTextarea));
        aiTopicTextarea.clear();
        aiTopicTextarea.sendKeys(topic);
        logger.info("Đã nhập chủ đề AI: {}", topic);
    }

    public void enterAiCount(String count) {
        wait.until(ExpectedConditions.visibilityOf(aiCountInput));
        aiCountInput.clear();
        aiCountInput.sendKeys(count);
        logger.info("Đã nhập số lượng câu hỏi: {}", count);
    }

    public void clickStartGenerate() {
        wait.until(ExpectedConditions.elementToBeClickable(startGenerateBtn)).click();
        logger.info("Đã bấm nút 'Bắt đầu tạo câu hỏi'");
    }

    public boolean isGenerationSuccessful() {
        try {
            // Chờ cho đến khi Loading của AI biến mất (tức là đã chạy xong)
            wait.until(ExpectedConditions.invisibilityOf(aiLoadingText));
            // Đợi Modal biến mất
            wait.until(ExpectedConditions.invisibilityOf(startGenerateBtn));
            return true;
        } catch (Exception e) {
            logger.error("Quá thời gian chờ AI sinh câu hỏi hoặc có lỗi xảy ra");
            return false;
        }
    }

    public void clickManualAdd() {
        wait.until(ExpectedConditions.elementToBeClickable(manualAddBtn)).click();
        logger.info("Đã bấm nút '+ Thêm thủ công'");
    }

    public void fillManualQuestion(String content, String optA, String optB, String optC, String optD, String correctOption) {
        wait.until(ExpectedConditions.visibilityOf(contentTextarea));
        
        contentTextarea.clear();
        contentTextarea.sendKeys(content);

        optionAInput.clear();
        optionAInput.sendKeys(optA);

        optionBInput.clear();
        optionBInput.sendKeys(optB);

        optionCInput.clear();
        optionCInput.sendKeys(optC);

        optionDInput.clear();
        optionDInput.sendKeys(optD);

        org.openqa.selenium.support.ui.Select select = new org.openqa.selenium.support.ui.Select(correctOptionSelect);
        select.selectByValue(correctOption);
    }

    public void clickSaveQuestion() {
        wait.until(ExpectedConditions.elementToBeClickable(saveQuestionBtn)).click();
        logger.info("Đã bấm nút 'Lưu Câu Hỏi'");
    }
}
