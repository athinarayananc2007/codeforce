import java.util.*;
public class A469 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        TreeSet<Integer> set=new TreeSet<>();
        int x=sc.nextInt();
        for(int i=0;i<x;i++)
        {
            int a=sc.nextInt();
            set.add(a);
        }
        int y=sc.nextInt();
        for(int i=0;i<y;i++)
        {
            int b=sc.nextInt();
            set.add(b);
        }
        if(set.size()==n)
        {
            System.out.print("I become the guy.");
        }
        else{
            System.out.print("Oh, my keyboard!");
        }
    }
    
}
