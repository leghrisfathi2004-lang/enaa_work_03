public class product {
    private int id;
    private String name;
    private double price;

    public product(int id, double price, String name){
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public void displayProduct(){
        System.out.println("product name: " + name + "\nproduct id: " + id + "\nproduct price: " + price);
    }
}
