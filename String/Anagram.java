import java.util.Arrays;
public class Anagram

{
    public static void main(String args[])
    {
       String a="listen";
       String b="silent";

       if(a.length()!=b.length())
       {
        System.out.println("String are not anagrams");
        return;
       }
       char[]s1=a.toLowerCase().toCharArray();
       char[]s2=b.toLowerCase().toCharArray();

    Arrays.sort(s1);
    Arrays.sort(s2);

    if(Arrays.equals(s1,s2))
    {
        System.out.println("String are anagrams");
    }
    else
        {
            System.out.println("String are not anagrams");

        }
    }

    
}
