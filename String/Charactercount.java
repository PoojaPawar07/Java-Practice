public class Charactercount
{
    public static void main(String args[])
    {
        String s="aabb";
        boolean found=false;
        for(int i=0;i<s.length();i++)
        {
            int count=0;
            char ch=s.charAt(i);

            for(int j=0;j<s.length();j++)
            {
                if(s.charAt(j)==ch)
                {
                    count++;

                }
            }
                if(count==1)
                {
                    found=true;
                    System.out.println(ch);
                    break;
                }
            }
        
         if(!found)
        {
            System.out.println("No non-repeating character");
        }
    }
}
