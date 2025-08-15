package sk.planner;
import sk.planner.Employees.Employee;
import sk.planner.Shifts.ShiftDay;
import sk.planner.Shifts.ShiftPlanner;

import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Full-time zamestnanci
        Employee sima = new Employee("Sima", false);
        Employee janko = new Employee("Kika", false);
        Employee martin = new Employee("Martin", true);

        List<Employee> fullTimers = List.of(sima, janko, martin);

        // Brigádnici
        Employee brig1 = new Employee("Mata", false);
        Employee brig2 = new Employee("Veronika", false);

        List<Employee> brigadnici = List.of(brig1, brig2);

        ShiftPlanner planner = new ShiftPlanner(fullTimers, brigadnici);

        Scanner sc = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        while (true) {
            System.out.println("\n===== Rozpis co chces urobit: =====");
            System.out.println("1) Pridať voľno zamestnancovi");
            System.out.println("2) Vygenerovať rozpis na týždeň");
            System.out.println("3) Koniec");
            System.out.print("Vyber: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(" Neplatná voľba. Zadaj číslo 1-3.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Meno zamestnanca: ");
                    String meno = sc.nextLine().trim();

                    Employee target = fullTimers.stream()
                            .filter(e -> e.getName().equalsIgnoreCase(meno))
                            .findFirst()
                            .orElse(null);

                    if (target == null) {
                        System.out.println(" Zamestnanec nenájdený!");
                        break;
                    }

                    System.out.print("Zadaj dátum voľna (YYYY-MM-DD): ");
                    try {
                        LocalDate date = parseDateSafe(sc.nextLine().trim(), formatter);
                        if (date != null) {
                            target.addUnavailableDate(date);
                            System.out.println(" Voľno pridané pre " + meno + " na " + date);
                        }
                    } catch (DateTimeParseException e) {
                        System.out.println(" Neplatný formát dátumu. Použi napríklad: 2025-09-01");
                    }
                    break;

                case 2:
                    System.out.print("Zadaj pondelok týždňa (YYYY-MM-DD): ");
                    try {
                        LocalDate monday = parseDateSafe(sc.nextLine().trim(), formatter);
                        if (monday != null) {
                            List<ShiftDay> schedule = planner.generateWeek(monday);
                            System.out.println("\n=== ROZPIS ===");
                            schedule.forEach(System.out::println);
                        }
                    } catch (DateTimeParseException e) {
                        System.out.println(" Neplatný formát dátumu. Použi napríklad: 2025-09-01");
                    }
                    break;

                case 3:
                    System.out.println(" Koniec programu...");
                    return;

                default:
                    System.out.println(" Neplatná voľba. Zadaj číslo 1-3.");
            }
        }
    }

    private static LocalDate parseDateSafe(String input, DateTimeFormatter formatter) {
        String[] parts = input.split("-");
        if (parts.length == 3) {
            try {
                parts[1] = String.format("%02d", Integer.parseInt(parts[1]));
                parts[2] = String.format("%02d", Integer.parseInt(parts[2]));
                input = String.join("-", parts);
            } catch (NumberFormatException e) {
                return null;
            }
        }
        return LocalDate.parse(input, formatter);
    }
}