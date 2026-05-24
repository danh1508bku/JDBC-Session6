import java.util.Scanner;
import java.util.Arrays;

public class ex1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] scores = null;
        int choice;

        do {
            System.out.println("***************QUẢN LÝ ĐIỂM SV***************");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng sinh viên: ");
                    int n = Integer.parseInt(sc.nextLine());

                    scores = new double[n];

                    for (int i = 0; i < n; i++) {
                        do {
                            System.out.print("Nhập điểm sinh viên thứ " + (i + 1) + ": ");
                            scores[i] = Double.parseDouble(sc.nextLine());

                            if (scores[i] < 0 || scores[i] > 10) {
                                System.out.println("Điểm không hợp lệ, nhập lại!");
                            }
                        } while (scores[i] < 0 || scores[i] > 10);
                    }
                    break;

                case 2:
                    if (scores == null) {
                        System.out.println("Chưa nhập danh sách điểm!");
                    } else {
                        System.out.println("Danh sách điểm:");
                        for (int i = 0; i < scores.length; i++) {
                            System.out.println("SV " + (i + 1) + ": " + scores[i]);
                        }
                    }
                    break;

                case 3:
                    if (scores == null) {
                        System.out.println("Chưa nhập danh sách điểm!");
                    } else {
                        double sum = 0;
                        for (double score : scores) {
                            sum += score;
                        }
                        System.out.printf("Điểm trung bình: %.2f", (sum / scores.length));
                    }
                    break;

                case 4:
                    if (scores == null) {
                        System.out.println("Chưa nhập danh sách điểm!");
                    } else {
                        double max = scores[0];
                        double min = scores[0];

                        for (double score : scores) {
                            if (score > max) {
                                max = score;
                            }
                            if (score < min) {
                                min = score;
                            }
                        }

                        System.out.println("Điểm cao nhất: " + max);
                        System.out.println("Điểm thấp nhất: " + min);
                    }
                    break;

                case 5:
                    if (scores == null) {
                        System.out.println("Chưa nhập danh sách điểm!");
                    } else {
                        int pass = 0;
                        int fail = 0;

                        for (double score : scores) {
                            if (score >= 5) {
                                pass++;
                            } else {
                                fail++;
                            }
                        }

                        System.out.println("Số sinh viên đạt: " + pass);
                        System.out.println("Số sinh viên trượt: " + fail);
                    }
                    break;

                case 6:
                    if (scores == null) {
                        System.out.println("Chưa nhập danh sách điểm!");
                    } else {
                        Arrays.sort(scores);
                        System.out.println("Đã sắp xếp điểm tăng dần.");
                    }
                    break;

                case 7:
                    if (scores == null) {
                        System.out.println("Chưa nhập danh sách điểm!");
                    } else {
                        int count = 0;

                        for (double score : scores) {
                            if (score >= 8) {
                                count++;
                            }
                        }

                        System.out.println("Số sinh viên giỏi và xuất sắc: " + count);
                    }
                    break;

                case 8:
                    System.out.println("Thoát chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

            System.out.println();

        } while (choice != 8);

        sc.close();
    }
}
