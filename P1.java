import java.util.*;
public class P1 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=0;
        for(int i=0;i<n- 1;i+=2)
        {
            x++;
            char a='A';
            for(int k=0;k<n-x-1;k++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++)
            {
                if(j<i/2)
                {
                    System.out.print(a);
                    a++;
                }
                else if(j==i/2)
                {
                    System.out.print(a);
                    a--;
                }
                else{
                     System.out.print(a);
                     a--;
                }

            }
            System.out.println();
        }
        sc.close();
    }
}
