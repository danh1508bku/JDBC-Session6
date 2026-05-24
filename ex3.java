import java.util.Arrays;
import java.util.Scanner;

public class ex3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] plates = new String[100];
        int count = 0;
        int choice;

        do {
            System.out.println("**************** QUẢN LÝ BIỂN SỐ XE ****************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng biển số muốn thêm: ");
                    int n = Integer.parseInt(sc.nextLine());

                    for (int i = 0; i < n; i++) {
                        String plate;

                        do {
                            System.out.print("Nhập biển số xe thứ " + (count + 1) + ": ");
                            plate = sc.nextLine().toUpperCase();

                            if (!plate.matches("^[0-9]{2}[A-Z]-[0-9]{3}\\.[0-9]{2}$")) {
                                System.out.println("Biển số không hợp lệ! Ví dụ đúng: 30F-123.45");
                            }
                        } while (!plate.matches("^[0-9]{2}[A-Z]-[0-9]{3}\\.[0-9]{2}$"));

                        plates[count] = plate;
                        count++;
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("Danh sách rỗng!");
                    } else {
                        System.out.println("Danh sách biển số xe:");
                        for (int i = 0; i < count; i++) {
                            System.out.println(plates[i]);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Nhập biển số cần tìm: ");
                    String search = sc.nextLine().toUpperCase();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (plates[i].equals(search)) {
                            found = true;
                            break;
                        }
                    }

                    if (found) {
                        System.out.println("Tìm thấy biển số xe: " + search);
                    } else {
                        System.out.println("Không tìm thấy biển số xe!");
                    }
                    break;

                case 4:
                    System.out.print("Nhập mã tỉnh cần tìm: ");
                    String provinceCode = sc.nextLine();

                    boolean hasProvince = false;

                    System.out.println("Các biển số thuộc mã tỉnh " + provinceCode + ":");

                    for (int i = 0; i < count; i++) {
                        if (plates[i].startsWith(provinceCode)) {
                            System.out.println(plates[i]);
                            hasProvince = true;
                        }
                    }

                    if (!hasProvince) {
                        System.out.println("Không có biển số nào thuộc mã tỉnh này!");
                    }
                    break;

                case 5:
                    Arrays.sort(plates, 0, count);
                    System.out.println("Đã sắp xếp biển số xe tăng dần.");
                    break;

                case 6:
                    System.out.println("Thoát chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

            System.out.println();

        } while (choice != 6);

        sc.close();
    }
}
