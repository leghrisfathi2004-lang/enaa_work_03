public class Temperature {
    double celsius;

    public Temperature(double c){
        celsius = c;
    }

    public double toFahrenheit(){
        return (celsius * 9/5) + 32;
    }

    public void display(){
        System.out.println("temperatur en c: "+ celsius);
        System.out.println("temperatur en f: "+ toFahrenheit());
    }
}
