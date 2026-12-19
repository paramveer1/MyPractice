package Multithreading.Synchronized;

public class SynchronizedDemo {

    public static void main(String[] args) {
        MyThread myThread1 = new MyThread();
         MyThread myThread2 = new MyThread();
         myThread1.setName("Raju");
                  myThread2.setName("kaju");

         myThread1.start();
                  myThread2.start();


    }
}
