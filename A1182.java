import java.util.*;
public class A1182 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        double n=sc.nextInt();
        if(n%2==0)
        {
           int result1 = (int) Math.pow(2, n/2);
           System.out.println(result1);
        }
        else
        {
            System.out.print("0");
        }
        sc.close();
    }
}
