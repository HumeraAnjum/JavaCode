package org.java;

import java.time.*;
public class LocalDateDemo {
    public static void main(String[] args){
        //we cannot create an object of LocalDate. we cannot create a constructor as well
        //we can use the now static method to get date(year, month, week, day)
        LocalDate date = LocalDate.now();
        int dayOfMonth = date.getDayOfMonth();
        int dayofYear = date.getDayOfYear();
        Month month = date.getMonth();
        Year year = Year.of(date.getYear());
        DayOfWeek dayOfWeek = date.getDayOfWeek();
        System.out.println("Current date: " + date);
        System.out.println("The day of year is : " + dayofYear);
        System.out.println("The day of month is : " + dayOfMonth);
        System.out.println("The day of week is : "+ dayOfWeek);
        System.out.println("Month: " + month);
        System.out.println("Year: " + year);

        LocalTime time = LocalTime.now();
        System.out.println("Current time: " + time);
        int hour = time.getHour();
        System.out.println("Hour of the day is : " + hour);
        int minute = time.getMinute();
        int nanoSec = time.getNano();
        int second = time.getSecond();
        System.out.println("Time in hour, minutes, seconds and nanoseconds : "+ hour + ":" +  minute + ":" + second + ":" + nanoSec);
    }

}
