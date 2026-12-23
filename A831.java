import java.util.*;

public class A831 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int max = a[0];
        int x = 0;

        for (int i = 1; i < n; i++) {
            if (max < a[i]) {
                max = a[i];
                x = i;
            }
        }

        int c1 = 1;
        int c2 = 1;

        for (int j = 1; j <= x; j++) {
            if (a[j] < a[j - 1]) {
                c1 = 0;
                break;
            }
        }

        for (int j = x + 1; j < n; j++) {
            if (a[j] >= a[j - 1]) {
                c2 = 0;
                break;
            }
        }

        if (c1 == 1 && c2 == 1) {
            System.out.print("YES");
        } else {
            System.out.print("NO");
        }
    }
}