public class Rectangle {
    float length;
    float width;

    public Rectangle(float l, float w){
        length = l;
        width = w;
    }

    public float calculateArea(){
        float area = length * width;
        return area;
    }

    public void display(){
        System.out.println("length : " + length + "\nwidth: "+width);
        float area = calculateArea();
        System.out.println("area: " + area);
    }
}
