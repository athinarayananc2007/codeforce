import java.util.Scanner;

public class B158 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int one = 0, two = 0, three = 0, four = 0;

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();

            if (x == 1) one++;
            else if (x == 2) two++;
            else if (x == 3) three++;
            else four++;
        }

        int taxis = four;

        taxis += three;
        one = Math.max(0, one - three);

        taxis += two / 2;

        if (two % 2 == 1) {
            taxis++;
            one = Math.max(0, one - 2);
        }

        taxis += (one + 3) / 4;

        System.out.println(taxis);

        sc.close();
    }
}