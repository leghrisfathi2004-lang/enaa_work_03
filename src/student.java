public class student {
    String name;
    int age;
    char grad;
    public student(String nom, int ag, char gr){
        this.name = nom;
        this.age = ag;
        this.grad = gr;
    }

    public void displayInfo(){
        System.out.println("nome: "+ name + "\nage: " + age +"\ngrade" + grad);
    }
}
