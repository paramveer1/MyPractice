package Multithreading.RaceCondition2;
class MyThread extends  Thread {
   static  int count = 0;
   public void run(){

    count++;
 

    }
    void show(){
        System.out.println(count);
    }





}