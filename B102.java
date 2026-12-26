
import java.util.*;
public class B102 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        long n=sc.nextLong();
        int c=0;

        while(n>9)
        {
            long t=n;
            long sum=0;

            while(t>0)
            {
                long r=t%10;
                sum=sum+r;
                t=t/10;
            }

            n=sum;
            c++;
        }

        System.out.print(c);
    }
}
