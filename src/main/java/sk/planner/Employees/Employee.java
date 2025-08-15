package sk.planner.Employees;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Employee {
    private final String name;
    private final boolean isMartin;
    private int daysWorked = 0;
    private final Set<LocalDate> unavailableDates = new HashSet<>();

    public Employee(String name, boolean isMartin) {
        this.name = name;
        this.isMartin = isMartin;
    }

    public String getName() {
        return name;
    }

    public boolean isMartin() {
        return isMartin;
    }

    public int getDaysWorked() {
        return daysWorked;
    }

    public void incrementWorkDay() {
        daysWorked++;
    }

    public void resetWorkDays() {
        daysWorked = 0;
    }

    public boolean canWorkMore() {
        return daysWorked < 5;
    }

    public boolean hasMinimalQuota() {
        return daysWorked >= 4;
    }

    public void addUnavailableDate(LocalDate date) {
        unavailableDates.add(date);
    }

    public boolean isAvailableOn(LocalDate date) {
        return !unavailableDates.contains(date);
    }

    @Override
    public String toString() {
        return name +
                " (odpracované: " + daysWorked + " dní" +
                (unavailableDates.isEmpty() ? "" : ", voľno: " + unavailableDates) +
                ")";
    }
}