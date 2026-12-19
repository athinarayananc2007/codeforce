import java.util.*;
public class P47 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int num=1;
        
        for(int i=0;i<n;i++)
        {
            int t=num;
            int x=1;
            for(int j=0;j<n;j++)
            {
                if(t<=n)
                {
                System.out.print(t+" ");
                t++;
                }
                else if(t>=n)
                {
                    
                    System.out.print(x+" ");
                    x++;

                }
            
            }
            System.out.println();
            num++;
        }
    }
}
