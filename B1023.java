import java.util.*;

public class B1023 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long k = sc.nextLong();

        long x = Math.max(1L, k - n);
        long y = (k - 1L) / 2L;
        long re = Math.max(0L, y - x + 1L);

        System.out.print(re);
    }
}