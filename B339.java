import java.util.*;
public class B339 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int[] a=new int[m];
        for(int i=0;i<m;i++)
        {
            a[i]=sc.nextInt();
        }
        long s=a[0]- 1;
        for(int i=0;i<m- 1;i++)
        {
             if(a[i+ 1]>=a[i])
             {
                s=s+a[i+ 1]-a[i];
             }
             else{
                s=s+n-a[i]+a[i+ 1];
             }


        }
        System.out.print(s);
    }
}
