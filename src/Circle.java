public class Circle {
    float radius;

    public Circle(float r){
        radius = r;
    }

    public double getArea(){
        double area;
        area = Math.PI * Math.pow(radius, 2);
        return area;
    }

    public double getCircumference(){
        double cir;
        cir = 2 * Math.PI * radius;
        return cir;
    }

    public void display(){
        System.out.println("radius: "+radius);


    }
}
