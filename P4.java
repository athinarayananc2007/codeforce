import java.util.*;
public class P4 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=n- 1;i>=0;i--)
        {
            for(int j=0;j<2*n;j++)
            {
                if(i==0 || i==n- 1 || j==0 || j==2*n- 1)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        sc.close();
    }
}
