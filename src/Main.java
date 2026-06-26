import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập vào số nguyên dương n:");
        int n, sum = 0;
        do {
            n = sc.nextInt();
            if(n <= 0) {
                System.out.println("Số nhập vào không hợp lệ vui lòng nhập lại");
            }

        } while (n <= 0);

        for(int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        System.out.printf("Tổng của số từ 1 - %d la: %d", n, sum);
    }
}