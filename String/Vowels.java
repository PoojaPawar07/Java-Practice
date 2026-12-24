public class Vowels
{
     public static void main(String args[])
    {
        String s="JAVA";
        boolean found=false;
        
        for(int i=0;i<s.length();i++)
        {
        
            char ch = Character.toLowerCase(s.charAt(i));

        
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
            {
                found=true;
                break;
            }
        }
            if(found)
            {
                   System.out.println(" String cointain vowels");
            }
            else
            {
                System.out.println("not cointain string");
            }
            
        
        
       }
    
    }


    

