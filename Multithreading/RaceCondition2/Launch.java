package Multithreading.RaceCondition2;

public class Launch {
    public static void main(String[] args) {
        MyThread myThread1 = new MyThread();
                MyThread myThread2 = new MyThread();
                myThread1.start();
                myThread2.start();
                // for(int i  = 1 ;i<99;i++){
                                    System.out.println(MyThread.count);

                // }a
               




        
    }
    
}
