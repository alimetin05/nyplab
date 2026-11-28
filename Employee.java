public class Employee {
    protected long employeeNo;
    protected String fullName;
    protected int[] performanceScores;
    protected static int employeeCount = 0;
    public static final int PERFORMANCE_COUNT = 3;

    public Employee(long employeeNo, String fullName, int[] performanceScores) {
        this.employeeNo = employeeNo;
        this.fullName = fullName;
        this.performanceScores = performanceScores.clone();
        employeeCount++;
    }

    public long getEmployeeNo() {
        return employeeNo;
    }

    public double calculatePerformanceAverage() {
        int sum = 0;
        for (int score : performanceScores) {
            sum += score;
        }
        return (double) sum / performanceScores.length;
    }

    public int getHighestPerformance() {
        int max = performanceScores[0];
        for (int i = 1; i < performanceScores.length; i++) {
            if (performanceScores[i] > max) {
                max = performanceScores[i];
            }
        }
        return max;
    }

    public boolean isSuccessful() {
        return calculatePerformanceAverage() >= 70;
    }

    public boolean isSuccessful(double limit) {
        return calculatePerformanceAverage() >= limit;
    }

    public double calculateSalary() {
        return 0;
    }

    public void printInfo() {
        System.out.println("Çalışan No: " + employeeNo);
        System.out.println("Ad Soyad: " + fullName);
        System.out.print("Performans Puanları: ");
        for (int score : performanceScores) {
            System.out.print(score + " ");
        }
        System.out.println();
        System.out.printf("Performans Ortalaması: %.2f%n", calculatePerformanceAverage());
        System.out.println("Başarı Durumu: " + (isSuccessful() ? "Başarılı" : "Başarısız"));
    }

    public static int getEmployeeCount() {
        return employeeCount;
    }
}
