import java.util.*;
public class P19 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int num=2;
        int x=1;
        for(int i=0;i<n;i++)
        {
            int y=x;
            x=x+num;
            for(int j=0;j<=i;j++)
            {
                System.out.print(y+" ");
                y--;

            }
            System.out.println();
            num=num+1;
        }
    }
}
