package Multithreading.Synchronized;

public class MyThread extends Thread {
    
   public  void run(){
    for(int i = 1;i<= 5;i++){
        printer();
    
   

    }
    


    }
    static synchronized void printer(){
        String name = currentThread().getName();
         System.out.println(name+ " is printing" );

        
    }
    
}
