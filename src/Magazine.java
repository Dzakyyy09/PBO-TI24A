/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ICT_B_00
 */
public class Magazine extends LibraryItem implements Borrowable {
    private String edition;
    private boolean isBorrowed = false;

    public Magazine(String title, int year, String edition) {
        super(title, year);
        this.edition = edition;
    }

    @Override
    public void showInfo() {
        System.out.println("Majalah: " + title + " (" + year + ")");
        System.out.println("Edisi: " + edition);
        System.out.println("Status: " + (isBorrowed ? "Dipinjam" : "Tersedia"));
    }

    @Override
    public void borrow() {
        if (!isBorrowed) {
            isBorrowed = true;
            System.out.println("Majalah \"" + title + "\" berhasil dipinjam.");
        } else {
            System.out.println("Majalah \"" + title + "\" sedang dipinjam.");
        }
    }

    @Override
    public void returnItem() {
        if (isBorrowed) {
            isBorrowed = false;
            System.out.println("Majalah \"" + title + "\" berhasil dikembalikan.");
        } else {
            System.out.println("Majalah \"" + title + "\" belum dipinjam.");
        }
    }
}
