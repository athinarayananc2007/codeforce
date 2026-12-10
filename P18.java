import java.util.*;

public class P18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int c = n / 2;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= n; j++) {

                if (j == 0 || i + j == c || i - j == c) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}