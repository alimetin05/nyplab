import java.util.ArrayList;
import java.util.Scanner;

public class EmployeeManagement {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n------------- ÇALIŞAN TAKİP SİSTEMİ -------------");
            System.out.println("1 - Tam Zamanlı Çalışan Ekle");
            System.out.println("2 - Yarı Zamanlı Çalışan Ekle");
            System.out.println("3 - Tüm Çalışanları Listele");
            System.out.println("4 - Çalışan Ara");
            System.out.println("5 - En Yüksek Maaşa Sahip Çalışanı Göster");
            System.out.println("6 - Başarılı Çalışanları Listele");
            System.out.println("7 - Toplam Çalışan Sayısını Göster");
            System.out.println("0 - Programdan Çık");
            choice = readInt("\nSeçiminiz: ");

            switch (choice) {
                case 1:
                    addFullTime(employees);
                    break;
                case 2:
                    addPartTime(employees);
                    break;
                case 3:
                    listAll(employees);
                    break;
                case 4:
                    searchEmployee(employees);
                    break;
                case 5:
                    showHighestSalary(employees);
                    break;
                case 6:
                    listSuccessful(employees);
                    break;
                case 7:
                    System.out.println("Toplam çalışan sayısı: " + Employee.getEmployeeCount());
                    break;
                case 0:
                    System.out.println("Program sonlandırıldı.");
                    break;
                default:
                    System.out.println("Geçersiz seçim!");
            }
        } while (choice != 0);
    }

    private static void addFullTime(ArrayList<Employee> employees) {
        long no = readLong("Çalışan numarası: ");
        System.out.print("Ad soyad: ");
        String name = scanner.nextLine();
        int[] scores = readScores();
        double baseSalary = readDouble("Temel maaş: ");
        double bonus = readDouble("Bonus: ");
        employees.add(new FullTimeEmployee(no, name, scores, baseSalary, bonus));
        System.out.println("Tam zamanlı çalışan eklendi.");
    }

    private static void addPartTime(ArrayList<Employee> employees) {
        long no = readLong("Çalışan numarası: ");
        System.out.print("Ad soyad: ");
        String name = scanner.nextLine();
        int[] scores = readScores();
        int hours = readInt("Çalışılan saat: ");
        double rate = readDouble("Saatlik ücret: ");
        employees.add(new PartTimeEmployee(no, name, scores, hours, rate));
        System.out.println("Yarı zamanlı çalışan eklendi.");
    }

    private static void listAll(ArrayList<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println("Kayıtlı çalışan yok.");
            return;
        }
        for (Employee employee : employees) {
            System.out.println("-----------------------------");
            employee.printInfo();
        }
    }

    private static void searchEmployee(ArrayList<Employee> employees) {
        long no = readLong("Aranacak çalışan numarası: ");
        for (Employee employee : employees) {
            if (employee.getEmployeeNo() == no) {
                employee.printInfo();
                return;
            }
        }
        System.out.println("Çalışan bulunamadı.");
    }

    private static void showHighestSalary(ArrayList<Employee> employees) {
        if (employees.isEmpty()) {
            System.out.println("Kayıtlı çalışan yok.");
            return;
        }
        Employee best = employees.get(0);
        for (Employee employee : employees) {
            if (employee.calculateSalary() > best.calculateSalary()) {
                best = employee;
            }
        }
        System.out.println("En yüksek maaşa sahip çalışan:");
        best.printInfo();
    }

    private static void listSuccessful(ArrayList<Employee> employees) {
        boolean found = false;
        for (Employee employee : employees) {
            if (employee.isSuccessful()) {
                System.out.println("-----------------------------");
                employee.printInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Başarılı çalışan bulunamadı.");
        }
    }

    private static int[] readScores() {
        int[] scores = new int[Employee.PERFORMANCE_COUNT];
        for (int i = 0; i < scores.length; i++) {
            int score;
            do {
                score = readInt((i + 1) + ". performans puanı (0-100): ");
                if (score < 0 || score > 100) {
                    System.out.println("Geçersiz puan! 0 ile 100 arasında olmalı.");
                }
            } while (score < 0 || score > 100);
            scores[i] = score;
        }
        return scores;
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Lütfen geçerli bir tam sayı girin.");
            }
        }
    }

    private static long readLong(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Long.parseLong(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Lütfen geçerli bir sayı girin.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Lütfen geçerli bir sayı girin.");
            }
        }
    }
}
