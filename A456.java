import java.util.*;
public class A456{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[][] l=new int[n][2];
        for(int i=0;i<n;i++)
        {
            l[i][0]=sc.nextInt();
            l[i][1]=sc.nextInt();
        }
        Arrays.sort(l,(a,b)->Integer.compare(a[0],b[0]));
        for(int i=0;i<n- 1;i++)
        {
            if(l[i][1]>l[i+ 1][1])
            {
                System.out.print("Happy Alex");
                return;
            }
        }
        System.out.print("Poor Alex");

    }
}