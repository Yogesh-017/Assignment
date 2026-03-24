package TusharAssignment;
//Write a program for multilevel inheritance such that country is 
// inherited from continent. State is inherited from country.
//  Display the place, state, country and continent.



class Continent{
 String continent;

Continent(String continent){
    this.continent=continent;
  
}
// public  void show(){
//     System.out.println(continent);
// }
}

class Country extends Continent  {
    String country;

    Country (String continent,String country){
    super(continent);
      this.country=country;
}
//  public  void show(){
//     System.out.println(country);
// }
}

class State extends Country {
    String state;
    State(String continent, String country,String state){
        super(continent,country);
        this.state=state;
    }
//      public  void show(){
//     System.out.println(state);
// }
}
class District extends State{
String district;

District(String continent, String country,String state, String district){
super(continent,country,state);
this.district=district;
}
 public  void show(){
    System.out.println(district);
}
public void Details(){
    System.out.println("continenet: "+continent);
     System.out.println("continenet: "+country);
      System.out.println("continenet: "+state);
       System.out.println("continenet: "+district);

    
}

}


public class Q3 {

    public static void main(String args[]){
        District district = new District("asia","INDIA","maharashtra","nashik");
        district.Details();
        
    }
    
}
