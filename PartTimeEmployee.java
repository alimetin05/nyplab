public class PartTimeEmployee extends Employee {
    private int workedHours;
    private double hourlyRate;

    public PartTimeEmployee(long employeeNo, String fullName,
                            int[] performanceScores,
                            int workedHours, double hourlyRate) {
        super(employeeNo, fullName, performanceScores);
        this.workedHours = workedHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return workedHours * hourlyRate;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Çalışan Türü: Yarı Zamanlı");
        System.out.println("Çalışılan Saat: " + workedHours);
        System.out.printf("Saatlik Ücret: %.2f%n", hourlyRate);
        System.out.printf("Toplam Maaş: %.2f%n", calculateSalary());
    }
}
