import java.util.*;
class Solution {
   public static void main(String[] args)
   {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] nums=new int[n];
        for(int i=0;i<n;i++)
        {
            nums[i]=sc.nextInt();
        }
        Set<Integer> a=new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            a.add(nums[i]);
        }
        int n1=nums.length+ 2;
        int x=0;
        for(int i=1;i<=n1;i++)
        {
            if(!a.contains(i))
            {
                x=i;
                break;
            }
        }
        System.out.println(x);
        sc.close();
    }
}