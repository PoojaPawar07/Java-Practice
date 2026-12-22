import java.util.*;
class LinearSearch

{
    public static void main(String args[])
    {
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter the size of array");
     int size=sc.nextInt();
     System.out.println("Ennter the array elements");
     int Arr[]=new int[size];

     for(int i=0;i<Arr.length;i++)
     {
         Arr[i]=sc.nextInt();
     }
     System.out.println("Enter element to search");
     int search=sc.nextInt();

     for(int i=0;i<Arr.length;i++)
     {
        if(Arr[i]==search)
        {
            System.out.println("Number found at Index "+i);
        }
     }
    }
    
}
