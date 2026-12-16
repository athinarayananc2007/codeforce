import java.util.*;
public class P35 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=(n*n)-n+ 1;
        for(int i=0;i<n;i++)
        {
            int t=x;
            for(int j=0;j<n;j++)
            { 
                if(j!=0)
                {
                    System.out.print("*");

                }
                System.out.print(t);
                t++;
            }
            System.out.println();
            x=x-n;
        }

    }
}
