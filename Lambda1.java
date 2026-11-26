interface Calculator
{
    int calculate(int a , int b);
}

interface Task{
    void execute();
}

interface Square
{
    int square(int a);
}

interface Greeting{
    void greet();
}


class Lambda1
{
    public static void main(String A[])
    {
        Calculator c1 = (int a , int b) ->{
            int result = a + b;
            System.out.println("result "+result);
            return result;
        };
        c1.calculate(10, 20);


        Task t1 = () ->System.out.println("Task executed");
        t1.execute();


        Square s1 = (int number) -> number * number;
        System.out.println(s1.square(10));

        Greeting g1 = () ->System.out.println("Greeting from chaitanya");
        g1.greet();
    }
}