import java.util.Scanner;

public class Movie {
    static Scanner input = new Scanner(System.in);
    String title;
    float rating;

    public Movie(){
        System.out.println("entre le titre de movie: ");
        title = input.nextLine();
        do {
            System.out.println("entre votre rating: ");
            rating = input.nextFloat();
        }while((rating < 0)||(rating > 10));
    }

    public void displayRating(){
        if(rating < 5)
            System.out.println("poor");
        else if (rating > 8)
            System.out.println("Excellent");
        else System.out.println("Good");
    }
}
