import java.util.*;
public class P5 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=0;
        int y=(2*n)- 1;
        for(int i=0;i<n;i++)
        {
            
            for(int j=0;j<2*n;j++)
            {
                if(j<=x || j>=y)
                {
                    if(j%2==0)
                    {
                        System.out.print(1);
                    }
                    else
                    {
                        System.out.print(0);
                    }
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
            x++;
            y--;
        }
        int a=n+ 1;
        int b=2*n- 1;
        for(int i=n- 2;i>=0;i--)
        {
            
            for(int j=0;j<2*n;j++)
            {
                if(j<=i || (j>=a && j<=b))
                {
                    if(j%2==0)
                    {
                        System.out.print(1);
                    }
                    else
                    {
                        System.out.print(0);
                    }
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
            a++;

           
        }
        sc.close();

    }
}
