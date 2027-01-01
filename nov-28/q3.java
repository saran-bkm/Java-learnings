import java.util.Scanner;
class q3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
         System.out.print("Income: ");
        int income = sc.nextInt();
         System.out.print("Divisible by: ");
        int divisible = sc.nextInt();
         System.out.print("Is Cricket Player: ");
        boolean Cricket = sc.nextBoolean();
         System.out.print("Is Football Player: ");
        boolean Football = sc.nextBoolean();
         System.out.print("Enter a number: ");
        int input = sc.nextInt();

       

        // 1. Income Eligibility Check (if-else)
        if(income > 7000){
            System.out.println("Eligible for Scholarship");
        }else{
            System.out.println("Not Eligible for Scholarship");
        }


        // 2. Divisibility Check (Modulo Operator + AND Operator)
        if(divisible % 3 == 0 && divisible % 5 == 0){
            System.out.println("This is divisible by " + divisible);
        }else{
            System.out.println("This is not divisible by " + divisible);
        }


        // 3. Multiple Conditions (OR Operator)
        if(Cricket == true || Football == true){
            System.out.println("Play");
        }else{
            System.out.println("Don't Play");
        }


        // 4. Even or Odd Check (Modulo Operator)
        if(input % 2 == 0){
            System.out.println("Even");
        }else{
            System.out.println("Odd");
        }
        
    }
}