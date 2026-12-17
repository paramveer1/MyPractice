package LogicalProgrammes;
import  java.util.Scanner;

public class Armstrong4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter num to check armstrong");
        int num = sc.nextInt();
        int temp =  num;
        int arm = 0;
        int count = 0;
        while(temp!= 0){
            temp = temp/10;
            count ++;

        }
        temp = num;
        while(temp != 0){
            int rem = temp % 10;
            int mul = 1;
            for(int i = 1;i<= count;i++){
                mul = mul * rem;

            }
            temp = temp / 10;
            arm = arm + mul;
        }
        if(arm ==  num ){
            System.out.println("Armstong number");
        }
        else{
            System.out.println("Not Armstrong");
        }
        
    }
    
}
