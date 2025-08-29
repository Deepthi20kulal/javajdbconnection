package org.example.controller;

public class Holiday {
    String HolidayName;
    String HolidayDate;

    public String getHolidayName() {
        return HolidayName;
    }

    public void setHolidayName(String holidayName) {
        HolidayName = holidayName;
    }
    public Holiday(){

    }

    public void display(){
        System.out.println("Holiday Name "+HolidayName );
        System.out.println("Holiday Date "+HolidayDate );
    }

    public String getHolidayDate() {
        return HolidayDate;
    }

    public void setHolidayDate(String holidayDate) {
        HolidayDate = holidayDate;
    }

    public Holiday(String holidayName, String holidayDate) {
        this.HolidayName = holidayName;
        this.HolidayDate = holidayDate;
    }
}
