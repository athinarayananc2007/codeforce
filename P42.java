import java.util.*;
public class P42 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
        for(int i=0;i<n;i++)
        {
            int num=1;
            
            for(int j=0;j<n*2;j++)
            {
                if(j<=i)
                {
                    System.out.print(num);
                    num++;
                }
                if(j>=(n*2)-i)
                {
                    System.out.print(num);
                    num--;

                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

    }
}
