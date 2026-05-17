package com.example.demo;
//
public class AgeResponse {
    private int days;
    private int months;
    private int years;

    public AgeResponse(int days, int months, int years) {
        this.days = days;
        this.months = months;
        this.years = years;
    }

    public int getDays() { return days; }
    public int getMonths() { return months; }
    public int getYears() { return years; }
}
