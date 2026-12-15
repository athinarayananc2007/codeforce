import java.util.*;
public class B1916 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t>0)
        {

        long x=sc.nextLong();
        long y=sc.nextLong();
        long a=x;
        long b=y;

        while(b!=0)
        {
            long temp=a%b;
            a=b;
            b=temp;
        }
        if(y%x==0)
        {
            long m=(y*y)/x;
            System.out.println(m);
        }
        else{
            long m=(x*y)/a;
            System.out.println(m);
        }
        t--;
    }
        
    }
}
