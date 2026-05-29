package mino.dx.curseletcraft;

import mino.dx.curseletcraft.base.BaseTest;
import mino.dx.curseletcraft.page.LoginPage;
import mino.dx.curseletcraft.page.AssignmentManagePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GradeAssignmentTest extends BaseTest {

    @Test
    public void testInstructorGradeAssignment() throws InterruptedException {
        // 1. Đăng nhập Giảng viên
        driver.get("http://localhost:4200/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("mydung.rt1@st.qnu.edu.vn");
        loginPage.enterPassword("hung@1000");
        loginPage.clickSubmit();
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Đăng nhập thất bại");

        // 2. Chuyển đến màn hình Chấm bài (Quản lý bài tập tự luận)
        AssignmentManagePage assignmentPage = new AssignmentManagePage(driver);
        assignmentPage.navigateToAssignments();

        // 3. Chọn Lớp và Bài tập theo Text cụ thể như hình, sau đó Lọc dữ liệu
        assignmentPage.selectClassAndLessonByText("TEST01 - Test Class", "Chương 1: Test - Test CHTL");

        // Đợi chút cho API kéo danh sách bài làm về bảng
        Thread.sleep(1500);

        // 4. Mở form chấm bài của sinh viên đầu tiên (Nút "Chấm bài")
        assignmentPage.clickGradeFirstStudent();

        // 5. Chấm điểm 8.5 và nhập lời phê "Làm tốt, logic rõ ràng"
        assignmentPage.fillGradeAndFeedback("8.5", "Làm tốt, logic rõ ràng");

        // 6. Bấm Lưu điểm
        assignmentPage.clickSaveGrade();

        // 7. Chờ UI cập nhật trạng thái
        Thread.sleep(2000);
        
        // Hoàn thành: Có thể thấy thẻ trạng thái trên bảng chuyển thành màu xanh "Đã chấm (8.5đ)"
    }
}
