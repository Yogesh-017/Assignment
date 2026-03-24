package TusharAssignment;
//Write a java program to accept Employee name from the user and 
// check whether it is valid or not. If it is not valid then throw user defined
//  Exception “Name is Invalid”otherwise display it.
import java.util.*;
public class q8 {
    public static void main(String args[]){

        Scanner sc= new Scanner(System.in);
 try {
            System.out.print("Enter employee name: ");
            String name = sc.nextLine().trim();

            if (name.isEmpty() || !name.matches("[a-zA-Z ]+")) {
                throw new Exception("Name is Invalid");
            }

            System.out.println("Valid name: " + name);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
