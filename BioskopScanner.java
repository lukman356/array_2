import java.util.Scanner;

public class BioskopScanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[][] penonton = new String[4][2];
        int pilihan;

        while (true) {
            System.out.println("\n=== MENU BIOSKOP ===");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine(); 

            switch (pilihan) {

            
                case 1:
                    String nama;
                    int baris, kolom;

                    System.out.print("Masukkan nama: ");
                    nama = sc.nextLine();

                    
                    while (true) {
                        System.out.print("Masukkan baris (1-4): ");
                        baris = sc.nextInt();

                        if (baris < 1 || baris > 4) {
                            System.out.println(" Baris tidak tersedia! Coba lagi.");
                        } else {
                            break;
                        }
                    }

                
                    while (true) {
                        System.out.print("Masukkan kolom (1-2): ");
                        kolom = sc.nextInt();

                        if (kolom < 1 || kolom > 2) {
                            System.out.println(" Kolom tidak tersedia! Coba lagi.");
                        } else {
                            break;
                        }
                    }

                    sc.nextLine(); 

                
                    if (penonton[baris - 1][kolom - 1] != null) {
                        System.out.println(" Kursi sudah terisi oleh " +
                                penonton[baris - 1][kolom - 1]);
                        System.out.println("Silakan pilih baris/kolom lain.");
                    } else {
                        penonton[baris - 1][kolom - 1] = nama;
                        System.out.println("✔ Kursi berhasil diisi!");
                    }

                    break;

                
                case 2:
                    System.out.println("\n=== DAFTAR PENONTON ===");
                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            String isi = (penonton[i][j] == null) ? "***" : penonton[i][j];
                            System.out.println("Baris " + (i+1) +
                                            " Kolom " + (j+1) + ": " + isi);
                        }
                    }
                    break;

                case 3:
                    System.out.println("Program selesai.");
                    return;

                default:
                    System.out.println(" Pilihan tidak valid!");
            }
        }
    }
}
