interface Vehicle
{
    void start();
}


// Before  Java 8 we need write this much boilerplate code 
// class Car implements Vehicle
// {
//     public void start()
//     {
//         System.out.println("car engine is started");
//     }
// }

// class Bike implements Vehicle{
//     public void start()
//     {
//         System.out.println("Bike engine started");
//     }
// }


public class Functional
{
    public static void main(String A[])
    {
        Vehicle v1 = new Vehicle() 
        {
            public void start()
            {
                System.out.println("Car engine started");
            }
        };
        v1.start();

        Vehicle v2 = new Vehicle() 
        {
            public void start(){
                System.out.println("Bike Engine is started");
            }
        };
        v2.start();
    }
}