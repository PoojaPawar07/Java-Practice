import java.util.*;
public class SelectionSort

{
    public static void main(String args[])
    {
        int Arr[]={3,6,8,1,9,7,6};
    
        for(int i=0;i<Arr.length-1;i++)
        
        {
             int minIndex = i;
            for(int j=i+1;j<Arr.length-1;j++)
            {
                if(Arr[j]<Arr[minIndex])
                {
                    minIndex=j;
                }
                int temp=Arr[minIndex];
                Arr[minIndex]=Arr[i];
                Arr[i]=temp;
            }
            
        }
        
        System.out.println(Arrays.toString(Arr));
    }
    
}
