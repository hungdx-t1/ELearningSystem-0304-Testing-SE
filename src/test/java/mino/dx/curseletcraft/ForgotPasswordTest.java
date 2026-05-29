package mino.dx.curseletcraft;

import mino.dx.curseletcraft.base.BaseTest;
import mino.dx.curseletcraft.page.LoginPage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ForgotPasswordTest extends BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(ForgotPasswordTest.class);

    @Test
    public void testForgotPasswordOtpScreen() {
        logger.info("Bắt đầu Test: Gửi yêu cầu Khôi phục mật khẩu");
        
        // 1. Mở trang Đăng nhập
        driver.get("http://localhost:4200/login");
        LoginPage loginPage = new LoginPage(driver);

        // 2. Click vào link "Quên mật khẩu?"
        loginPage.clickForgotPassword();

        // 3. Nhập email cần khôi phục
        loginPage.enterUsername("hungpikatv@gmail.com");

        // 4. Click nút "Nhận mã OTP"
        // Ở màn hình quên mật khẩu, Angular tái sử dụng thẻ button[type='submit']
        // nên ta dùng chung hàm clickSubmit() được
        loginPage.clickSubmit();

        // 5. Chờ API xử lý và kiểm tra xem màn hình Nhập OTP có xuất hiện không
        // API gửi email thực tế có thể tốn 2-5 giây
        boolean isOtpDisplayed = loginPage.isOtpScreenDisplayed();
        
        Assert.assertTrue(isOtpDisplayed, "Lỗi: Không hiển thị màn hình xác minh OTP sau khi điền email hợp lệ!");
        
        logger.info("Test Gửi OTP Khôi phục mật khẩu đã PASS thành công!");
    }
}
