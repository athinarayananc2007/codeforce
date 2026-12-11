
import java.util.*;

public class A352 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int five = 0;
        int zero = 0;

        for (int i = 0; i < n; i++) {
            int a = sc.nextInt();

            if (a == 5) {
                five++;
            } else {
                zero++;
            }
        }

        if (zero == 0) {
            System.out.println(-1);
        } 
        else if (five < 9) {
            System.out.println(0);
        } 
        else {
            int count = (five / 9) * 9;

            for (int i = 0; i < count; i++) {
                System.out.print(5);
            }

            for (int i = 0; i < zero; i++) {
                System.out.print(0);
            }
        }

        sc.close();
    }
}
