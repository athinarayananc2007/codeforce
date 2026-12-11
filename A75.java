
import java.util.*;

public class A75 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = a + b;

        int x = 0;
        int p = 1;

        while (a > 0) {
            int r = a % 10;
            if (r != 0) {
                x = (r * p) + x;
                p = p * 10;
            }
            a = a / 10;
        }

        int y = 0;
        p = 1;

        while (b > 0) {
            int r = b % 10;
            if (r != 0) {
                y = (r * p) + y;
                p = p * 10;
            }
            b = b / 10;
        }

        int z = 0;
        p = 1;

        while (c > 0) {
            int r = c % 10;
            if (r != 0) {
                z = (r * p) + z;
                p = p * 10;
            }
            c = c / 10;
        }

        if (x + y == z) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
        sc.close();
    }
}
