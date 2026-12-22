
import java.util.*;
public class P53 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int num=1;

        for(int i=0;i<n;i++)
        {
            int y=num;

            if(i%2!=0)
            {
                y=num+i;
                for(int j=0;j<=i;j++)
                {
                    System.out.print(y+" ");
                    y--;
                }
            }
            else
            {
                for(int j=0;j<=i;j++)
                {
                    System.out.print(y+" ");
                    y++;
                }
            }

            num=num+i+1;
            System.out.println();
        }
    }
}
