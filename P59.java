import java.util.*;
public class P59 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int num=1;
        int x=n-1;
        for(int i=0;i<n;i++)
        {
            int t=num;
            for(int j=0;j<=i;j++)
            {
                System.out.print(t+" ");
                t=t+(x-j);


            }
            num++;
            System.out.println();
        }
    }
}
