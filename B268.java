import java.util.*;
public class B268 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int t=n;
         for(int i=n;i>=1;i--)
         {
            t=t+i*(n- i);
         }
         System.out.print(t);
         sc.close();
    }
}
