import java.util.Scanner;

class revision{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        // System.out.print("What is the score in the game: ");
        // int score = sc.nextInt();

        // //Score Evaluation using if-else-if ladder

        // if(score < 50){
        //     System.out.println("You need to improve");
        // }else if(score >= 50 && score <= 70){
        //     System.out.println("Good Job");
        // }else if(score >= 70){
        //     System.out.println("Excellent Performance");
        // }else{
        //     System.out.println("Invalid Score");
        // }

        // System.out.print("Tamil Score: ");
        // int tamil = sc.nextInt();
        // System.out.print("English Score: ");
        // int english = sc.nextInt();
        // System.out.print("Maths Score: ");
        // int maths = sc.nextInt();
        // System.out.print("Science Score: ");
        // int science = sc.nextInt();
        // System.out.print("Social Score: ");
        // int social = sc.nextInt();

        // int Average = (tamil + english + maths + science + social) / 5;

        // //Nested if statements Exam averages
        
        //     if(Average > 35){
        //         System.out.println("Good to go" + " Average: " + Average);
        //     }else{
        //         System.out.println("Additional classes are required"+ " Average: " + Average);
        //     }

        // System.out.println("What is the color of Traffice Light : ");
        // String input = sc.nextLine();
        // // Statements of traffic light using if-else-if ladder

        // if(input.equals("Red")){
        //     System.out.println("Stop"); 
        // }else if(input.equals("Yellow")){
        //     System.out.println("Get Ready");
        // }else if(input.equals("Green")){
        //     System.out.println("Go");
        // }else{
        //     System.out.println("Invalid Color");
        // }
       
       // Statements of salary and age for loan using if-else-if ladder
        System.out.print("Enter your Salary: ");
        int salary = sc.nextInt();
        System.out.print("Enter your Age: ");
        int age = sc.nextInt();
        
        
      if(salary >= 20000 || age < 25){
        System.out.println("You are eligible for loan");
        System.out.print("Enter loan amount: ");
        int loanAmount = sc.nextInt();

        if(loanAmount <= 50000){
            System.out.println("Loan Approved");
        }else{
            System.out.println("Maximum Loan amount is less then 50000");
        }
      }else{
        System.out.println("You are not eligible for loan");
      }

    }
}