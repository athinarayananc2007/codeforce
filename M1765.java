import java.util.*;
public class M1765 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t>0)
        {
            int n=sc.nextInt();
            int d=n;
            for(int i=2;i*i<=n;i++)
            {
                if(n%i==0)
                {
                    d=i;
                    break;
                }
            }
            int a=n/d;
            int b=n-a;
            System.out.println(a+" "+b);
            t--;
        }
        

    }
}
