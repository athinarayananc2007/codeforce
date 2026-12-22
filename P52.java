
import java.util.*;
public class P52 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int x = 0;

        for(int i = 0; i < 2*n; i += 2)
        {
            char ch = 'A';

            for(int k = 0; k < n-x-1; k++)
            {
                System.out.print("  ");
            }

            for(int j = 0; j <= i; j++)
            {
                System.out.print(ch + " ");

                if(j < i/2)
                    ch++;
                else
                    ch--;
            }

            x++;
            System.out.println();
        }

        x = 1;

        for(int i = 2*n-4; i >= 0; i -= 2)
        {
            char ch = 'A';

            for(int k = 0; k < x; k++)
            {
                System.out.print("  ");
            }

            for(int j = 0; j <= i; j++)
            {
                System.out.print(ch + " ");

                if(j < i/2)
                    ch++;
                else
                    ch--;
            }

            x++;
            System.out.println();
        }
    }
}
