package mino.dx.curseletcraft;

import mino.dx.curseletcraft.base.BaseTest;
import mino.dx.curseletcraft.page.LoginPage;
import mino.dx.curseletcraft.page.ClassDetailPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddStudentToClassTest extends BaseTest {

    @Test
    public void testInstructorAddStudentManually() throws InterruptedException {
        // 1. Đăng nhập với tài khoản giảng viên
        driver.get("http://localhost:4200/login");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("mydung.rt1@st.qnu.edu.vn");
        loginPage.enterPassword("hung@1000");
        loginPage.clickSubmit();
        Assert.assertTrue(loginPage.isLoginSuccessful(), "Đăng nhập thất bại");

        // 2. Vào thẳng trang chi tiết lớp học
        String targetClassId = "bca7fd57-e49c-456b-896c-b3621770107e";
        ClassDetailPage classDetailPage = new ClassDetailPage(driver);
        classDetailPage.navigateToClass(targetClassId);

        // 3. Mở popup thêm sinh viên
        classDetailPage.clickAddStudentManually();

        // 4. Nhập email của sinh viên cần thêm
        classDetailPage.fillStudentEmail("npvhien.mocking@gmail.com");

        // 5. Submit
        classDetailPage.clickSubmitAddStudent();

        // 6. Chờ để kiểm tra (UI sẽ tự đóng modal và render ra toast hoặc load lại table)
        Thread.sleep(2000); 

        // Assert: chưa bắt Locator của Table Sinh viên nên tạm dùng Sleep 2s
        // Nếu cần khắt khe hơn thì ta có thể viết hàm lấy danh sách sinh viên ở ClassDetailPage
        // và Assert xem "npvhien.mocking@gmail.com" đã có trong danh sách hay chưa.
    }
}
