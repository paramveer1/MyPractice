package Multithreading.RaceCondition2;

public class Launch {
    public static void main(String[] args) {
        // MyThread myThread1 = new MyThread();
        //         MyThread myThread2 = new MyThread();
                MyThread myThread[] = new MyThread[100];
                for(int i = 0;i< myThread.length;i++){
                    myThread[i]=new MyThread();
                   
                    myThread[i].start();
                      try{
                    myThread[i].join();
               
               
               




        
    }
    catch(InterruptedException e    ){
        System.out.println(e);

    }

    myThread[i].show();




                }
                
               
                
              
     
    }
}
