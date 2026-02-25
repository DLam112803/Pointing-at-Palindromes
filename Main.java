/* Name: David Lam
# Date: 10/23/2024
# Class: CSC 1120
# Pledge: I have neither given nor received unauthorized aid on this program.
# Description: This program is composed of 3 classes, the Main, Passenger,
and FlightSchedule. The Main class runs everything, initializing instances
of the other classes and calling their methods. The Passenger class is used to
contain code/methods for checking if there is a palindrome from the inputted
password & set up the final display of the user's answers once all questions
have been asked. The FlightSchedule class is used to set up the methods to track
flights and book flights/change the booking.
# Input: The User will initially be prompted with questions and have to input either Strings or ints to answer them.
Following this the user will input numbers corresponding to what they want to do according to the menu. The
user might be further prompted to input additional numerical values or strings depending on what the choice was.
# Output: The program will output the answers the user inputted to the 4 beginning questions, show whether the
password was a palindrome or not, the flight schedule, choices the user can choose from, and the user's booked flight.
*/
//imports the scanner so we can later create a scanner object to be used
import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        //Sets up the choice variable to be used for checking the user's input, scanner object to record the inputs,
        //and boolean variable to check to be used for while loop related to pin
        int choice = 0;
        Scanner scanner = new Scanner(System.in);
        boolean pinB = false;
        //creates a Passenger object that will use the user's answers
        Passenger passenger = new Passenger();

        //Prints out statements/questions so that it can record the user's answer
        System.out.println("Welcome to Bruins-Airline Inc.");

        System.out.println("Please enter the account name.");
        passenger.setAccountName(scanner.nextLine());

        System.out.println("Please enter the user's birthday.");
        passenger.setBirthday(scanner.nextLine());

        System.out.println("Please enter the account password.");
        passenger.setAccountPassword(scanner.nextLine());

        //repeats till the user inputs a 4 digit pin
        while(!pinB)
        {
            System.out.println("Please enter a 4-digit account pin.");
            pinB = passenger.setPin(scanner.nextInt());
        }

        //creates a FlightSchedule object to be used in a little bit

        FlightSchedule flights = new FlightSchedule();

        //displays/shows all the user's input & whether the password was a palindrome or not
        passenger.display();

        //spacing so it is easier for the user to read and displays the flight schedule for the user
        System.out.println("\n------------------------------------------------------\n");
        flights.displayFlightSchedule();

        //sets up a while loop that will continue indefinitely unless the user makes the choice to stop
        while(choice != 5)
        {
            //prints out all the options from the menu and saves the user's choice
            System.out.println("MENU");
            System.out.println("1. View available flights");
            System.out.println("2. Book a ticket");
            System.out.println("3. View your ticket");
            System.out.println("4. Change your password");
            System.out.println("5. Quit");
            choice = scanner.nextInt();

            //checks the user's choice to see which if/ifelse/else block of code to run
            if (choice == 1)
            {
                //displays the flight schedule for the user
                System.out.println("Option " +  choice + " chosen.");
                flights.displayFlightSchedule();
            }
            else if (choice == 2)
            {
                //shows flight schedule then saves the user's chosen booked flight
                System.out.println("Option " +  choice + " chosen.");
                System.out.println("Which flight would you like to book?");
                flights.displayFlightSchedule();
                int flightChoice = scanner.nextInt();
                flights.bookFlight(flightChoice);
            }
            else if (choice == 3)
            {
                //shows what flight the user has booked
                System.out.println("Option " +  choice + " chosen.");
                flights.displayBookedFlight();
            }
            else if (choice == 4)
            {
                //swaps the current password of the user to something else of their choice
                System.out.println("Option " +  choice + " chosen.");
                System.out.println("What would you like to change your password to?");
                String newPassword = scanner.next();

                passenger.setAccountPassword(newPassword);
                System.out.println("Your new password is: " + passenger.getAccountPassword());
            }
            else if (choice == 5)
            {
                //stops the while loop
                System.out.println("Option " +  choice + " chosen.");
                System.out.println("Now Exiting from Menu");
            }
            else
            {
                //if all other choices were not made of if an invalid choice is made then tells the user it did not work
                //they should again
                System.out.println("Invalid choice. Please try again.");
            }

            //prints out a line for spacing and better readability
            System.out.println("\n------------------------------------------------------\n");
        }
    }
}