package com.pluralsight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TheaterReservations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Please enter your name: "); // Raymond Maroun
        String fullname = scanner.nextLine().trim();

        int firstNamePosition = fullname.indexOf(" ");
        String firstName = fullname.substring(0,firstNamePosition);
        String lastName = fullname.substring(firstNamePosition + 1);

        System.out.printf("What date will you be coming (MM/dd/yyyy): ");
        String inputDate = scanner.nextLine().trim();

        DateTimeFormatter reservationDateFormat = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate date = LocalDate.parse(inputDate, reservationDateFormat);

        System.out.printf("How many tickets would you like? ");
        int numberOfTickets = scanner.nextInt();
        String ticketNum =(numberOfTickets <= 1) ? " ticket" : " tickets";

        System.out.println(numberOfTickets + ticketNum + " reserved for " + date + " under " + lastName + ", " + firstName);





    }
}
