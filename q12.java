package TusharAssignment;

class Counter {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public synchronized int getCount() {
        return count;
    }
}

class MyTask implements Runnable {
    private Counter counter;

    MyTask(Counter counter) {
        this.counter = counter;
    }

    public void run() {
        for (int i = 0; i < 10000; i++) {
            counter.increment();
        }
    }
}
// if we avaoid to use counter then we will face Race condition Phenomena which will give random n < 10000 
//every run synchronized thread do allocateresources sequentially its importat
public class q12 {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        MyTask task = new MyTask(counter);

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Count: " + counter.getCount());
    }
}
