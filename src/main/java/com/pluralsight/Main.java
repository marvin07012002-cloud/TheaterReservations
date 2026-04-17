package com.pluralsight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter your name: ");
        String fullName = scanner.nextLine();

        System.out.println("What day you will be coming? (MM/dd/yyyy): ");
        String dateInput = scanner.nextLine();

        System.out.println("How many tickets would you like? ");
        int tickets = Integer.parseInt(scanner.nextLine());

        String[] nameParts = fullName.trim().split("");

        String first = nameParts[0];
        String last = nameParts[1];

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate date = LocalDate.parse(dateInput,formatter);

        String ticketsNumber;

        if (tickets == 1){

            ticketsNumber = "ticket";
        }else
        {
            ticketsNumber = "tickets";
        }


        System.out.println(tickets + " " + ticketsNumber + "reserved for " + date + " under " + last + "," + first);









    }
}