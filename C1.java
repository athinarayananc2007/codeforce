
import java.util.*;

public class C1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            int count = 0;

            for (int i = 1; i < s.length(); i++) {
                if (s.charAt(i) == s.charAt(i - 1)) {

                    if (i == 1 || s.charAt(i - 1) != s.charAt(i - 2)) {
                        count++;
                    }
                }
            }

            System.out.println(count);
        }
    }
}
