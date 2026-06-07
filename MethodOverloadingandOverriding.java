package Week2;

//==========================================
//PART 1: METHOD OVERLOADING (Compile-time Polymorphism)
//==========================================
class Calculator {
 
 // Overloaded method: adds two integers
 public int add(int a, int b) {
     return a + b;
 }

 // Overloaded method: adds three integers
 public int add(int a, int b, int c) {
     return a + b + c;
 }

 // Overloaded method: handles double values for extra flexibility
 public double add(double a, double b) {
     return a + b;
 }
}

//==========================================
//PART 2: METHOD OVERRIDING (Runtime Polymorphism)
//==========================================
class Vehicle {
 // Base method to be overridden
 public void startEngine() {
     System.out.println("Vehicle engine starting... (Generic sound)");
 }
}

class Car extends Vehicle {
 // Overriding the base class method
 @Override
 public void startEngine() {
     System.out.println("Car engine purrs to life: Vroom Vroom!");
 }
}

//==========================================
//EXECUTION / TESTING
//==========================================
public class MethodOverloadingandOverriding {
 public static void main(String[] args) {
     
     // Testing Method Overloading
     System.out.println("=== Testing Method Overloading ===");
     Calculator calc = new Calculator();
     
     System.out.println("Adding 2 integers (5 + 10): " + calc.add(5, 10));
     System.out.println("Adding 3 integers (5 + 10 + 15): " + calc.add(5, 10, 15));
     System.out.println("Adding 2 doubles (5.5 + 4.5): " + calc.add(5.5, 4.5));
     System.out.println();

     // Testing Method Overriding
     System.out.println("=== Testing Method Overriding ===");
     Vehicle myVehicle = new Vehicle();
     Vehicle myCar = new Car(); // Runtime polymorphism / Upcasting
     
     myVehicle.startEngine(); // Calls the base class implementation
     myCar.startEngine();     // Calls the overridden subclass implementation
 }
}