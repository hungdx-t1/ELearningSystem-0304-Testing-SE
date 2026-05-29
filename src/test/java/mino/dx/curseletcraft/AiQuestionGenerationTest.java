package mino.dx.curseletcraft;

import mino.dx.curseletcraft.base.BaseTest;
import mino.dx.curseletcraft.page.LoginPage;
import mino.dx.curseletcraft.page.QuestionBankPage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

@SuppressWarnings("ExtractMethodRecommender")
public class AiQuestionGenerationTest extends BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(AiQuestionGenerationTest.class);

    @Test
    public void testGenerateQuestionsWithAi() {
        logger.info("Bắt đầu Test: Sinh câu hỏi bằng AI");

        // BƯỚC 1: Đăng nhập với tài khoản Giảng viên
        driver.get("http://localhost:4200/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("mydung.rt1@st.qnu.edu.vn");
        loginPage.enterPassword("hung@1000");
        loginPage.clickSubmit();

        // Chờ login xong (vào dashboard)
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Phải đăng nhập thành công mới đi tiếp được");

        // BƯỚC 2: Điều hướng thẳng đến trang Ngân hàng câu hỏi (Quiz Builder)
        driver.get(
                "http://localhost:4200/instructor/courses/44e8566a-6875-43c9-84a0-c0dedc514351/quizzes/7e44c880-6673-495c-9280-b60fedc53749");

        // BƯỚC 3: Mở modal AI và thao tác
        QuestionBankPage questionBankPage = new QuestionBankPage(driver);

        // Click nút "Tạo bằng AI"
        questionBankPage.clickOpenAiModal();

        // Nhập chủ đề
        questionBankPage.enterAiTopic("Các câu hỏi về Lập trình hướng đối tượng (OOP) trong Java");

        // Nhập số lượng
        questionBankPage.enterAiCount("3");

        // Click nút Bắt đầu
        questionBankPage.clickStartGenerate();

        // BƯỚC 4: Kiểm chứng kết quả
        boolean isSuccess = questionBankPage.isGenerationSuccessful();
        Assert.assertTrue(isSuccess, "Lỗi: AI mất quá lâu để trả lời hoặc API bị lỗi!");

        logger.info("Test sinh câu hỏi bằng AI đã PASS thành công!");
    }
}
