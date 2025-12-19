import java.util.Scanner;

public class Main {

    // Tài khoản mặc định
    private static final String USERNAME = "admin";
    private static final String PASSWORD = "123456";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (dangNhap(sc)) {
            System.out.println("🎉 Đăng nhập thành công!");
            // Gọi menu chính ở đây
            menuChinh(sc);
        } else {
            System.out.println("❌ Đăng nhập thất bại. Thoát chương trình!");
        }

        sc.close();
    }

    // =============================
    // HÀM ĐĂNG NHẬP
    // =============================
    public static boolean dangNhap(Scanner sc) {
        int soLanThu = 3;

        while (soLanThu > 0) {
            System.out.print("Tên đăng nhập: ");
            String user = sc.nextLine();

            System.out.print("Mật khẩu: ");
            String pass = sc.nextLine();

            if (user.equals(USERNAME) && pass.equals(PASSWORD)) {
                return true;
            } else {
                soLanThu--;
                System.out.println("Sai thông tin! Còn " + soLanThu + " lần thử.");
            }
        }
        return false;
    }

    // =============================
    // MENU CHÍNH (DEMO)
    // =============================
    public static void menuChinh(Scanner sc) {
        System.out.println("===== MENU CHÍNH =====");
        System.out.println("1. Quản lý sản phẩm");
        System.out.println("2. Quản lý đơn hàng");
        System.out.println("0. Đăng xuất");
    }
}
