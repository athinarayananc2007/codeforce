import java.util.*;
public class P2 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int x=0;
        int nums=1;
        for(int i=0;i<n- 1;i+=2)
        {
            x++;
            int num=nums;
            for(int k=0;k<n-x-1;k++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++)
            {
                if(j<i/2)
                {
                    System.out.print(num);
                    num++;
                }
                else if(j==i/2)
                {
                    System.out.print(num);
                    num--;
                }
                else{
                     System.out.print(num);
                     num--;
                }

            }
            nums++;
            
            System.out.println();
        }
        sc.close();
    }
}
