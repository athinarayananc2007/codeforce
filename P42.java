import java.util.*;
public class P42 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int t=0;
        for(int i=0;i<n;i++)
        {
            int num=1;
            
            for(int j=0;j<n*2;j++)
            {
                if(j<=i)
                {
                    System.out.print(num);
                    num++;
                    t=num-1;
                }
                else if(j>=(n*2)-i- 1)
                {
                    System.out.print(t);
                    t--;

                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
         t=0;
        for(int i=n- 2;i>=0;i--)
        {
            int num=1;
            
            for(int j=0;j<n*2;j++)
            {
                if(j<=i)
                {
                    System.out.print(num);
                    num++;
                    t=num-1;
                }
                else if(j>=(n*2)-i- 1)
                {
                    System.out.print(t);
                    t--;

                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        

    }
}
