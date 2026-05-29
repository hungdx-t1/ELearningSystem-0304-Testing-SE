package mino.dx.curseletcraft;

import mino.dx.curseletcraft.base.BaseTest;
import mino.dx.curseletcraft.page.LoginPage;
import mino.dx.curseletcraft.page.ClassDetailPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.UUID;

public class RealtimeChatTest extends BaseTest {

    @Test
    public void testSendMessageAndVerifyRealtime() throws InterruptedException {
        // 1. Khởi tạo LoginPage và đăng nhập
        driver.get("http://localhost:4200/login");
        LoginPage loginPage = new LoginPage(driver);

        // Sử dụng tài khoản Giảng viên (mydung) như ở các test trước
        loginPage.enterUsername("mydung.rt1@st.qnu.edu.vn");
        loginPage.enterPassword("hung@1000");
        loginPage.clickSubmit();
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Đăng nhập thất bại");

        // 2. Chuyển sang màn hình Chi tiết lớp học
        ClassDetailPage classDetailPage = new ClassDetailPage(driver);

        String testClassId = "592673c2-71f1-4b9b-854b-8f1fe6d36227";
        classDetailPage.navigateToClass(testClassId);

        // 3. Tạo một thông điệp ngẫu nhiên
        String randomMessage = "Test message " + UUID.randomUUID();

        // 4. Nhập thông điệp và gửi
        classDetailPage.sendMessage(randomMessage);

        // Firebase Firestore đồng bộ thời gian thực rất nhanh, nhưng trong test ta nên
        // đợi một chút
        // để UI kịp render DOM
        Thread.sleep(2000);

        // 5. Kiểm tra thông điệp cuối cùng hiển thị trên màn hình có khớp không
        String lastMessage = classDetailPage.getLastMessage();
        Assert.assertEquals(lastMessage, randomMessage,
                "Tin nhắn cuối cùng không khớp, chức năng Realtime có thể lỗi!");
    }
}
