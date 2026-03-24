package TusharAssignment;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

//Write a program that implements a multi-thread application that has three threads.
//  First thread generates random integer every 1 second and if the value is even, second thread computes the square of the number and prints.
//  If the value is odd, the third thread will print the value of cube of the number.
public class Q4 {
    

    public static void main(String args[])throws InterruptedException, ExecutionException{
        ExecutorService executor= Executors.newFixedThreadPool(3);
        
for(int i=0;i<10;i++) { // the loop run until 10 operation with 10 sec delay delay are set at last 
      Callable<Integer> Random= () -> {
        
        int r = (int)(Math.random() * 100);     
        return r;

      };

      

      Future<Integer> fin = executor.submit(Random);
        int an = fin.get();
        
        if(an%2==0){
            System.out.println("the even random no is:"+an);
            Callable<Integer> square= () -> {
                return an*an;
            };


            Future<Integer> sq=executor.submit(square);
            System.out.println("Square of no is "+sq.get());
           
        }else {
               System.out.println("the even odd no is:"+an);
            Callable<Integer> odd= () -> {
                return an*an*an;
            };
            Future<Integer> cube = executor.submit(odd);
            System.out.println("the cube of number is "+cube.get());
            
        }
      
    Thread.sleep(1000);
}
    executor.shutdown();
    }
}
