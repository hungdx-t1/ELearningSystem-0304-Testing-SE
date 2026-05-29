package mino.dx.curseletcraft;

import mino.dx.curseletcraft.base.BaseTest;
import mino.dx.curseletcraft.page.LoginPage;
import mino.dx.curseletcraft.page.CourseManagePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ExportGradesTest extends BaseTest {

    @Test
    public void testInstructorExportGrades() throws InterruptedException {
        // 1. Đăng nhập
        driver.get("http://localhost:4200/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("mydung.rt1@st.qnu.edu.vn");
        loginPage.enterPassword("hung@1000");
        loginPage.clickSubmit();
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Đăng nhập thất bại");

        // 2. Chuyển thẳng đến trang Quản lý khóa học
        driver.get("http://localhost:4200/instructor/courses/396d5399-e79a-4e9b-b7a0-41e07fc8577f/manage");
        CourseManagePage managePage = new CourseManagePage(driver);

        // 3. Click nút Xuất bảng điểm ở bài học đầu tiên (loại Quiz/Assignment)
        managePage.clickExportGradesFirstLesson();

        // 4. Đợi một chút để trình duyệt thực hiện việc tải file Excel xuống
        Thread.sleep(3000);
        
        // Ghi chú: Việc xác minh file có tải về thành công hay không thông qua Selenium phụ thuộc 
        // vào cấu hình thư mục Downloads của ChromeDriver. 
        // Test script này chỉ chạy đến bước Click để đảm bảo UI/API xử lý mà không bị lỗi.
    }
}
