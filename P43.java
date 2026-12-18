import java.util.*;
public class P43 {
    public static void main(String[] args)

    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=2*n- 1;
        
        for(int i=0;i<=x+ 1;i++)
        {
            for(int j=0;j<=x+ 1;j++)
            {
                System.out.print(Math.max(Math.abs(n-i),Math.abs(n-j))+1 +" ");
            }
            
            System.out.println();
        }
    }
}
