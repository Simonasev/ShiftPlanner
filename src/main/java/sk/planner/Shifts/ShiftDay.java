package sk.planner.Shifts;

import sk.planner.Employees.Employee;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ShiftDay {
    private final LocalDate date;
    private final List<Employee> fullTimers = new ArrayList<>();
    private Employee brigadnik; // iba ak je piatok/sobota

    public ShiftDay(LocalDate date) {
        this.date = date;
    }

    public void addFullTimer(Employee e) {
        fullTimers.add(e);
    }

    public void setBrigadnik(Employee brigadnik) {
        this.brigadnik = brigadnik;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(date.getDayOfWeek() + " " + date + ": ");
        if (fullTimers.isEmpty()) {
            sb.append("⚠️ Nedostatok ľudí!");
        } else {
            sb.append("Fulltime -> ");
            for (Employee e : fullTimers) {
                sb.append(e.getName()).append(" ");
            }
        }
        if (brigadnik != null) {
            sb.append("| Brigádnik -> ").append(brigadnik.getName());
        }
        return sb.toString();
    }
}