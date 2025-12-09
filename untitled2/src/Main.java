import java.util.Scanner; // 1. Import thư viện để nhập dữ liệu

public class TinhChiSoBMI {

    // 2. Hàm main - Nơi bắt đầu chạy chương trình
    public static void main(String[] args) {

        // Tạo đối tượng Scanner để đọc dữ liệu từ bàn phím
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CHƯƠNG TRÌNH TÍNH BMI CƠ BẢN ===");

        // --- BƯỚC 1: NHẬP LIỆU ---
        System.out.print("Mời nhập họ tên của bạn: ");
        String hoTen = scanner.nextLine(); // Nhập chuỗi (text)

        System.out.print("Mời nhập cân nặng (kg): ");
        double canNang = scanner.nextDouble(); // Nhập số thực

        System.out.print("Mời nhập chiều cao (m): ");
        double chieuCao = scanner.nextDouble(); // Nhập số thực

        // --- BƯỚC 2: XỬ LÝ TÍNH TOÁN ---
        // Công thức BMI = Cân nặng / (Chiều cao * Chiều cao)
        double bmi = canNang / (chieuCao * chieuCao);

        // --- BƯỚC 3: XUẤT KẾT QUẢ ---
        System.out.println("\n---------------------------------");
        System.out.println("Xin chào: " + hoTen);
        // %.2f dùng để làm tròn 2 chữ số thập phân
        System.out.printf("Chỉ số BMI của bạn là: %.2f\n", bmi);

        // --- BƯỚC 4: ĐIỀU KIỆN (Cấu trúc rẽ nhánh) ---
        if (bmi < 18.5) {
            System.out.println("Đánh giá: Bạn hơi gầy.");
        } else if (bmi < 25) {
            System.out.println("Đánh giá: Cơ thể bình thường.");
        } else {
            System.out.println("Đánh giá: Bạn đang thừa cân.");
        }

        // Đóng scanner để giải phóng tài nguyên
        scanner.close();
    }
}