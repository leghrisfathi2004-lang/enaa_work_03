import java.util.Scanner;

public class Car {
    static Scanner input = new Scanner(System.in);
    int year;
    String brand;
    String model;

    public Car(){
       System.out.println("entre votre car brand: ");
       brand = input.nextLine();
       System.out.println("entre votre car model: ");
       model = input.nextLine();
       System.out.println("entre l anne de votre: ");
       year = input.nextInt();
    }

    public Car(String b, String m, int y){
        year = y;
        brand = b;
        model = m;
    }

    public void displayCar(){
        System.out.println("car brande: "+ brand);
        System.out.println("car model: "+ model);
        System.out.println("car year: "+ year);
    }

}
