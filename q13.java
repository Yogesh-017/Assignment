package TusharAssignment;
class Thr extends Thread {

    @Override
    public void run(){
        

        try { 
            
            for(char ch='A';ch<='Z';ch++){
                Thread.sleep(3000);
            System.out.println(ch);}
        }
        catch (InterruptedException e){
            e.printStackTrace();
        }
            
    }
       
    }

public class q13 {
    public static void main(String args[]){

        Thr thr= new Thr();
        
        thr.start();


    }
}
