package TusharAssignment;
//Write a program in Java which will show lifecycle (creation, sleep, and dead) 
// of a thread. Program should print randomly the name of thread and value of sleep time. 
// The name of the thread should be hard coded through constructor.
//  The sleep time of a thread will be a random integer in the range 0 to 4999
import java.util.Scanner;
class MyThread extends Thread {

MyThread(String name){
    super(name);
}

    public void run() {
        int t = (int)(Math.random() * 5000);
        System.out.println("state  of thread is"+Thread.currentThread().getState());
        System.out.println("randomly generated sleep time is"+t);
        try {
        Thread.sleep(t);
       System.out.println("name of thread is"+Thread.currentThread().getState());
        }catch (InterruptedException e){

            e.printStackTrace();
        }

    }
}


public class q10 {
    public static void main(String args[])throws InterruptedException {
        Scanner sc= new Scanner(System.in);
        System.out.println("give the thread name");

        MyThread t1 = new MyThread("First");
        System.out.println(t1.getState());

        MyThread t2 = new MyThread("Second");
           System.out.println(t2.getState());

        MyThread t3 = new MyThread("Third");
           System.out.println(t3.getState());

         t1.start();
        t2.start();
        t3.start();

         t1.join(); System.out.println(t1.getState());

        t2.join(); System.out.println(t2.getState());

        t3.join(); System.out.println(t3.getState());


        sc.close();

    }
}
