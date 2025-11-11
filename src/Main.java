import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        //1. Student Information
        /*student s1 = new student("ali", 20,'A');
        s1.displayInfo();*/

        //2. Product Details
        /*product p1 = new product(101, 8500.0, "Laptop");
        p1.displayProduct();*/

        //3. Rectangle Area
        /*Rectangle r1 = new Rectangle(5, 10);
        r1.display();*/

        //4. Bank Account
        /*BankAccount account1 = new BankAccount(49393239, 100);
        int choi;
        do {
            int montant = 0;
            System.out.println("-----welcome to BankAccount----- ");
            System.out.println("for add mone --> 1\nfor take money --> 2\nfor desplay --> 3\nfor exit --> 0");
            System.out.println("your choice: ");
            choi = input.nextInt();
            switch(choi){
                case 1:
                    System.out.println("entre le montant: ");
                    montant = input.nextInt();
                    account1.deposit(montant);
                    break;
                case 2:
                    System.out.println("entre le montant: ");
                    montant = input.nextInt();
                    account1.withdraw(montant);
                    break;
                case 3:
                    account1.displayBalance();
                    break;
                default :
                    break;
            }
        }while(choi != 0);*/

        //5. Car Details
        /*Car car1 = new Car();
        Car car2 = new Car("volvo", "passat", 2005);
        car1.displayCar();
        car2.displayCar();*/

        //6. Circle Measurements
        /*Circle c = new Circle(24);
        c.display();
        System.out.println("area: "+c.getArea());
        System.out.println("cumference: "+c.getCircumference());*/

        //7. Movie Rating
        /*Movie m = new Movie();
        m.displayRating();*/

        //8. Employee Salary
        /*Employee e1 = new Employee("fathi", 30000);
        e1.display();*/

        //9. Book Store
        /*Book b1 = new Book();
        Book b2 = new Book();
        Book b3 = new Book();
        b1.display();
        b2.display();
        b3.display();*/

        //10. Temperature Conversion
        Temperature t = new Temperature(45);
        t.display();

    }
}