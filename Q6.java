package TusharAssignment;
import java.util.Scanner;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.ListIterator;
public class Q6 {
    public static void main(String args[]){

            Scanner sc= new Scanner(System.in);
            LinkedList<String> list= new LinkedList<>();

            ListIterator<String> lst= null;

            System.out.println("enter how many names you want to insert in list");
            int n=sc.nextInt();

            for(int i=0;i<n;i++){
                list.add(sc.next());
            }

            Iterator<String> it = list.iterator();

            // for( String x: list){
            //     System.out.print(x+" "); its foreach loop standar and simple
            // }
              System.out.println("iterator");
            while(it.hasNext()){
                String name=it.next();
                System.out.println(name);
            }
              System.out.println();
            System.out.println("using listitr");
            lst= list.listIterator();
             while(lst.hasNext()){
                 String name = lst.next();        
                 System.out.println(name);
             }

             sc.close();
    }
}
