import java.util.*;

public class A476 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        if (n % 2 != 0) {
            n++;
        }

        int y = n / 2;

        while (y <= n) {
            if (y % m == 0) {
                System.out.println(y);
                return;
            }
            y++;
        }

        System.out.println(-1);
    }
}