import java.util.*;
public class RotateArray

{

     static void Reverse(int[]Arr,int left,int right)
    {
        while(left < right)
        {
          int temp=Arr[left];
          Arr[left]=Arr[right];
          Arr[right]=temp;
          left++;
          right--;
        }
    }
    public static void main(String args[])
    {
        int Arr[]={3,6,8,2,9,4};
        int k=3;
        k=k%Arr.length;

        Reverse(Arr,0,Arr.length-1);
        Reverse(Arr,0,k-1);
        Reverse(Arr,k,Arr.length-1);

        System.out.println(Arrays.toString(Arr));


    }
    
}
