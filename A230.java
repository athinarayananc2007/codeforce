
import java.util.*;

public class A230 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int w1 = sc.nextInt();
        int d = sc.nextInt();

        int[][] a = new int[d][2];

        for (int i = 0; i < d; i++) {
            a[i][0] = sc.nextInt();
            a[i][1] = sc.nextInt();
        }

        Arrays.sort(a, (x, y) -> Integer.compare(x[0], y[0]));

        int c = 0;

        for (int i = 0; i < d; i++) {

            if (w1 > a[i][0]) {
                w1 = w1 + a[i][1];
                c++;
            } else {
                break;
            }
        }

        if (c == d) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
