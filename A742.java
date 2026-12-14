
import java.util.*;

public class A742 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n == 0) {
            System.out.println(1);
            return;
        }

        int[] arr = {6, 8, 4, 2};

        System.out.println(arr[n % 4]);
    }
}
