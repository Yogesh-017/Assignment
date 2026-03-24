package TusharAssignment;
//Write a multithreading program in Java to display all
//  the vowels from a given string. (Use Thread class)

import java.util.Scanner;
class vowelChecker extends Thread{
String name;
vowelChecker(String name){
    this.name=name;
}

@Override
public void run(){
    for(int i=0;i<name.length();i++){
        char c=name.charAt(i);

        if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u'){
            System.out.print(c+" ");
        }
    }
}



}
public class q9 {


   public static void main(String args[]){

Scanner sc= new Scanner(System.in);

    String name= sc.next();

     vowelChecker th = new vowelChecker(name);
    Thread t1= new Thread(th,"t1");
    t1.start();



   }
    
}
