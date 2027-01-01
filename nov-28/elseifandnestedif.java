import java.util.Scanner;

class elseifandnestedif{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int score = sc.nextInt();
        System.out.print("Is KFC available: ");
        boolean kfc = sc.nextBoolean();
        System.out.print("Is Chicken available: ");
        boolean chicken = sc.nextBoolean();
        System.out.print("Is Pepsi available: ");
        boolean pepsi = sc.nextBoolean();
        
        // else if statement
        if(score > 35 && score < 60){
            System.out.println("Video Game");
        }else if(score > 60 && score < 90){
            System.out.println("Iphone");
        }else if(score > 90){
            System.out.println  ("Mac Book");
        }else{
            System.out.println("Nothing");
        }   

        
        //nested if statements

        if(kfc == true){
            if(chicken == true){
                System.out.println("Eat");
                if(pepsi == true){
                    System.out.print(" and Drink");
                }
            }else{
                System.out.println("Don't Eat");
            }
        }

       
    }
}