import java.util.Scanner;

public class datatypes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Whole numbers
        System.out.print("Enter a byte (-128 to 127): ");
        byte b = sc.nextByte();

        System.out.print("Enter a short: ");
        short s = sc.nextShort();

        System.out.print("Enter an int: ");
        int i = sc.nextInt();

        System.out.print("Enter a long: ");
        long l = sc.nextLong();

        // 2. Decimal numbers
        System.out.print("Enter a float: ");
        float f = sc.nextFloat();

        System.out.print("Enter a double: ");
        double d = sc.nextDouble();

        // 3. Boolean
        System.out.print("Enter a boolean (true/false): ");
        boolean bool = sc.nextBoolean();

        // 4. Character (reads a word and grabs the 1st letter) use only single quotes
        System.out.print("Enter a char: ");
        char c = sc.next().charAt(0); // 0 is position 

        // 5. String (single word) multiple characters = String 
        System.out.print("Enter a single word: ");
        String word = sc.next();

        // IMPORTANT: Consume the leftover newline character before using nextLine()
        sc.nextLine(); 

        // char store single charaters string multiple charactars 
        // next get one waord stop at space nextlinew get all the lines

        // 6. String (entire sentence/line)
        System.out.print("Enter a full sentence: ");
        String line = sc.nextLine();

        // Print results
        System.out.println("\n--- You Entered ---");
        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("boolean: " + bool);
        System.out.println("char: " + c);
        System.out.println("word: " + word);
        System.out.println("line: " + line);

        sc.close();
    }
}
