package Multithreading.RaceCondition2;
class MyThread extends  Thread {
     static int count = 0;
   public void run(){

 for(int i = 1;i<= 5;i++){
  count++;
}
  

   
 

    }
   static  void  show(){
        System.out.println(count);
    }





}