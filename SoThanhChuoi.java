package session14.btvn;

import java.util.ArrayList;
import java.util.Scanner;

public class SoThanhChuoi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng chuỗi; ");
        int n = Integer.parseInt(sc.nextLine());
        ArrayList<Integer> list = new ArrayList<>();
        int invalidCount = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Nhập chuỗi thứ " + i + ": ");
            String input = sc.nextLine();
            try {
                int number = Integer.parseInt(input);
                list.add(number);
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: chuỗi" + input + "Không thể ép kiểu thành số");
                invalidCount++;
            }
        }
        System.out.println("Số lượng chuỗi hợp lệ là: " + (n - invalidCount));
        System.out.println("Số lượng chuỗi không hợp lệ là: " + invalidCount);
        System.out.println("Danh sách số nguyên hợp lệ là: " + list);
    }
}
