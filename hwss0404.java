import java.util.Scanner;

public class hwss0404 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng phần tử của mảng: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        if (n == 0) System.out.println("Mảng không có phần tử");
        else {
            System.out.println("Nhập các phần tử của mảng trên một dòng:");
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            int cnt = 0;
            for (int i = 0; i < n; i++) {
                if (a[i] % 2 == 0) b[cnt++] = a[i];
            }
            for (int i = 0; i < n; i++) {
                if (a[i] % 2 != 0) b[cnt++] = a[i];
            }
            for (int i = 0; i < n; i++) {
                System.out.print(b[i] + " ");
            }
        }
    }
}
