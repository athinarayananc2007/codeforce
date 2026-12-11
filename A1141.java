
import java.util.*;

public class A1141 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();
        long m = sc.nextLong();

        if (m % n != 0) {
            System.out.println(-1);
            return;
        }

        long x = m / n;
        int count = 0;

        while (x % 2 == 0) {
            x /= 2;
            count++;
        }

        while (x % 3 == 0) {
            x /= 3;
            count++;
        }

        if (x == 1) {
            System.out.println(count);
        } else {
            System.out.println(-1);
        }
    }
}
