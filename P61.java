import java.util.*;
public class P61 {
    public static void main(String[] args)

    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=2*n- 1;
        
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<=2*n;j++)
            {
                System.out.print(Math.max(Math.abs(n-i),Math.abs(n-j))+" ");
            }
            
            System.out.println();
        }
    }
}
