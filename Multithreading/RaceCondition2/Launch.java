package Multithreading.RaceCondition2;

public class Launch {
    public static void main(String[] args) {
        MyThread myThread1 = new MyThread();
                MyThread myThread2 = new MyThread();
myThread1.start();
myThread2.start();

try  {
    myThread1.wait();
    Thread.sleep(44);
    myThread1.join();
myThread2.join();
    
} catch (InterruptedException e) {
    System.out.println(e);
                  
}

MyThread.show();
    }}

                // MyThread myThread[] = new MyThread[100000];
                // for(int i = 0;i< myThread.length;i++){
                //     myThread[i]=new MyThread();
                   
                //     myThread[i].start();
                // }
    //             for(int i = 0;i<myThread.length;i++){
    //                   try{
    //                 myThread[i].join();  
    // }

//     catch(InterruptedException e    ){
//         System.out.println(e);

//     }
//    }
                
                
              
     
    
