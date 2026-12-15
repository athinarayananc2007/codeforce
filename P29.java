import java.util.*;
public class P29 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int s=1;
        int num=1;
        for(int i=0;i<n;i++)
        {
            int sum=0;
            int c=0;
            for(int k=0;k<n-i- 1;k++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<s;j++)
            {
            
                
                if(j==s/2 && j!=0)
                {
                    int t=num;
                    for(int x=0;x<c;x++)
                    {
                        sum=sum+t;
                        t+=2;
                    }
                    System.out.print(sum+" ");
                    
                }
                else
                {
                    sum=sum+num;
                    System.out.print(num+" ");
                    num=num+2;
                    c++;
                    
                }
                
                
            }
            s=s+2;
            System.out.println();
        }
    }
}
