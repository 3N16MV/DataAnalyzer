//Programmer: Alexis Lariviere
//ID:900647089
//Module: 2 Problem 1
//Date: 07/02/2026
//Email Address: t.lariviere7089.nu.edu
//Class: CSC262
//Description: This program is a data analyzer that reads a set of floating-point numbers from user input, calculates the average, the smallest and largest value, the range between the smallest and largest value, and displays the results.

import java.util.Scanner; //Importing the Scanner class to read user input.

public class DataAnalyzer { //Serves as the starting point for the program. Class and file name must match.
    public static void main(String[] args) { //Main method tells the computer where to start executing the program.
        // Create a Scanner object to read user input. Clear user-friendly instructions for the user to enter a set of floating-point numbers separated by commas. The program will read the input, split it into individual numbers, and calculate the average, smallest and largest value, and the range between the smallest and largest value. Finally, it will display the results to the user.
        Scanner scanner = new Scanner(System.in); 
        System.out.println("Please enter numbers separated by a comma: "); //Prompt the user to enter a set of floating-point numbers separated by commas.
        System.out.println("Example: 10.5, 20.3, 15.2, 30.1"); //Provides an example of how the user should format their input.
        System.out.println("When you have finished entering your numbers, press q to submit."); //Instructs the user to press "q" to submit their input when they have finished entering their numbers.
        System.out.println("Enter numbers here: "); //Prompt the user to enter their numbers.

        String input = scanner.nextLine(); //Read the user input as a single line of text.

        String[] tokens = input.split(","); //Split the input by commas.
        
        double sum = 0; //Initialize a variable to hold the sum of the numbers.
        int count = 0; //Initialize a variable to hold the count of valid numbers entered.
        double min = Double.MAX_VALUE; //Initialize a variable to hold the smallest value, starting with the maximum possible double value.
        double max = Double.MIN_VALUE; //Initialize a variable to hold the largest value, starting with the minimum possible double value.
        
        for (String token : tokens) { //Iterate through each token in the array of strings obtained from splitting the input.

            String trimmedToken = token.trim(); //Trim the whitespace from the user input, (e.g. " 10.5 " becomes "10.5").

            if(trimmedToken.equalsIgnoreCase("q")) { //Check if the user entered "q" or "Q" to quit the input process. Letter case is ignored to allow for flexibility in user input.
                break; //Exit the loop if "q" or "Q" is entered.
            }

            //Convert user input into a floating-point number and handle any potential errors that may arise during the conversion process. If the input is not a valid number, an error message will be displayed to the user, and the program will continue to process the remaining inputs.
            try {
                double number = Double.parseDouble(trimmedToken); //Trim the whitespace from the input string and parse it as a double. 
                sum += number; //Add the parsed number to the sum.
                count++; //Increment the count of valid numbers entered.
                if (number < min) { //Update the smallest value if the current number is smaller than the current minimum.
                    min = number; //Update the minimum value to the current number.
                }
                if (number > max) { //Update the largest value if the current number is larger than the current maximum.
                    max = number; //Update the maximum value to the current number.
                }
            } catch (NumberFormatException e) { //Catch any NumberFormatException that may occur if the input is not a valid number.
                System.out.println("Invalid input: " + token); //Display an error message indicating that the input is invalid and continue processing the remaining inputs.
            }
        }

        System.out.println(); //Print a blank line for better readability of the output.
        if (count > 0) { //Check if any valid numbers were entered.
            double average = sum / count; //Calculate the average of the valid numbers entered.
            double range = max - min; //Calculate the range between the smallest and largest value.
            System.out.println("Average: " + average); //Display the calculated average to the user.
            System.out.println("Smallest value: " + min); //Display the smallest value to the user.
            System.out.println("Largest value: " + max); //Display the largest value to the user.
            System.out.println("Range: " + range); //Display the calculated range to the user.
        } else { //If no valid numbers were entered, display a message indicating that no valid numbers were provided.
            System.out.println("No valid numbers were entered."); //Display a message indicating that no valid numbers were entered.
        } //End of if-else statement.

        scanner.close(); //Close the Scanner object to prevent resource leaks.

    } //End of main method.
} //End of DataAnalyzer class.
