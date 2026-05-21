package B1;

import java.util.Scanner;

public class Main {
    public static Staff[] staffs = new Staff[50];
    public static int currentIndex = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("\n===== HE THONG QUAN LY NHAN SU EDUCAREER =====");
            System.out.println("1. Them moi nhan su");
            System.out.println("2. Hien thi danh sach va luong thuc nhan");
            System.out.println("3. Cap nhat thong tin theo id");
            System.out.println("4. Xoa nhan su theo id");
            System.out.println("5. Thoat");
            System.out.println("Lua chon cua ban: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addStaff(scanner);
                    break;
                case 2:
                    displayStaff();
                    break;
                case 3:
                    updateStaff(scanner);
                    break;
                case 4:
                    deleteStaff(scanner);
                    break;
                case 5:
                    System.exit(0);
                    break;
                default:
                    System.err.println("Lua chon khong hop le. Vui long chon lai!");
                    break;
            }
        } while (true);
    }

    public static void addStaff(Scanner scanner) {
        if (currentIndex >= staffs.length) {
            System.err.println("Danh sach da day!");
            return;
        }

        System.out.println("\n--- CHON LOAI NHAN SU ---");
        System.out.println("1. Giang vien (Lecturer)");
        System.out.println("2. Nhan vien hanh chinh (AdminStaff)");
        System.out.println("0. Huy va quay lai menu chinh");
        System.out.println("Lua chon: ");
        int type;

        try {
            type = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.err.println("Loi: Vui long nhap so nguyen");
            return;
        }

        switch (type) {
            case 0:
                System.out.print("=> Da huy viec them moi nhan su.");
                return;
            case 1:
            case 2:
                break;
            default:
                System.err.println("Lua chon khong hop le. Vui long chon lai!");
                return;
        }

        System.out.print("Nhap ID: ");
        String id = scanner.nextLine();
        System.out.print("Nhap ten: ");
        String ten = scanner.nextLine();
        System.out.print("Nhap luong co ban: ");
        double baseSalary = Double.parseDouble(scanner.nextLine());

        switch (type) {
            case 1:
                System.out.print("Nhap so gio day: ");
                int hours = Integer.parseInt(scanner.nextLine());
                staffs[currentIndex] = new Lecturer(id, ten, baseSalary, hours);
                System.out.println("=> Da them Giang vien thanh cong");
                break;
            case 2:
                System.out.print("Nhap tien thuong: ");
                double bonus = Double.parseDouble(scanner.nextLine());
                staffs[currentIndex] = new AdminStaff(id, ten, baseSalary, bonus);
                System.out.println("=> Da them Nhan vien hanh chinh thanh cong");
                break;
        }
        currentIndex++;
    }

    public static void displayStaff() {
        if (currentIndex == 0) {
            System.out.println("Danh sach trong!");
            return;
        }

        System.out.println("\n--- DANH SACH NHAN SU ---");
        for (int i = 0; i < currentIndex; i++) {
            Staff nv = staffs[i];
            System.out.println("\nNhan su thu " + (i + 1) + ":");
            System.out.println("ID: " + nv.getId());
            System.out.println("Ten: " + nv.getName());
            System.out.println("Luong co ban: " + nv.getBaseSalary());

            double luongThucNhan = nv.calculateTotalSalary();

            System.out.printf("=> LUONG THUC NHAN: %.2f\n", luongThucNhan);
            System.out.println("-------------------------------------------------");
        }
    }

    public static int getIndexById(String id) {
        for (int i = 0; i < currentIndex; i++) {
            if (staffs[i].getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }

    public static void updateStaff(Scanner scanner) {
        System.out.println("Nhap vao ma nhan vien can cap nhat:");
        String staffId = scanner.nextLine();
        int indexUpdate = getIndexById(staffId);
        if (indexUpdate != -1) {
            //tien hanh cap nhat
            boolean isNotExit = true;
            do {
                System.out.println("Ban muon cap nhat thong tin gi?");
                System.out.println("1. Ten");
                System.out.println("2. Luong co ban");
                if (staffs[indexUpdate] instanceof Lecturer) {
                    System.out.println("3. Cap nhat so gio day (Giang vien)");
                } else if (staffs[indexUpdate] instanceof AdminStaff) {
                    System.out.println("3. Cap nhat tien thuong (Nhan vien hanh chinh)");
                }
                System.out.println("4. Thoat");
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        System.out.println("Nhap ten moi:");
                        String newName = scanner.nextLine();
                        staffs[indexUpdate].setName(newName);
                        System.out.println("=> Da cap nhat ten thanh cong!");
                        break;
                    case 2:
                        System.out.println("Nhap luong co ban moi:");
                        double newBaseSalary = Double.parseDouble(scanner.nextLine());
                        staffs[indexUpdate].setBaseSalary(newBaseSalary);
                        System.out.println("=> Da cap nhat luong co ban thanh cong!");
                        break;
                    case 3:
                        if (staffs[indexUpdate] instanceof Lecturer) {
                            Lecturer gv = (Lecturer) staffs[indexUpdate];
                            System.out.println("Nhap so gio day moi:");
                            int newHours = Integer.parseInt(scanner.nextLine());
                            gv.setTeachingHours(newHours);
                            System.out.println("=> Da cap nhat so gio day thanh cong!");
                        } else if (staffs[indexUpdate] instanceof AdminStaff) {
                            AdminStaff hc = (AdminStaff) staffs[indexUpdate];
                            System.out.println("Nhap tien thuong moi:");
                            double newBonus = Double.parseDouble(scanner.nextLine());
                            hc.setBonus(newBonus);
                            System.out.println("=> Da cap nhat tien thuong thanh cong!");
                        }
                        break;
                    case 4:
                        isNotExit = false;
                        break;
                    default:
                        System.err.println("Lua chon khong hop le. Vui long chon lai!");
                        break;
                }
            } while (!isNotExit);
        } else {
            System.err.println("Khong tim thay nhan vien co ID: " + staffId);
        }
    }

    public static void deleteStaff(Scanner scanner) {
        System.out.println("Nhap vao ma nhan vien can xoa: ");
        String staffId = scanner.nextLine();
        int indexDelete = getIndexById(staffId);

        if (indexDelete == -1) {
            System.err.println("Ma nhan vien khong ton tai");
            return;
        }

        for (int i = indexDelete; i < currentIndex - 1; i++) {
            staffs[i] = staffs[i + 1];
        }
        staffs[currentIndex - 1] = null;
        currentIndex--;
        System.out.println("=> Da xoa nhan vien co ID: " + staffId);
    }
}