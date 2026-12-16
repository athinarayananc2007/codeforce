import java.util.*;
public class P34 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=n+n+ 1;
        int y=1;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(j!=0)
                {
                    System.out.print("*");
                }
                if(i%2==0)
                {
                    System.out.print(y);
                    y++;
                }
                else
                {
                    System.out.print(x);
                    x++;
                }
            }
            System.out.println();
        }
    }
}
