import java.util.*;
public class B499 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        String[] a=new String[m];
        String[] b=new String[m];
        for(int i=0;i<m;i++)
        {
            a[i]=sc.next();
            b[i]=sc.next();
        }
        for(int i=0;i<n;i++)
        {
            String s=sc.next();
            for(int j=0;j<m;j++)
            {
                if(s.equals(a[j]))
                {
                    if(b[j].length()<a[j].length())
                    {
                        System.out.print(b[j]+" ");

                    }
                    else
                    {
                        System.out.print(a[j]+" ");
                    }
                    break;
                }
            }
        }
        sc.close();
    }
}
