import java.util.*;
public class P32 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=0;
        for(int i=0;i<n;i+=2)
        {
            for(int k=0;k<(n/2)-x;k++)
            {
                System.out.print(" ");

            }
            for(int j=0;j<=i;j++)
            {
                System.out.print("*"+" ");
            }
            System.out.println();
            x++;
        }
        int y=n/2;
        for(int i=n- 3;i>=0;i-=2)
        {
            for(int k=0;k<=(n/2)-y;k++)
            {
                System.out.print(" ");

            }
            for(int j=0;j<=i;j++)
            {
                System.out.print("*"+ " ");
            }
            System.out.println();
            y--;
        }
    }
}
