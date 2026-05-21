package B3;

import java.util.Scanner;

public class Main {
    public static Drink[] drinks = new Drink[100];
    public static int currentIndex = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("\n======= MENU DO UONG =========");
            System.out.println("1. Them do uong moi");
            System.out.println("2. Hien thi menu");
            System.out.println("3. Ap dung ma giam gia theo IPromotion");
            System.out.println("4. Loai bo mon khoi danh muc");
            System.out.println("5. Tong gia tien TB cua tat ca do uong trong menu");
            System.out.println("6. Thoat");
            System.out.println("Lua chon cua ban: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addDrink(scanner);
                    break;
                case 2:
                    displayMenu();
                    break;
                case 3:
                    applyDiscountToAll(scanner);
                    break;
                case 4:
                    deleteDrink(scanner);
                    break;
                case 5:
                    calculateAveragePrice();
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.err.println("Lua chon khong hop le. Vui long chon lai.");
                    break;
            }
        } while (true);
    }

    public static void addDrink(Scanner scanner) {
        if (currentIndex >= drinks.length) {
            System.err.println("Khong the them do uong moi. Danh sach da day.");
            return;
        }

        System.out.println("1. Coffe | 2. FruitTea | 0. Huy");
        System.out.println("Lua chon loai do uong: ");
        int typeChoice = Integer.parseInt(scanner.nextLine());
        if (typeChoice == 0) {
            return;
        }
        System.out.println("Nhap ma mon (ID): ");
        String id = scanner.nextLine();
        System.out.println("Nhap ten mon: ");
        String name = scanner.nextLine();
        System.out.println("Nhap gia ban: ");
        double price = Double.parseDouble(scanner.nextLine());
        if (typeChoice == 1) {
            drinks[currentIndex++] = new Coffee(id, name, price);
            System.out.println("=> Them Ca Phe thanh cong!");
        } else if (typeChoice == 2) {
            drinks[currentIndex++] = new FruitTea(id, name, price);
            System.out.println("=> Them Tra trai Cay thanh cong!");
        } else {
            System.err.println("Lua chon khong hop le. Vui long chon lai.");
            return;
        }
    }

    public static void displayMenu() {
        if (currentIndex == 0) {
            System.err.println("Menu dang trong!");
            return;
        }
        System.out.println("\n======= DANH MUC DO UONG =========");
        for (int i = 0; i < currentIndex; i++) {
            System.out.printf("[%s] %s - Gia: % ,.0f VND\n", drinks[i].getId(), drinks[i].getName(), drinks[i].getPrice());
            drinks[i].prepare();
            System.out.println("---------------------------------------------");
        }
    }

    public static void applyDiscountToAll(Scanner scanner) {
        if (currentIndex == 0) {
            System.err.println("Menu dang trong!");
            return;
        }
        System.out.println("Nhap phan tram giam gia: ");
        double percent = Double.parseDouble(scanner.nextLine());

        for (int i = 0; i < currentIndex; i++) {
            if (drinks[i] instanceof IPromotion) {
                ((IPromotion) drinks[i]).applyDiscount(percent);
            }
        }
        System.out.println("=> Da ap dung giam gia " + percent + "% cho toan bo Menu!");
    }

    public static void deleteDrink(Scanner scanner) {
        System.out.println("Nhap ma mon can xoa: ");
        String id = scanner.nextLine();
        int indexDelete = -1;

        for (int i = 0; i < currentIndex; i++) {
            if (drinks[i].getId().equals(id)) {
                indexDelete = i;
                break;
            }
        }

        if (indexDelete == -1) {
            System.err.println("Khong tim thay do uong co ma: " + id);
            return;
        }

        for (int i = indexDelete; i < currentIndex - 1; i++) {
            drinks[i] = drinks[i + 1];
        }
        drinks[currentIndex - 1] = null;
        currentIndex--;
        System.out.println("=> Da xoa do uong co ma: " + id);
    }

    public static void calculateAveragePrice() {
        if (currentIndex == 0) {
            System.err.println("Menu dang trong, chua the thong ke!");
            return;
        }

        double totalPrice = 0;
        for (int i = 0; i < currentIndex; i++) {
            totalPrice += drinks[i].getPrice();
        }

        double averagePrice = totalPrice / currentIndex;
        System.out.printf("=> THONG KE: Gia trung binh cua do uong trong quan la: %,.0f VND\n", averagePrice);
    }
}
