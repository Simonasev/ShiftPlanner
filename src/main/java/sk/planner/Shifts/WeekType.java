package sk.planner.Shifts;

public enum WeekType {
    FIRST, SECOND;

    public static WeekType fromDate(java.time.LocalDate monday) {
        // striedame podľa párnosti týždňa
        int weekNumber = monday.getDayOfYear() / 7;
        return (weekNumber % 2 == 0) ? FIRST : SECOND;
    }
}
