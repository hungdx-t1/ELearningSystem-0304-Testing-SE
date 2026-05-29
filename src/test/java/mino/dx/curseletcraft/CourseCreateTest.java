package mino.dx.curseletcraft;

import mino.dx.curseletcraft.base.BaseTest;
import mino.dx.curseletcraft.page.LoginPage;
import mino.dx.curseletcraft.page.CourseCreatePage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.UUID;

public class CourseCreateTest extends BaseTest {

    @Test
    public void testInstructorCreateCourse() {
        // 1. Đăng nhập
        driver.get("http://localhost:4200/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("mydung.rt1@st.qnu.edu.vn");
        loginPage.enterPassword("hung@1000");
        loginPage.clickSubmit();
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Đăng nhập thất bại");

        // 2. Vào trang tạo khóa học
        CourseCreatePage createPage = new CourseCreatePage(driver);
        createPage.navigateToPage();

        // 3. Điền thông tin khóa học (sinh chuỗi ngẫu nhiên để tránh trùng tên nếu có check validate unique)
        String uniqueTitle = "Khóa học Auto " + UUID.randomUUID().toString().substring(0, 6);
        createPage.fillCourseInfo(
                uniqueTitle,
                "Đây là khóa học được tạo tự động bởi Selenium TestNG nhằm mục đích kiểm thử chức năng tạo khóa học mới.",
                "https://storage.googleapis.com/test-bucket/sample-thumbnail.png",
                true // Đánh dấu là khóa học Public
        );

        // 4. Submit form
        createPage.clickSubmit();

        // 5. Kiểm tra hệ thống có chuyển hướng về trang danh sách khóa học không
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        try {
            // Theo logic code Frontend, khi tạo thành công router sẽ navigate về '/instructor/courses'
            wait.until(ExpectedConditions.urlToBe("http://localhost:4200/instructor/courses"));
            Assert.assertEquals(driver.getCurrentUrl(), "http://localhost:4200/instructor/courses", "Lỗi: Không được chuyển hướng về trang danh sách khóa học.");
        } catch (Exception e) {
            Assert.fail("Test failed: Có thể tiến trình tạo khóa học bị lỗi hoặc timeout. URL hiện tại: " + driver.getCurrentUrl());
        }
    }
}
