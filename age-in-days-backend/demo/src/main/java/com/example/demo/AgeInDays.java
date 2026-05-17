package com.example.demo;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class AgeInDays {
  public static int dateToDays(int day, int month, int year){
    int days = year*365;
    int[] daysInMonths = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    for (int i = 0; i < month - 1; i++){
      days += daysInMonths[i];
    }
    days += day;
    return days;
  }
//calculate the number of days, months and years
  public static int ageInDays(int day, int month, int year) {
    LocalDate today = LocalDate.now();
    int todayDays = dateToDays(today.getDayOfMonth(), today.getMonthValue(), today.getYear());
    int birthInDays = dateToDays(day, month, year);
    return todayDays - birthInDays;
  }

  public static int ageInMonths(int day, int month, int year) {
    LocalDate birth = LocalDate.of(year, month, day);
    LocalDate today = LocalDate.now();
    return (int) ChronoUnit.MONTHS.between(birth, today);
  }

  public static int ageInYears(int day, int month, int year) {
    LocalDate birth = LocalDate.of(year, month, day);
    LocalDate today = LocalDate.now();
    return (int) ChronoUnit.YEARS.between(birth, today);
  }
}
