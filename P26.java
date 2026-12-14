import java.util.*;
public class P26 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int num=2;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(i==n- 1)
                {
                    System.out.print(1);
                }
                else
                {
                    System.out.print(num);
                }
            }
            num++;
            System.out.println();
        }
    }
}
