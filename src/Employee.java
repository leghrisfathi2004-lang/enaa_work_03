public class Employee {
    String name;
    int salary;

    public Employee(String name, int salary){
        this.name = name;
        this.salary = salary;
    }

    public double annualSalary(){
        return salary * 12;
    }

    public void display(){
        System.out.println("nom: " + name);
        System.out.println("salaire: " + salary + " et pour annuelle: " + annualSalary());
    }

}
