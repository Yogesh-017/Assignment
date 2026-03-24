package TusharAssignment;
//Define an abstract class Shape with abstract methods area() and volume().
//  Write a java program to calculate area and volume of Cone and Cylinder.
 abstract class shape{
    double radius,height;


    shape(double radius,double height){
         this.radius=radius;
        this.height= height;
    }
    
    abstract double area();
    abstract double volume();

}
class Cone extends shape {
    double SlangHeight;
    final double Pi=3.14;

    Cone(double radius, double height, double SlangHeight ){
       super(radius,height);
        this.SlangHeight = SlangHeight;
    }

    @Override
    public double area(){
        double ans= Pi*radius*(radius+SlangHeight);
        return ans;
    }
    @Override
    public double volume(){
      double ans= (1.0/3)*Pi*radius*radius*height;
      return ans;
    }
}
class Cylinder extends shape{

 final double Pi=3.14;

    Cylinder(double radius,double height){
       super(radius,height);
    }

    @Override
    public double area(){
        double ans= 2*Pi*radius*(radius+height);
            return ans;

    }
        @Override
    public double volume(){
        double ans= Pi*radius*radius*height;
        return ans;
        }

}
public class Q1 {
    public static void main(String args[]){

        Cone cone= new Cone(3,5,9);
        System.out.println("thre area of cone is "+cone.area()+"\n"+"the volume of cone is "+cone.volume());
        System.out.println();
        Cylinder cylinder = new Cylinder(4,9);
 System.out.println("thre area of Cylinder is "+cylinder.area()+"\n"+"the volume of Cylinder is "+cylinder.volume());
    }
}
