package TusharAssignment;

public class Q11 {
    public static void main(String[] args) {
        Thread t = Thread.currentThread();

        System.out.println("Before change:");
        System.out.println("Thread Name: " + t.getName());
        System.out.println("Thread Priority: " + t.getPriority());

        t.setName("MyThread");
        t.setPriority(2);

        System.out.println("After change:");
        System.out.println("Thread Name: " + t.getName());
        System.out.println("Thread Priority: " + t.getPriority());
    }
}
