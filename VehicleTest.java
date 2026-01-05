package assignment4;


abstract class Vehicle 
{
	
    void startEngine() 
    {
        System.out.println("Engine started");
    }
    abstract double calculateMileage();
}


class Car extends Vehicle 
{
    public double calculateMileage() 
    {
        return 15.0;
    }
}


class Bike extends Vehicle 
{
    public double calculateMileage() 
    {
        return 40.0;
    }
}


public class VehicleTest
{
    public static void main(String[] args) 
    {
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        v1.startEngine();
        System.out.println(v1.calculateMileage());

        v2.startEngine();
        System.out.println(v2.calculateMileage());
    }
}
