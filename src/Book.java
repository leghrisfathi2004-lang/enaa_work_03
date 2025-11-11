import java.util.Scanner;

public class Book {
    String title;
    String author;
    int price;

    static Scanner input = new Scanner(System.in);

    public Book(){
        System.out.println("entre le titre: ");
        title = input.nextLine();
        System.out.println("entre l author: ");
        author = input.nextLine();
        System.out.println("entre prix: ");
        price = input.nextInt();
    }

    public void display(){
        System.out.println("book titre: "+title+"\nbook author: "+author+"\nprice:"+price);
    }
}
