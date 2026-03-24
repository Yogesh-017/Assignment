package TusharAssignment;
//Define an Interface Shape with abstract method area(). 
// Write a java program to calculate an area of Circle and Sphere.(use final keyword)

interface Shape{
    void area();
    final double pi=3.14;
}

class Circle implements Shape{
    
 double radius;
    Circle(double radius){
    this.radius=radius;
    }

   public void area(){
        System.out.println("the area of circle is "+pi*radius*radius);
    }
}
class Sphere implements Shape{
 double radius;
    Sphere(double radius){
    this.radius=radius;
    }

   public void area(){
        System.out.println("the area of circle is "+ 4*pi*radius*radius);
    }
}
public class Q2 {

    public static void main(String args[]){

        Circle a= new Circle(4);
        a.area();

        Sphere s= new Sphere(4);
        s.area();
    }
    
}
