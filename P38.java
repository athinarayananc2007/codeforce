import java.util.*;
public class P38 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int num=1;
        for(int i=0;i<n;i++)
        {
            for(int k=0;k<n-i-1;k++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++)
            {
                System.out.print(num+" ");
                

            }
            num++;
            System.out.println();
        }
        num=n- 1;
        for(int i=n- 2;i>=0;i--)
        {
            for(int k=0;k<n-i-1;k++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++)
            {
                System.out.print(num+" ");
                

            }
            num--;
            System.out.println();
        }
    }
}
