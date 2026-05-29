package mino.dx.curseletcraft;

import mino.dx.curseletcraft.base.BaseTest;
import mino.dx.curseletcraft.page.LoginPage;
import mino.dx.curseletcraft.page.QuestionBankPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.UUID;

public class ManualQuestionAddTest extends BaseTest {

    @Test
    public void testInstructorAddQuestionManually() throws InterruptedException {
        // 1. Đăng nhập
        driver.get("http://localhost:4200/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("mydung.rt1@st.qnu.edu.vn");
        loginPage.enterPassword("hung@1000");
        loginPage.clickSubmit();
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Đăng nhập thất bại");

        // 2. Chuyển thẳng đến trang Ngân hàng câu hỏi
        driver.get("http://localhost:4200/instructor/courses/396d5399-e79a-4e9b-b7a0-41e07fc8577f/quizzes/f967aa6a-c45f-48ab-a3a4-4bc3a4af51d2");

        QuestionBankPage questionBankPage = new QuestionBankPage(driver);

        // 3. Mở form thêm câu hỏi thủ công
        questionBankPage.clickManualAdd();

        // 4. Nhập dữ liệu cho câu hỏi mới
        String uniqueContent = "Câu hỏi Auto Test " + UUID.randomUUID().toString().substring(0, 6) + " - 1 cộng 1 bằng mấy?";
        questionBankPage.fillManualQuestion(
                uniqueContent,
                "Bằng 2",
                "Bằng 3",
                "Bằng 4",
                "Bằng 5",
                "A" // Đáp án A là đúng
        );

        // 5. Lưu câu hỏi
        questionBankPage.clickSaveQuestion();

        // 6. Chờ để hệ thống lưu và load lại danh sách
        Thread.sleep(2500);
        
        // Assert: Sẽ thấy câu hỏi mới xuất hiện bên cột danh sách trái
    }
}
