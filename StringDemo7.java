class StringDemo7
{
    public static void main(String A[])
    {
        String s = "chaitanya";

        s = "shubham";

        System.out.println(s);

        for(int i = 0 ; i < s.length() ; i++)
        {
            int Digit = Integer.parseInt(s.charAt(i));

            System.out.println(Digit);
        }
    }
}