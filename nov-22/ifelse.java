import java.util.Scanner;

class ifelse{
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);  

        //Boolean using if else conditions

        boolean rain = sc.nextBoolean();   
        int num1 = sc.nextInt();   
        int num2 = sc.nextInt();

 
        if(rain){
           System.out.println("Take an umberla");
        }else{
            System.out.println("Enjoy the sun light");
        }

        //Comparison Operators using if else conditions

        // Greater than comparision
        if(num1 > num2){
           System.out.println("Ram is right");
        }else{
            System.out.println("Ram is wrong");
        }

        // Less than comparision
        if(num1 < num2){
           System.out.println("Kumar is right");
        }else{
            System.out.println("Kumar is wrong");
        }

        // num1 and num2 is equal or not

        if(num1 == num2){
           System.out.println("num1 and num2 is equal");
        }else{
            System.out.println("num1 and num2 is not equal");
        }


    }
}