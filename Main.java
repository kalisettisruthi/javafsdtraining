// public class main {
//     public static void .main(String[] args){
//         System.out.println("sum = " ) ;
//     }
// }
// import java.util.*;
// public class main{
//     public static void main(String[] args)
//     Scanner sc = new Scanner(System.in);
//     int num=sc.nextInt() ;
//     int i;
//     int sum = 0 ;
//     for(i=1;i<num+1;i++)
//     {
//         sum = sum+i;
//         if(i==num)
//         System.out.print(i+ " = ") ;
//         else 

//     }       
// }

/*public class Main {
    public static void main(String[] args) {
        int i = 5 ;
        int j = 2 ;
        int k = max(i,j);
        System.out.println("the maximum between " + i + " and " + j + " is " + k ) ;

    }
    public static int max(int num1 , int num2){
        int result ;
        if (num1 > num2)
            result = num1;
        else 
            result = num2 ;
        return result ;
    }
}*/
/*class Vehicle {
    void start() {
        System.out.println("Vehicle is starting...");
    }
}
class Car extends Vehicle {
    void drive() {
        System.out.println("Car is driving...");
    }
}
class ElectricCar extends Car {
    void charge() {
        System.out.println("Electric car is charging...");
    }
}
public class Main {
    public static void main(String[] args) {
        ElectricCar myTesla = new ElectricCar();
        myTesla.start();  
        myTesla.drive();  
        myTesla.charge(); 
    }
}*/

// Parent Class
/*class Animal {
    public void makeSound() {
        System.out.println("The animal makes a sound");
    }
}

// Subclass 1
class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("The dog barks: Woof! Woof!");
    }
}

// Subclass 2
class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("The cat meows: Meow! Meow!");
    }
}

// Main Class to execute the code
public class Main{
    public static void main(String[] args) {
        // Parent class reference variables point to Subclass objects (Upcasting)
        Animal myDog = new Dog();
        Animal myCat = new Cat();
        Animal genericAnimal = new Animal();

        // The JVM resolves the method call at runtime based on the object type
        myDog.makeSound();          // Outputs: The dog barks: Woof! Woof!
        myCat.makeSound();          // Outputs: The cat meows: Meow! Meow!
        genericAnimal.makeSound();  // Outputs: The animal makes a sound
    }
}*/

/*interface Gradable {
    void calculateGrade();
}

class Person {
    void introduce() {
        System.out.println("I am a Person");
    }
}

class Student extends Person implements Gradable {
    int marks;

    Student(int marks) {
        this.marks = marks;
    }

    public void calculateGrade() {
        if (marks >= 90)
            System.out.println("Grade: A");
        else if (marks >= 75)
            System.out.println("Grade: B");
        else if (marks >= 50)
            System.out.println("Grade: C");
        else
            System.out.println("Grade: F");
    }

    @Override
    void introduce() {
        System.out.println("I am a Student");
    }
}

class Teacher extends Person {
    @Override
    void introduce() {
        System.out.println("I am a Teacher");
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student(85);
        s.calculateGrade();

        Person[] persons = {
            new Student(90),
            new Teacher()
        };

        for (Person p : persons) {
            p.introduce();
        }
    }
}*/
/*public class Main {
    public static void main(String[] args){
        try{
            int quantity = Integer.parseInt("abc");
            double price = 100.0;
            double total = quantity * price ;
            System.out.println("Total: ₹" + total);
        }catch (NumberFormatException e) {
            System.out.println("❌invalid quantity entered. Please eneter a number.");
            System.out.println("✔️ using default quantity: 1");
            double total = 100.0 ; //Fallback value
            System.out.println("Total: ₹" + total);

        }
        System.out.println(" Checkout Completed Successfully");
    }
}*/
/*public class Main {
    public static void main(String[] args) {
        System.out.println("Program started.");

        try {
            int dividend = 10;
            int divisor = 0;
            // This line causes an ArithmeticException
            int result = dividend / divisor; 
            
            // This line will be skipped because of the error above
            System.out.println("Result: " + result); 
            
        } catch (ArithmeticException e) {
            // This block executes because an ArithmeticException occurred
            System.out.println("Error caught: Cannot divide a number by zero!");
            System.out.println("System message: " + e.getMessage());
        }

        // The program successfully moves on to this line instead of crashing
        System.out.println("Program finished safely.");
    }
}*/

import java.util.ArrayList;
import java.util.Scanner;

// Custom exception for out-of-stock items
class OutOfStockException extends Exception {
    public OutOfStockException(String message) {
        super(message);
    }
}

// Product class to store item details
class Product {
    private int id;
    private String name;
    private double price;
    private int stock;

    public Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void reduceStock() throws OutOfStockException {
        if (this.stock <= 0) {
            throw new OutOfStockException("Sorry, " + this.name + " is out of stock!");
        }
        this.stock--;
    }
}

// Main E-Commerce Application
public class Main {
    public static void main(String[] args) {
        // ArrayList to store the product catalog
        ArrayList<Product> catalog = new ArrayList<>();
        catalog.add(new Product(101, "Laptop", 999.99, 2));
        catalog.add(new Product(102, "Smartphone", 499.99, 0)); // Out of stock
        catalog.add(new Product(103, "Headphones", 79.99, 5));

        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Welcome to the TechStore ---");
        
        // Display available products
        for (Product p : catalog) {
            System.out.println("ID: " + p.getId() + " | " + p.getName() + " | $" + p.getPrice() + " | Stock: " + p.getStock());
        }

        // Try-Catch block to handle user interaction and purchase errors
        try {
            System.out.print("\nEnter the Product ID you want to buy: ");
            String input = scanner.nextLine();
            
            // This might throw a NumberFormatException if user types letters
            int chosenId = Integer.parseInt(input); 

            Product selectedProduct = null;
            for (Product p : catalog) {
                if (p.getId() == chosenId) {
                    selectedProduct = p;
                    break;
                }
            }

            // Handle invalid Product ID
            if (selectedProduct == null) {
                System.out.println("Product ID not found in our catalog.");
                return;
            }

            // Attempt to purchase (might throw OutOfStockException)
            selectedProduct.reduceStock();
            System.out.println("Success! You bought a " + selectedProduct.getName() + " for $" + selectedProduct.getPrice());

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid input format. Please enter numbers only for the Product ID.");
        } catch (OutOfStockException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("\nThank you for visiting TechStore!");
        }
    }
}


