import java.util.*;
public class P44 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
        for(int i=0;i<n;i++)
        {
            int num=1;
            for(int k=0;k<n-i-1;k++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<=2*i;j++)
            {
                if(j<=(2*i)/2)
                {
                    System.out.print(num);
                    num++;
                    if(j==(2*i)/2)
                    {
                        num-=2;

                    }
               }
                else{
                    System.out.print(num);
                    num--;
                }
            }
            System.out.println();
        }
        for(int i=n- 2;i>=0;i--)
        {
            int num=1;
            for(int k=0;k<n-i-1;k++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<=2*i;j++)
            {
                if(j<=(2*i)/2)
                {
                    System.out.print(num);
                    num++;
                    if(j==(2*i)/2)
                    {
                        num-=2;

                    }
               }
                else{
                    System.out.print(num);
                    num--;
                }
            }
            System.out.println();
        }
    }
}
