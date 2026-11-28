interface Calculator
{
    int calculate(int a , int b);
}

class Demo 
{
    public static int add(int a , int b)
    {
        return a + b;
    }
}


public class MethodReference
{
    public static void main(String A[])
    {
        Calculator c1 = Demo::add;

        System.out.println(c1.calculate(10, 20));
    }
}