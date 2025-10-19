import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

class Menu {
    int id;
    String nama;
    double harga;
    String kategori;

    public Menu(int id, String nama, double harga, String kategori) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    @Override
    public String toString() {
        Locale localeID = Locale.forLanguageTag("id-ID");
        NumberFormat rupiah = NumberFormat.getCurrencyInstance(localeID);
        String hargaRupiah = rupiah.format(harga);
        return String.format("| %-2d | %-20s | %-15s | %-12s |", id, nama, hargaRupiah, kategori);
    }
}

public class Main {
    static ArrayList<Menu> daftarMenu = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        daftarMenu.add(new Menu(1, "Kopi Hitam", 5000, "Minuman"));
        daftarMenu.add(new Menu(2, "Nasi Goreng", 15000, "Makanan"));
        daftarMenu.add(new Menu(3, "Teh Manis", 5000, "Minuman"));
        daftarMenu.add(new Menu(4, "Mie Ayam", 10000, "Makanan"));
        daftarMenu.add(new Menu(5, "Es Jeruk", 7000, "Minuman"));

        int pilih;
        do {
            System.out.println();
            printHeader("SISTEM MENU RESTORAN");
            System.out.println("1. Lihat Menu");
            System.out.println("2. Cari Menu (by ID)");
            System.out.println("3. Tambah Menu");
            System.out.println("4. Update Menu");
            System.out.println("5. Hapus Menu");
            System.out.println("6. Keluar");
            System.out.print("\nPilih menu (1-6): ");

            while (!input.hasNextInt()) {
                System.out.print("Masukkan angka yang valid (1-6): ");
                input.next();
            }
            pilih = input.nextInt();

            switch (pilih) {
                case 1 -> tampilkanMenu();
                case 2 -> cariMenuById();
                case 3 -> tambahMenu();
                case 4 -> updateMenu();
                case 5 -> hapusMenu();
                case 6 -> printFooter("Terima kasih sudah menggunakan Sistem Menu Restoran!");
                default -> System.out.println("Pilihan tidak valid!");
            }
        } while (pilih != 6);
    }

    static void printHeader(String title) {
        System.out.println("+---------------------------------------------------------+");
        System.out.printf("| %-55s |%n", title);
        System.out.println("+---------------------------------------------------------+");
    }

    static void printFooter(String msg) {
        System.out.println("+---------------------------------------------------------+");
        System.out.println(msg);
    }

    static void tampilkanMenu() {
        printHeader("DAFTAR MENU RESTORAN");
        System.out.println("+----+----------------------+-----------------+--------------+");
        System.out.println("| ID | Nama                 | Harga           | Kategori     |");
        System.out.println("+----+----------------------+-----------------+--------------+");
        for (Menu m : daftarMenu) {
            System.out.println(m);
        }
        System.out.println("+----+----------------------+-----------------+--------------+");
        System.out.println("Total menu: " + daftarMenu.size());
    }

    static void cariMenuById() {
        System.out.print("Masukkan ID menu yang ingin dicari: ");
        while (!input.hasNextInt()) {
            System.out.print("Masukkan angka ID yang valid: ");
            input.next();
        }
        int id = input.nextInt();

        for (Menu m : daftarMenu) {
            if (m.id == id) {
                System.out.println("+----+----------------------+-----------------+--------------+");
                System.out.println("| ID | Nama                 | Harga           | Kategori     |");
                System.out.println("+----+----------------------+-----------------+--------------+");
                System.out.println(m);
                System.out.println("+----+----------------------+-----------------+--------------+");
                return;
            }
        }
        System.out.println("Menu dengan ID " + id + " tidak ditemukan!");
    }

    static void tambahMenu() {
        System.out.println("== Tambah Menu ==");

        input.nextLine(); // bersihkan buffer
        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();

        double harga = 0;
        boolean validHarga = false;
        while (!validHarga) {
            System.out.print("Masukkan Harga (tanpa 'Rp'): ");
            if (input.hasNextDouble()) {
                harga = input.nextDouble();
                validHarga = true;
            } else {
                System.out.println("Input harga harus berupa angka!");
                input.next();
            }
        }
        input.nextLine();

        String kategori;
        while (true) {
            System.out.print("Masukkan Kategori (Makanan/Minuman): ");
            kategori = input.nextLine().trim();

            if (kategori.isEmpty()) {
                System.out.println("Kategori tidak boleh kosong!");
            } else if (!kategori.equalsIgnoreCase("Makanan") && !kategori.equalsIgnoreCase("Minuman")) {
                System.out.println("Kategori hanya boleh 'Makanan' atau 'Minuman'!");
            } else {
                kategori = kategori.substring(0, 1).toUpperCase() + kategori.substring(1).toLowerCase();
                break;
            }
        }

        int idBaru = daftarMenu.isEmpty() ? 1 : daftarMenu.get(daftarMenu.size() - 1).id + 1;
        daftarMenu.add(new Menu(idBaru, nama, harga, kategori));

        System.out.println("Menu baru berhasil ditambahkan!");
    }

    static void updateMenu() {
        System.out.print("Masukkan ID menu yang ingin diupdate: ");
        while (!input.hasNextInt()) {
            System.out.print("Masukkan angka ID yang valid: ");
            input.next();
        }
        int id = input.nextInt();
        input.nextLine();

        for (Menu m : daftarMenu) {
            if (m.id == id) {
                System.out.print("Masukkan nama baru: ");
                m.nama = input.nextLine();

                double hargaBaru = 0;
                boolean validHarga = false;
                while (!validHarga) {
                    System.out.print("Masukkan harga baru: ");
                    if (input.hasNextDouble()) {
                        hargaBaru = input.nextDouble();
                        validHarga = true;
                    } else {
                        System.out.println("Input harga harus berupa angka!");
                        input.next();
                    }
                }
                m.harga = hargaBaru;
                input.nextLine();

                String kategoriBaru;
                while (true) {
                    System.out.print("Masukkan kategori baru (Makanan/Minuman): ");
                    kategoriBaru = input.nextLine().trim();

                    if (kategoriBaru.isEmpty()) {
                        System.out.println("Kategori tidak boleh kosong!");
                    } else if (!kategoriBaru.equalsIgnoreCase("Makanan") && !kategoriBaru.equalsIgnoreCase("Minuman")) {
                        System.out.println("Kategori hanya boleh 'Makanan' atau 'Minuman'!");
                    } else {
                        kategoriBaru = kategoriBaru.substring(0, 1).toUpperCase() + kategoriBaru.substring(1).toLowerCase();
                        break;
                    }
                }

                m.kategori = kategoriBaru;

                System.out.println("Data menu berhasil diupdate!");
                return;
            }
        }
        System.out.println("ID tidak ditemukan!");
    }

    static void hapusMenu() {
        System.out.print("Masukkan ID menu yang akan dihapus: ");
        while (!input.hasNextInt()) {
            System.out.print("Masukkan angka ID yang valid: ");
            input.next();
        }
        int id = input.nextInt();

        for (int i = 0; i < daftarMenu.size(); i++) {
            if (daftarMenu.get(i).id == id) {
                daftarMenu.remove(i);
                System.out.println("Menu berhasil dihapus!");
                return;
            }
        }
        System.out.println("ID tidak ditemukan!");
    }
}
