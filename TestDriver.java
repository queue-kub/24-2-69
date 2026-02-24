//TestDriver.java
public class TestDriver{
    public static void main(String[] args){
        MyRectangle rectangle = new MyRectangle();
        rectangle.input();
        Double result = rectangle.calculateArea();
        System.out.println("The area of the rectangle is: " + result);
    }
}