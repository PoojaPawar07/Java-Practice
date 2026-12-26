public class MostFrequentCharacter
{
    public static void main(String args[])
    {
        String s = "programming";

        char maxChar = ' ';
        int maxCount = 0;

        for(int i = 0; i < s.length(); i++)
        {
            int count = 0;
            char ch = s.charAt(i);

            for(int j = 0; j < s.length(); j++)
            {
                if(s.charAt(j) == ch)
                {
                    count++;
                }
            }

            if(count > maxCount)
            {
                maxCount = count;
                maxChar = ch;
            }
        }

        System.out.println("Most frequent character: " + maxChar);
        System.out.println("Frequency: " + maxCount);
    }
}
