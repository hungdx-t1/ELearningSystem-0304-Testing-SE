package mino.dx.curseletcraft;

import mino.dx.curseletcraft.base.BaseTest;
import mino.dx.curseletcraft.page.LoginPage;
import mino.dx.curseletcraft.page.CourseManagePage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.nio.file.Paths;
import java.util.UUID;

public class LessonAddTest extends BaseTest {

    @Test
    public void testInstructorAddPdfLesson() throws InterruptedException {
        // 1. Đăng nhập
        driver.get("http://localhost:4200/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("mydung.rt1@st.qnu.edu.vn");
        loginPage.enterPassword("hung@1000");
        loginPage.clickSubmit();
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Đăng nhập thất bại");

        // 2. Chuyển đến trang Quản lý khóa học (có sẵn các Chương)
        CourseManagePage managePage = new CourseManagePage(driver);
        String testCourseId = "396d5399-e79a-4e9b-b7a0-41e07fc8577f";
        managePage.navigateToManageCourse(testCourseId);

        // 3. Mở modal thêm Bài học ở Chương 1
        managePage.clickAddLessonFirstChapter();

        // 4. Lấy đường dẫn tuyệt đối của file PDF cần tải lên
        String absolutePdfPath = Paths.get("src/test/resources/TOEIC-FRI-T1 1.pdf").toAbsolutePath().toString();

        // 5. Điền thông tin, Loại value="1" tức là Tài liệu đọc (PDF)
        String uniqueLessonTitle = "Bài học PDF Auto " + UUID.randomUUID().toString().substring(0, 6);
        managePage.fillLessonInfoAndUpload("1", uniqueLessonTitle, absolutePdfPath);

        // Quá trình đẩy file trực tiếp lên Cloudinary cần chút thời gian (trung bình 3-5s cho file nhẹ)
        // Nên dừng luồng test 7 giây cho cực kỳ an toàn
        Thread.sleep(7000); 

        // 6. Nhấn Lưu Bài học
        managePage.clickSaveLesson();

        // 7. Chờ đóng modal và lưu DB
        Thread.sleep(2000);
        
        // Hoàn thành: Sẽ thấy bài học mới xuất hiện trong UI của chương 1
    }
}
