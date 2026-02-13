/*
A program that asks the user to enter their birth month (integer 1 – 12 inclusive). If the user enters a value in range, the program echoes the input ("Your birth month is: N") If the value is not in the range it outputs an error msg ("You entered an incorrect month value: N").  Here N should be the value they entered.
Test runs: (insert the output widow copies here for the test runs)
- valid input in range 1 - 12

- invalid input out of range


 */


import java.util.Scanner;


public class BirthMonth {

    public static void main(String[] args) {
        String trash;
        Scanner input = new Scanner(System.in);
        System.out.print("\nEnter your birth month (1-12): ");


        if (input.hasNextInt()) {
            int Month = input.nextInt();
            input.nextLine();

            if (Month < 1 || Month > 12){
                System.out.println("incorrect month entered must be between 1 and 12 you did:" + Month);
            } else
                System.out.println("Your birth month is: " + Month);

        } else {
            trash = input.nextLine();
            input.nextLine();
            System.out.println("Incorrect month entered must be an integer you did: " + trash);
            System.exit(0);

        }

    }
}
