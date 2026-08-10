import java.util.Scanner;

class StringOperation
{
    private String str;

    public StringOperation(String s)
    {
        this.str = s;
    }

    public int sumOfSubStringNumber()
    {
        int i = 0, sum = 0;

       // char [] arr = str.toCharArray();

        for(i = 0 ; i < str.length(); i++)
        {
           int digit = str.charAt(i)- '0';

           sum = sum + digit;
        }

        return sum;
    }
}

class StringDemo9
{
    public static void main(String A[])
    {
        int iRet = 0;

        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the string");

        String str = sobj.nextLine();

        StringOperation ssobj = new StringOperation(str);

        iRet = ssobj.sumOfSubStringNumber();

        System.out.println("The sum of all substring of number is "+iRet);
    }
}