package B1;

public class AdminStaff extends Staff implements ICapability {
    private double bonus;

    public AdminStaff(String id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateTotalSalary() {
        return super.getBaseSalary() + bonus;
    }

    @Override
    public void checkPerformance() {
        System.out.println("Danh gia NV hanh chinh: Dua tren hieu suat cong viec van phong");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Thuong: " + bonus + " | Tong luong: " + calculateTotalSalary());
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }
}
