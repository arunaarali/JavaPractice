package javapractice2026.day9;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/*
15. Write a Java program to print current date and time in the specified format.

Sample Output:

Current Date and Time :
June 19, 2017
3:13 pm
N.B. : The current date and time will change according to your system date and time.
 */
public class CurrentDateTime {

    public static void main(String[] args){

        // Get the current date and time from the system clock
        LocalDateTime now = LocalDateTime.now();

        // Define the formatters for date and time
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH);

        // Format the date and time (converting AM/PM to lowercase to match "pm")
        String formattedDate = now.format(dateFormatter);
        String formattedTime = now.format(timeFormatter).toLowerCase();

        // Print the output
        System.out.println("Current Date and Time :");
        System.out.println(formattedDate);
        System.out.println(formattedTime);
    }

}
