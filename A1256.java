
import java.util.*;

public class A1256 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int n = sc.nextInt();
            int s = sc.nextInt();

            int x = Math.min(a, s / n);
            int ans = s - (x * n);

            if (ans <= b) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }

            t--;
        }
    }
}
