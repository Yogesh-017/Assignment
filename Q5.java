package TusharAssignment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Q5 {
    public static void main(String args[]){
     

       Scanner sc= new Scanner(System.in);
      
  ArrayList<String> names= new ArrayList<>();
        System.out.println("how many student name you want to includ in AL");
          int  n = sc.nextInt();

         
          
            for(int i=0;i<n;i++){
            String name=sc.next();
            if(!names.contains(name)) {
                names.add(name);
            }
           }

           
    Collections.sort(names);
    System.out.println(names);
    sc.close();
    }
}
