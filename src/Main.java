import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int age = 0;
        String trash = "";

        System.out.print("Please enter your age: ");
        if (in.hasNextInt()) {
            age = in.nextInt();
            in.nextLine(); // clear input buffer

            if (age >= 21)
            {
                System.out.println("You get a wrist band!");
            }

        }
        else
        {
            trash = in.nextLine();
            System.out.println("Error: Invalid age input: " + trash);
            System.out.println("Exiting... Run the program again");
            System.exit(0);
        }
    }
}