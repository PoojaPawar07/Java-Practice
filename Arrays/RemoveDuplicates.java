import java.util.Arrays;
public class RemoveDuplicates
 {
    public static void main(String args[])
    {
        int arr[]={1, 1, 2, 2, 3, 4, 4};
        int j=0;
        
        for(int i=0;i<arr.length;i++)
        {
            if(arr[j]!=arr[i])
            {
                j++;
                arr[j]=arr[i];
            }
        }
        int Uniquecount=j+1;
        System.out.println("Unique array "+Uniquecount);
        System.out.println(Arrays.toString(Arrays.copyOf(arr,Uniquecount)));
    }
    
}
