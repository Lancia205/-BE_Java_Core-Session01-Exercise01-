package Test;
import java.util.*;

public class Session01_B1 {
    public static void main(String[] args){
        //nhập dữ liệu
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã thẻ độc giả: ");
        String cardId = sc.nextLine();
        System.out.print("Nhập họ và tên: ");
        String fullName = sc.nextLine();
        System.out.print("Nhập tuổi: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Nhập giới tính (Nam/Nữ): ");
        String gender = sc.nextLine();
        System.out.print("Nhập tiền đặt cọc (VNĐ): ");
        double depositAmount = sc.nextDouble();
        sc.nextLine();
        System.out.print("Nhập email liên hệ: ");
        String email = sc.nextLine();
        //xuất dữ liệu
        System.out.println();
        System.out.println("+-------------------------------------------------------------------+");
        System.out.printf("|%35s%35s%n","PHIẾU XÁC NHẬN ĐĂNG KÝ THẺ ĐỘC GIẢ","");
        System.out.println("+-------------------------------------------------------------------+");
        System.out.printf("| %-15s: %-47s |%n", "Mã thẻ", cardId);
        System.out.printf("| %-15s: %-47s |%n", "Họ và tên", fullName);
        System.out.printf("| %-15s: %-47d |%n", "Tuổi", age);
        System.out.printf("| %-15s: %-47s |%n", "Giới tính", gender);
        System.out.printf("| %-15s: %,-14.2f VNĐ%-29s |%n", "Tiền đặt cọc", depositAmount, "");
        System.out.printf("| %-15s: %-47s |%n", "Email liên hệ", email);
        System.out.println("+-------------------------------------------------------------------+");
        System.out.printf("| %-15s: %-47s |%n", "Trạng thái", "THÀNH CÔNG - Hợp lệ kích hoạt thẻ thư viện");
        System.out.println("+-------------------------------------------------------------------+");

    }
}
