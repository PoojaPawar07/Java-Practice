public class MissingNumber
 {
    public static void main(String args[])
    {
        int Num[]={1,2,4,5};
        int n=Num.length+1;

        int Expectedsum=n*(n+1)/2;
        int Actualsum=0;

        for(int i=0;i<Num.length;i++)
        {
            Actualsum+=Num[i];

        }
        System.out.println("Missin Number is "+(Expectedsum-Actualsum));

    }
}
