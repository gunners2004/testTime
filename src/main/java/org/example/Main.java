package org.example;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.temporal.ChronoUnit;

public class Main {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();
        System.out.println(now);

        LocalDate today = now.toLocalDate();

        LocalDate twoWeeksLater = LocalDate.now().plusWeeks(2);
        System.out.println(twoWeeksLater);

        LocalDate futureDate = LocalDate.of(2026, Month.JANUARY, 1);

        if (today.isBefore(futureDate)) {
            System.out.println("Current date (" + today + ") Before" + futureDate);
        } else {
            System.out.println("Current date (" + today + ") After " + futureDate);
        }
        LocalDate date1 = LocalDate.of(2024, 7, 1);
        LocalDate date2 = LocalDate.of(2024, 10, 20);
        long daysBetween = ChronoUnit.DAYS.between(date1, date2);
        System.out.println("Days between " + date1 + " and " + date2 + ": " + daysBetween);

        Animal myCat = new Animal("Tom", LocalDate.of(2016, 5, 3));


        System.out.println("Animal: " + myCat.name());
        System.out.println("Birth Date " + myCat.birthDate());


        LocalDate birthdayThisYear = myCat.birthDate().withYear(today.getYear());

        LocalDate nextBirthday;

        if (birthdayThisYear.isBefore(today) || birthdayThisYear.isEqual(today)) {
            nextBirthday = birthdayThisYear.plusYears(1);
        } else {
            nextBirthday = birthdayThisYear;
        }
        long daysUntilBirthday = ChronoUnit.DAYS.between(today, nextBirthday);

        System.out.println("Next Birth Day: " + nextBirthday);
        System.out.println("Day to next " + daysUntilBirthday + " 🎂");
    }
 }
