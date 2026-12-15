import java.util.*;
public class BubbleSort {
    public static void main(String args[])
    {
        int Arr[]={5,6,1,2,6,8,3};
        
        for(int i=0;i<Arr.length;i++)
        {
            for(int j=0;j<Arr.length-i-1;j++)
            {
                if(Arr[j]>Arr[j+1])
                {
                    int temp=Arr[j];
                    Arr[j]=Arr[j+1];
                    Arr[j+1]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(Arr));
    }
    
}
