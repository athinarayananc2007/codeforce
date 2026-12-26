import java.util.*;
public class A520{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String s=sc.next().toLowerCase();
        HashSet<Character> set=new HashSet<>();
        for(int i=0;i<n;i++)
        {
            if((s.charAt(i)>='a' && s.charAt(i)<='z') || (s.charAt(i)>='A' && s.charAt(i)<='Z'))
            {
                set.add(s.charAt(i));
            }
        }
        if(set.size()==26)
        {
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
    }
}