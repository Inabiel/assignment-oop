import java.util.NoSuchElementException;
import java.util.Scanner;

import repository.entity.book.Book;
import repository.entity.rent.RentEntry;
import repository.entity.user.Member;
import service.LibraryService;

public class App {
    private static final String RESET = "\u001B[0m";
    private static final String CYAN = "\u001B[36m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RED = "\u001B[31m";

    public static void main(String[] args) {
        LibraryService library = new LibraryService();
        library.seedDefaults();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                clearTerminal();
                printMainMenu();
                int choice = readInt(scanner, "Pilih menu: ");

                switch (choice) {
                    case 1 -> memberMenu(scanner, library);
                    case 2 -> bookMenu(scanner, library);
                    case 3 -> rentMenu(scanner, library);
                    case 0 -> running = false;
                    default -> {
                        System.out.println(color("Pilih menu dari 0 sampai 3.", YELLOW));
                        pause(scanner);
                    }
                }
            }
        }
    }

    private static void printMainMenu() {
        System.out.println(color("\nMenu Perpustakaan", CYAN));
        System.out.println(color("1. Anggota", GREEN));
        System.out.println(color("2. Buku", GREEN));
        System.out.println(color("3. Peminjaman", GREEN));
        System.out.println(color("0. Keluar", YELLOW));
    }

    private static void memberMenu(Scanner scanner, LibraryService library) {
        while (true) {
            clearTerminal();
            System.out.println(color("\nMenu Anggota", CYAN));
            System.out.println(color("1. Lihat daftar anggota", GREEN));
            System.out.println(color("2. Tambah anggota", GREEN));
            System.out.println(color("3. Perbarui anggota", GREEN));
            System.out.println(color("0. Kembali", YELLOW));

            int choice = readInt(scanner, "Pilih menu: ");
            if (choice == 0) return;

            switch (choice) {
                case 1 -> runAction(scanner, () -> listMembers(library));
                case 2 -> runAction(scanner, () -> createMember(scanner, library));
                case 3 -> runAction(scanner, () -> updateMember(scanner, library));
                default -> showInvalidChoice(scanner, 0, 3);
            }
        }
    }

    private static void bookMenu(Scanner scanner, LibraryService library) {
        while (true) {
            clearTerminal();
            System.out.println(color("\nMenu Buku", CYAN));
            System.out.println(color("1. Lihat daftar buku", GREEN));
            System.out.println(color("2. Tambah buku", GREEN));
            System.out.println(color("3. Perbarui buku", GREEN));
            System.out.println(color("0. Kembali", YELLOW));

            int choice = readInt(scanner, "Pilih menu: ");
            if (choice == 0) return;

            switch (choice) {
                case 1 -> runAction(scanner, () -> listBooks(library));
                case 2 -> runAction(scanner, () -> createBook(scanner, library));
                case 3 -> runAction(scanner, () -> updateBook(scanner, library));
                default -> showInvalidChoice(scanner, 0, 3);
            }
        }
    }

    private static void rentMenu(Scanner scanner, LibraryService library) {
        while (true) {
            clearTerminal();
            System.out.println(color("\nMenu Peminjaman", CYAN));
            System.out.println(color("1. Pinjam buku", GREEN));
            System.out.println(color("2. Lihat semua catatan peminjaman", GREEN));
            System.out.println(color("3. Cari catatan peminjaman berdasarkan ID", GREEN));
            System.out.println(color("4. Kembalikan buku", GREEN));
            System.out.println(color("0. Kembali", YELLOW));

            int choice = readInt(scanner, "Pilih menu: ");
            if (choice == 0) return;

            switch (choice) {
                case 1 -> runAction(scanner, () -> rentBook(scanner, library));
                case 2 -> runAction(scanner, () -> listRentEntries(library));
                case 3 -> runAction(scanner, () -> findRentEntry(scanner, library));
                case 4 -> runAction(scanner, () -> returnBook(scanner, library));
                default -> showInvalidChoice(scanner, 0, 4);
            }
        }
    }

    private static void runAction(Scanner scanner, Runnable action) {
        try {
            action.run();
        } catch (NoSuchElementException | IllegalArgumentException | IllegalStateException e) {
            System.out.println(color("Kesalahan: " + e.getMessage(), RED));
        }
        pause(scanner);
    }

    private static void showInvalidChoice(Scanner scanner, int minimum, int maximum) {
        System.out.println(color("Pilih menu dari " + minimum + " sampai " + maximum + ".", YELLOW));
        pause(scanner);
    }

    private static void pause(Scanner scanner) {
        System.out.print(color("\nTekan Enter untuk kembali...", YELLOW));
        scanner.nextLine();
    }

    private static void listMembers(LibraryService library) {
        for (Member member : library.findAllMembers()) {
            System.out.println(color(member.getName() + " | sisa batas peminjaman: " + member.getBorrowLimit(), CYAN));
        }
    }

    private static void createMember(Scanner scanner, LibraryService library) {
        String name = readText(scanner, "Nama anggota: ");
        boolean student = readMemberType(scanner);
        library.createMember(name, student);
        System.out.println(color("Anggota berhasil ditambahkan.", GREEN));
    }

    private static void updateMember(Scanner scanner, LibraryService library) {
        String oldName = readText(scanner, "Nama anggota yang akan diperbarui: ");
        String newName = readText(scanner, "Nama anggota baru: ");
        boolean student = readMemberType(scanner);
        library.updateMember(oldName, newName, student);
        System.out.println(color("Data anggota berhasil diperbarui.", GREEN));
    }

    private static boolean readMemberType(Scanner scanner) {
        while (true) {
            int type = readInt(scanner, "Jenis anggota (1 reguler, 2 mahasiswa): ");
            if (type == 1 || type == 2) {
                return type == 2;
            }
            System.out.println(color("Masukkan 1 atau 2.", YELLOW));
        }
    }

    private static void listBooks(LibraryService library) {
        for (Book book : library.findAllBooks()) {
            System.out.println(color(book.getTitle() + " | stok tersedia: " + book.getStockLeft(), CYAN));
        }
    }

    private static void createBook(Scanner scanner, LibraryService library) {
        String title = readText(scanner, "Judul buku: ");
        int stock = readNonNegativeInt(scanner, "Jumlah stok awal: ");
        library.createBook(title, stock);
        System.out.println(color("Buku berhasil ditambahkan.", GREEN));
    }

    private static void updateBook(Scanner scanner, LibraryService library) {
        String oldTitle = readText(scanner, "Judul buku yang akan diperbarui: ");
        String newTitle = readText(scanner, "Judul buku baru: ");
        int stock = readNonNegativeInt(scanner, "Jumlah stok baru: ");
        library.updateBook(oldTitle, newTitle, stock);
        System.out.println(color("Data buku berhasil diperbarui.", GREEN));
    }

    private static void rentBook(Scanner scanner, LibraryService library) {
        String memberName = readText(scanner, "Nama anggota: ");
        String title = readText(scanner, "Judul buku: ");
        RentEntry entry = library.rentBook(memberName, title);
        System.out.println(color("Catatan peminjaman berhasil dibuat dengan ID " + entry.getId() + ".", GREEN));
    }

    private static void listRentEntries(LibraryService library) {
        for (RentEntry entry : library.findAllRentEntries()) {
            printRentEntry(entry);
        }
    }

    private static void findRentEntry(Scanner scanner, LibraryService library) {
        int id = readInt(scanner, "ID catatan peminjaman: ");
        printRentEntry(library.findRentEntry(id));
    }

    private static void printRentEntry(RentEntry entry) {
        String status = entry.isReturned()
                ? "dikembalikan pada " + entry.getReturnedAt()
                : "sedang dipinjam";
        System.out.println(color("#" + entry.getId() + " | " + entry.getMember().getName()
                + " | " + entry.getBook().getTitle() + " | dipinjam pada "
                + entry.getRentedAt() + " | " + status, CYAN));
    }

    private static void returnBook(Scanner scanner, LibraryService library) {
        int id = readInt(scanner, "ID catatan peminjaman yang akan dikembalikan: ");
        library.returnRent(id);
        System.out.println(color("Buku berhasil dikembalikan.", GREEN));
    }

    private static String readText(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readNonNegativeInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value >= 0) {
                return value;
            }
            System.out.println(color("Masukkan angka nol atau lebih.", YELLOW));
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(color("Masukkan bilangan bulat.", YELLOW));
            }
        }
    }

    private static void clearTerminal() {
        System.out.print("\u001B[H\u001B[2J");
        System.out.flush();
    }

    private static String color(String text, String ansiColor) {
        return ansiColor + text + RESET;
    }

}
