import java.util.*;
class BinarySearch
{
    public static void main(String args[])
    {
       int Numbers[]= {12, 20, 32, 60, 65, 80, 96};
       int Search=80;
       int low=0;
       int High=Numbers.length-1;
       int Index=-1;
       while(low<=High)
       {
        int mid =( High + low ) / 2;
        if(Numbers[mid]==Search)
        {
            
            Index=mid;
            break;
        }
            else if(Numbers[mid]<Search)
            {
                low=mid+1;   
            }
        else
        {
            High=mid-1;
        }
       }

          System.out.println(Index != -1 ? "Found at index " + Index : "Not found");

    }
}
