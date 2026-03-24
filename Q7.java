package TusharAssignment;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
//Write a java program to accept the details of ‘n’ employees (EName, Salary) from
//the user, store them into the Hash table and displays the Employee Names having maximum
//Salary



public class Q7 {
    public static void main(String args[]){
            Scanner sc= new Scanner(System.in);
        HashMap<String,Integer> emp=new HashMap<>();

        System.out.println("how many employee you want to store");
        int n=sc.nextInt();


        for(int i=0;i<n;i++){
            emp.put(sc.next(), sc.nextInt());
        }

         Map.Entry<String, Integer> maxEntry = 
        Collections.max(emp.entrySet(), Map.Entry.comparingByValue());

    System.out.println("employee: " + maxEntry.getKey());

    }
}
