import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        LibraryItem[] items = {
            new Book("Clean Code", 2008, "Robert C. Martin"),
            new Magazine("National Geographic", 2023, "April Edition"),
            new DigitalMedia("Data Science Series", 2021, 250.5, "MP4")
        };

        System.out.println("=== Sistem Perpustakaan ===");
        System.out.println("Daftar Item:");

        for (int i = 0; i < items.length; i++) {
            System.out.print((i + 1) + ". ");
            items[i].showInfo();
            System.out.println();
        }

        System.out.print("Pilih item (1/2/3): ");
        int choice = input.nextInt();

        if (choice < 1 || choice > items.length) {
            System.out.println("Pilihan tidak valid.");
            return;
        }

        Borrowable selected = (Borrowable) items[choice - 1];

        System.out.println("Aksi:");
        System.out.println("1. Pinjam");
        System.out.println("2. Kembalikan");
        System.out.print("Masukkan pilihan: ");
        int action = input.nextInt();

        if (action == 1) {
            selected.borrow();
        } else if (action == 2) {
            selected.returnItem();
        } else {
            System.out.println("Aksi tidak dikenal.");
        }
    }
}
