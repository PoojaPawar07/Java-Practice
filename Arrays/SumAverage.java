import java.util.*;
public class SumAverage
 {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the array size");
        int size=sc.nextInt();
        System.out.println("Enter the array elements");
        int Nums[]=new int[size];
        
         
        int sum=0;

        for(int i=0;i<size;i++)
        {
            
            Nums[i]=sc.nextInt();
        }
        for(int m:Nums)
        {
            sum=sum+m;
        }
        double Average=sum/Nums.length;
        System.out.println("The sum of arra y is " +sum);
        System.out.println("The Average of array is " +Average);
    }
}
