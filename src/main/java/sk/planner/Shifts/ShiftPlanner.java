package sk.planner.Shifts;

import sk.planner.Employees.Employee;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.*;

public class ShiftPlanner {

    private final List<Employee> fullTimers;
    private final List<Employee> brigadnici;

    public ShiftPlanner(List<Employee> fullTimers, List<Employee> brigadnici) {
        this.fullTimers = fullTimers;
        this.brigadnici = brigadnici;
    }

    public List<ShiftDay> generateWeek(LocalDate monday) {

        // Reset počítadla odpracovaných dní na nový týždeň
        fullTimers.forEach(Employee::resetWorkDays);

        WeekType weekType = WeekType.fromDate(monday);
        Employee brigadnikNaTentoTyzden = (weekType == WeekType.FIRST)
                ? brigadnici.get(0)
                : brigadnici.get(1);

        List<ShiftDay> schedule = new ArrayList<>();

        for (int i = 0; i < 6; i++) { // Pondelok - Sobota
            LocalDate date = monday.plusDays(i);
            ShiftDay day = new ShiftDay(date);

            DayOfWeek dow = date.getDayOfWeek();
            boolean jeSobota = dow == DayOfWeek.SATURDAY;

            // vyber dostupných
            List<Employee> available = new ArrayList<>();
            for (Employee e : fullTimers) {
                if (e.isAvailableOn(date) && e.canWorkMore()) {
                    available.add(e);
                }
            }

            if (available.size() < 2) {
                schedule.add(day);
                continue;
            }

            // Sobota -> Martin MUSÍ byť
            if (jeSobota) {
                Employee martin = available.stream().filter(Employee::isMartin).findFirst().orElse(null);
                if (martin != null) {
                    available.remove(martin);
                    Employee druhy = available.stream()
                            .min(Comparator.comparingInt(Employee::getDaysWorked))
                            .orElse(null);

                    if (druhy != null) {
                        day.addFullTimer(martin);
                        day.addFullTimer(druhy);
                        martin.incrementWorkDay();
                        druhy.incrementWorkDay();
                    }
                }
            } else {
                // Normálne dni -> vyber 2 najmenej vyťažených
                available.sort(Comparator.comparingInt(Employee::getDaysWorked));
                Employee e1 = available.get(0);
                Employee e2 = available.get(1);

                day.addFullTimer(e1);
                day.addFullTimer(e2);

                e1.incrementWorkDay();
                e2.incrementWorkDay();
            }

            // Ak je piatok alebo sobota, pridaj brigádnika
            if (dow == DayOfWeek.FRIDAY || dow == DayOfWeek.SATURDAY) {
                day.setBrigadnik(brigadnikNaTentoTyzden);
            }

            schedule.add(day);
        }

        return schedule;
    }
}