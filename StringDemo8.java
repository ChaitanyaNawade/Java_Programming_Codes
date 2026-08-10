import java.util.Scanner;

class StringOperation
{
    private String str;

    public StringOperation(String s)
    {
        this.str = s;
    }

    public void displaySubString()
    {
        int i = 0 , j = 0;

        for(i = 0 ; i <= str.length(); i++)
        {
            for(j = i + 1 ; j <= str.length(); j++)
            {
                System.out.print(str.substring(i,j)+" ");
            }
            System.out.println();
        }
    }
}

class StringDemo8
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter the string");

        String str = null;

        str = sobj.nextLine();

        StringOperation ssobj = new StringOperation(str);

        ssobj.displaySubString();
    }
}