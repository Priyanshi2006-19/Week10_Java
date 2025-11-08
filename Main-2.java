class Shape{
void area(int side){
 int square=side*side;
    System.out.println("Area of Square with side "+side+" is: "+square);
}
void area(int length,int breadth){
 int rectangle=length*breadth;
  System.out.println("Area of Rectangle with sides "+length+""+breadth+" is: "+rectangle);
}
void area(double radius){
double circle=Math.PI*radius*radius;
 System.out.println("Area of Circle with radius "+radius+" is: "+circle);
}
}
public class Main {
 public static void main(String [] args){
 Shape s=new Shape();
 s.area(2.5);
 }   
}
