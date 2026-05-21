package B1;

public class Lecturer extends Staff implements ICapability {
    private int teachingHours;

    public Lecturer(String id, String name, double baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }

    @Override
    public double calculateTotalSalary() {
        return super.getBaseSalary() + (teachingHours * 200000);// Assuming each teaching hour adds $50 to the salary
    }

    @Override
    public void checkPerformance() {
        System.out.println("Danh gia giang vien: " + (teachingHours > 40 ? "Vuot chi tieu" : "Dat yeu cau"));
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Gio day: " + teachingHours + " | Tong luong: " + calculateTotalSalary());
    }

    public int getTeachingHours() {
        return teachingHours;
    }

    public void setTeachingHours(int teachingHours) {
        this.teachingHours = teachingHours;
    }
}
