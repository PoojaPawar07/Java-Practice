import java.util.*;
class MoveZerosToEnd
{
    public static void main(String args[])
    {
        int Arr[]={10,37,0,76,0,56,0};
        int Pos=0;
        for(int i=0;i<Arr.length;i++)
        {
            if(Arr[i]!=0)
            {
                Arr[Pos]=Arr[i];
            Pos++;
        }
    }
        while(Pos<Arr.length)
        {
            Arr[Pos]=0;
            Pos++;
        }
        System.out.println(Arrays.toString(Arr));
       
    }
}
