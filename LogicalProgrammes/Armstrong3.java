package LogicalProgrammes;
import java.util.Scanner;


public class Armstrong3 {

    public static void main(String [] args){
        System.out.println("Enter number to check Armstrong");
        Scanner sc = new Scanner(System.in);  //
       int num =  sc.nextInt();   //
        int temp = num;
        int count = 0;

        while(temp!= 0){      //
            count++;
            temp = temp / 10;

        }


        temp  = num;
        int arm = 0;
        while(temp != 0){
            int rem = temp % 10;
            int mul = 1;
            for(int i = 1;i<= count;i++){
               mul =  rem*mul;

            }
            arm = arm + mul;


            temp = temp/10;

        }
        if(arm == num){
            System.out.println("Num is Armstrong");
        }
        else{
            System.out.println("Not Armstrong");
        }
    }
    
}
