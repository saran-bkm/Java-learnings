import java.util.Scanner;

class ternaryoperator{

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Salary: ");
        int salary = sc.nextInt();
        System.out.print("Enter your Age: ");
        int age = sc.nextInt();

        // Ternary Operator for Loan Eligibility Check formar -> variable (Conditions) ? true : false
        String result = (salary >= 25000 && age >= 21) ? "Eligible for Loan" : "Not Eligible for Loan";
        System.out.println("Output: " + result);

        System.out.print("Enter number one: ");
        int num1 = sc.nextInt();
        System.out.print("Enter number two: ");
        int num2 = sc.nextInt();

        String Result = (num1 > num2) ? "Number one is greater" : "Number two is greater";
        System.out.println("Output: " + Result);

    }

}