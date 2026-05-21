package B2;

import java.util.Scanner;

public class TechAssetApp {
    public static Asset[] assets = new Asset[100];
    public static int currentIndex = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("\n===== QUAN LY TAI SAN TECHASSET =====");
            System.out.println("1. Them tai san moi");
            System.out.println("2. Xuat bao cao (Danh sach & Gia tri sau khi khau hao");
            System.out.println("3. Tim kiem tai san");
            System.out.println("4. Sua gia mua goc theo ma");
            System.out.println("0. Thoat");
            System.out.println("Lua chon cua ban: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    addAsset(scanner);
                    break;
                case 2:
                    reportAssets();
                    break;
                case 3:
                    handleSearchMenu(scanner);
                    break;
                case 4:
                    updatePrice(scanner);
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.err.println("Lua chon khong hop le. Vui long chon lai.");
                    break;
            }
        } while (true);
    }

    //Da hinh (Polymorphism)
    public static void showValue(Asset asset) {
        asset.displayInfo();
        System.out.printf("=> Gia tri hien tai (Market Value): %,.2f\n", asset.getMarketValue());
        System.out.println("---------------------------------------------");
    }

    // OVERLOADING 1: Tim kiem theo ma tai san
    public static void searchAsset(String assetCode) {
        boolean found = false;
        System.out.println("\n=== Tim kiem tai san theo ma: " + assetCode + " ===");
        for (int i = 0; i < currentIndex; i++) {
            if (assets[i].getAssetCode().equalsIgnoreCase(assetCode)) {
                showValue(assets[i]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.err.println("Khong tim thay tai san nao");
            ;
        }
    }

    // OVERLOADING 2: Tim kiem tai sai co gia lon hon muc chi dinh
    public static void searchAsset(double minPrice) {
        boolean found = false;
        for (int i = 0; i < currentIndex; i++) {
            if (assets[i].getPurchasePrice() > minPrice) {
                showValue(assets[i]);
                found = true;
            }
        }
        if (!found) {
            System.err.println("Khong tim thay tai san nao co gia mua lon hon " + minPrice);
        }
    }

    public static void handleSearchMenu(Scanner scanner) {
        if (currentIndex == 0) {
            System.err.println("Danh sach trong!");
            return;
        }
        System.out.println("1. Tim theo ma tai san");
        System.out.println("2. Tim theo muc gia toi thieu");
        System.out.println("Chon tieu chi: ");
        int type = Integer.parseInt(scanner.nextLine());
        if (type == 1) {
            System.out.println("Nhap ma tai san: ");
            String code = scanner.nextLine();
            searchAsset(code);
        } else if (type == 2) {
            System.out.println("Nhap muc gia toi thieu: ");
            double price = Double.parseDouble(scanner.nextLine());
            searchAsset(price);
        }
    }

    public static void addAsset(Scanner scanner) {
        if (currentIndex >= assets.length) {
            return;
        }

        System.out.println("1. May tinh | 2. Thiet bi mang | 0. Huy");
        System.out.println("Chon loai: ");
        int type = Integer.parseInt(scanner.nextLine());
        if (type == 0) {
            return;
        }

        System.out.println("Nhap ma TS: ");
        String code = scanner.nextLine();
        System.out.println("Nhap ten TS: ");
        String name = scanner.nextLine();
        System.out.println("Nhap gia mua: ");
        double price = Double.parseDouble(scanner.nextLine());
        System.out.println("Nhap so nam su dung: ");
        int years = Integer.parseInt(scanner.nextLine());

        if (type == 1) {
            System.out.println("CPU: ");
            String cpu = scanner.nextLine();
            System.out.println("RAM: ");
            String ram = scanner.nextLine();
            assets[currentIndex++] = new Computer(code, name, price, ram, cpu, years);
            System.out.println("=> Them may tinh moi thanh cong");
        } else if (type == 2) {
            System.out.println("So cong: ");
            int ports = Integer.parseInt(scanner.nextLine());
            assets[currentIndex++] = new NetworkDevice(code, name, price, ports, years);
            System.out.println("=> Them thiet bi mang moi thanh cong");
        }
    }

    public static void reportAssets() {
        if (currentIndex == 0) {
            System.err.println("Danh sach trong!");
            return;
        }
        System.out.println("\n=========== BAO CAO KHAU HAO TAI SAN =============");
        for (int i = 0; i < currentIndex; i++) {
            showValue(assets[i]);
        }
    }

    public static void updatePrice(Scanner scanner) {
        System.out.println("Nhap ma TS can sua gia: ");
        String code = scanner.nextLine();
        for (int i = 0; i < currentIndex; i++) {
            if (assets[i].getAssetCode().equalsIgnoreCase(code)) {
                System.out.println("Nhap gia moi: ");
                double newPrice = Double.parseDouble(scanner.nextLine());
                assets[i].setPurchasePrice(newPrice);
                System.out.println("=> Cap nhat gia thanh cong");
                return;
            }
        }
        System.err.println("Khong tim thay tai san nao voi ma: " + code);
    }
}
