import java.util.*;
public class P48 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int n1=n;
        int n2=1;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(i==j)
                {
                    System.out.print(n1);
                    n1--;
                }
                if(i+j==n- 1)
                {
                    if(i!=j)
                    {
                    System.out.print(n2);
                    }
                    n2++;
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
