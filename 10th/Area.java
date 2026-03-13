public class Area {

    // Area of circle
    public double area(double r){
        return Math.PI * r * r;
    }

    // Area of rectangle
    public double area(double l, double w){
        return l * w;
    }

    // Area of square
    public int area(int l){
        return l * l;
    }

    public static void main(String[] args){
        Area obj = new Area();

        System.out.println("Area of circle r=5: " + obj.area(5.0));
        System.out.println("Area of rectangle (3,4): " + obj.area(3.0, 4.0));
        System.out.println("Area of square (5): " + obj.area(5));
    }
}
