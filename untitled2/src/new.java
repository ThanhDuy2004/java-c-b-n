import java.util.Scanner;

public class MayTinhCaNhan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean dangChay = true; // Cờ hiệu để kiểm soát vòng lặp

        System.out.println("=== MÁY TÍNH MINI ===");

        // Vòng lặp while: Chừng nào 'dangChay' còn là true, thì cứ làm lại các lệnh bên trong
        while (dangChay) {
            System.out.println("\n--- MENU CHỨC NĂNG ---");
            System.out.println("1. Phép Cộng (+)");
            System.out.println("2. Phép Trừ (-)");
            System.out.println("3. Phép Nhân (*)");
            System.out.println("4. Phép Chia (/)");
            System.out.println("0. Thoát chương trình");
            System.out.print("Bạn chọn số mấy: ");

            int luaChon = scanner.nextInt();

            // Nếu người dùng chọn 0 thì dừng luôn, không cần nhập số
            if (luaChon == 0) {
                System.out.println("Đã thoát chương trình. Tạm biệt!");
                dangChay = false; // Đổi thành false để vòng lặp dừng lại
            } else if (luaChon >= 1 && luaChon <= 4) {
                // Nếu chọn từ 1 đến 4 thì mới hỏi nhập 2 số
                System.out.print("Nhập số thứ nhất: ");
                double a = scanner.nextDouble();
                System.out.print("Nhập số thứ hai: ");
                double b = scanner.nextDouble();

                // Cấu trúc switch-case để xử lý từng lựa chọn
                switch (luaChon) {
                    case 1:
                        System.out.println("Kết quả: " + a + " + " + b + " = " + (a + b));
                        break; // Thoát khỏi switch
                    case 2:
                        System.out.println("Kết quả: " + a + " - " + b + " = " + (a - b));
                        break;
                    case 3:
                        System.out.println("Kết quả: " + a + " * " + b + " = " + (a * b));
                        break;
                    case 4:
                        if (b == 0) {
                            System.out.println("Lỗi: Không thể chia cho 0!");
                        } else {
                            System.out.printf("Kết quả: %.2f / %.2f = %.2f\n", a, b, (a / b));
                        }
                        break;
                }
            } else {
                System.out.println("Lựa chọn không hợp lệ! Vui lòng chọn lại.");
            }
        }

        scanner.close();
    }
}