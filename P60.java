import java.util.*;
public class P60 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
        for(int i=0;i<n;i++)
        {
            int num=1;
            for(int j=0;j<=i*2;j++)
            {
                if(j<i)
                {
                    System.out.print(num);
                    num++;
                }
                else if(j>=i)
                {
                    System.out.print(num);
                    num--;
                }
            }
            
            System.out.println();
        }
         for(int i=n- 2;i>=0;i--)
        {
            int num=1;
            for(int j=0;j<=i*2;j++)
            {
                if(j<i)
                {
                    System.out.print(num);
                    num++;
                }
                else if(j>=i)
                {
                    System.out.print(num);
                    num--;
                }
            }
            
            System.out.println();
        }
    }
}
