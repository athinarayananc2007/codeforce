import java.util.*;
public class P41 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            for(int k=0;k<n-i-1;k++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<=i*2;j++)
            {
                if(j==0 || j==2 *i)
                {
                    System.out.print("|"+" ");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        for(int i=n- 1;i>=0;i--)
        {
            for(int k=0;k<n-i-1;k++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<=i*2;j++)
            {
                if(j==0 || j==i*2)
                {
                    System.out.print("|"+" ");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
