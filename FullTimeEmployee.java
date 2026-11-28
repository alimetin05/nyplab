public class FullTimeEmployee extends Employee {
    private double baseSalary;
    private double bonus;

    public FullTimeEmployee(long employeeNo, String fullName,
                            int[] performanceScores,
                            double baseSalary, double bonus) {
        super(employeeNo, fullName, performanceScores);
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + bonus;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Çalışan Türü: Tam Zamanlı");
        System.out.printf("Temel Maaş: %.2f%n", baseSalary);
        System.out.printf("Bonus: %.2f%n", bonus);
        System.out.printf("Toplam Maaş: %.2f%n", calculateSalary());
    }
}
