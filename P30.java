import java.util.*;
public class P30 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++)
        {
            System.out.print((char)(i+64)+ " ");
            System.out.print(10-i+ " ");
            System.out.print((char)(i+5+64)+" ");
            System.out.print(i+ " ");
            System.out.println();
        }
        sc.close();
        

    }
}
