import java.util.*;
public class P58 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int num=1;
        int s=1;
        for(int i=0;i<n;i++)
        {
            for(int k=0;k<n-i-1;k++)
            {
                System.out.print(" ");
            }
            
            if(i!=n- 1)
            {
                for(int j=0;j<=i;j++)
                {
                    if(j==0 && i==0)
                    {
                        System.out.print(1);
                    }
                    else if(j==0)
                    {
                        System.out.print(1+" ");

                    }
                    else if(j==i)
                    {
                        System.out.print(num);
                    }
                    else
                    {
                        System.out.print("  ");
                    }
                }
                num++;
            }
            else{
                int x=1;
                for(int j=0;j<=2*i;j++)
                {
                    System.out.print(x);
                    x++;
                }
            }
            s++;
            System.out.println();
        }
    }
}
