import java.util.*;
public class SecondLargest 
{
    public static void main(String args[])
    {
        int Numbers[]={23,56,42,10,70};
        int First=Integer.MIN_VALUE;
        int Second=Integer.MIN_VALUE;

        for(int n:Numbers)
        {
            if(n>First)
            {
            Second=First;
            First=n;
            }
        
          else if (n>Second && n!=First)
        {
            Second=n;
        }
        }
    
        System.out.println("Second Largest " +Second);
        
    }
}
