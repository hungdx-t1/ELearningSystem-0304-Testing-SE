package mino.dx.curseletcraft;

import mino.dx.curseletcraft.base.BaseTest;
import mino.dx.curseletcraft.page.LoginPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class UnauthorizedAccessTest extends BaseTest {

    @Test
    public void testStudentCannotAccessInstructorPage() {
        // 1. Mở trang đăng nhập
        driver.get("http://localhost:4200/login");
        LoginPage loginPage = new LoginPage(driver);

        // 2. Đăng nhập với tài khoản học viên (Student)
        loginPage.enterUsername("npvhien.mocking@gmail.com");
        loginPage.enterPassword("Default@123");
        loginPage.clickSubmit();

        // 3. Đảm bảo đăng nhập thành công
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Đăng nhập thất bại với tài khoản học viên");

        // 4. Cố tình truy cập vào route dành riêng cho giảng viên
        driver.get("http://localhost:4200/instructor/");

        // 5. Kiểm tra hệ thống có chặn và chuyển hướng sang trang báo lỗi không có
        // quyền (ví dụ /no-permission)
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {
            wait.until(ExpectedConditions.urlContains("/no-permission"));
            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("/no-permission"), "User không bị chặn khi truy cập trái phép!");
        } catch (Exception e) {
            Assert.fail(
                    "Test failed: Hệ thống không chuyển hướng học viên sang trang /no-permission khi truy cập route của giảng viên. URL hiện tại là: "
                            + driver.getCurrentUrl());
        }
    }
}
