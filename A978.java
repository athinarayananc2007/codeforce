import java.util.*;

public class A978 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        Set<Integer> seen = new HashSet<>();
        List<Integer> result = new ArrayList<>();

        for (int i = n - 1; i >= 0; i--) {
            if (!seen.contains(a[i])) {
                seen.add(a[i]);
                result.add(a[i]);
            }
        }

        Collections.reverse(result);

        System.out.println(result.size());
        for (int i = 0; i < result.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(result.get(i));
        }
    }
}