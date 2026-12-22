
import java.util.*;
public class P54 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[][]=new int[n][n];
        int num=1;

        for(int s=0;s<2*n-1;s++)
        {
            if(s%2==0)
            {
                for(int i=Math.min(s,n-1);i>=0;i--)
                {
                    int j=s-i;
                    if(j<n)
                    {
                        a[i][j]=num++;
                    }
                }
            }
            else
            {
                for(int j=Math.min(s,n-1);j>=0;j--)
                {
                    int i=s-j;
                    if(i<n)
                    {
                        a[i][j]=num++;
                    }
                }
            }
        }

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
    }
}
