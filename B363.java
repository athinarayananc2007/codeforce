
import java.util.*;

public class B363 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += a[i];
        }

        int min = sum;
        int ans = 1;

        for (int i = k; i < n; i++) {
            sum = sum - a[i - k] + a[i];

            if (sum < min) {
                min = sum;
                ans = i - k + 2;
            }
        }

        System.out.println(ans);
    }
}
