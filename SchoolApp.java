public class SchoolApp {
    public static void main(String[] args) {
        Teacher t = new Teacher(1, "Rajib", 30000, "Math", 10000);
        System.out.println("Teacher Annual Salary: " + t.calculateAnnualSalary());
        Staff s = new Staff(2, "Gagan", 0, 5, 2000);
        System.out.println("Staff Salary: " + s.calculateSalary());
        System.out.println("College Name: " + Person.collegeName);
    }
}