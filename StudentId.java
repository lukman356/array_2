public class StudentId {   // ganti StudentId dengan NIM kamu

    public static void main(String[] args) {

        // 1. Deklarasi dan inisialisasi array 2D bertipe String
        String[][] penonton = new String[4][2];

        // 2. Isi elemen array
        penonton[0][0] = "Amin";
        penonton[0][1] = "Bena";
        penonton[1][0] = "Candra";
        penonton[1][1] = "Dela";
        penonton[2][0] = "Eka";
        penonton[2][1] = "Farhan";
        penonton[3][0] = "Gisel";
        penonton[3][1] = "Hana"; // sebelumnya kosong, sekarang ditambah agar tidak null

        // 3. Tampilkan isi array ke layar
        System.out.printf("%s\t%s\n", penonton[0][0], penonton[0][1]);
        System.out.printf("%s\t%s\n", penonton[1][0], penonton[1][1]);
        System.out.printf("%s\t%s\n", penonton[2][0], penonton[2][1]);
        System.out.printf("%s\t%s\n", penonton[3][0], penonton[3][1]);

        // 4. Tampilkan panjang array 2D dan setiap baris menggunakan foreach
        System.out.println(penonton.length);
        for (String[] barisPenonton : penonton) {
            System.out.println("Panjang baris: " + barisPenonton.length);
        }

        // 5. Tampilkan nama penonton pada baris ke-3 secara for loop
        System.out.println("Penonton pada baris ke-3: ");
        for (int i = 0; i < penonton[2].length; i++) {
            System.out.println(penonton[2][i]);
        }

        // 6. Tampilkan nama penonton pada baris ke-3 dengan foreach loop
        System.out.println("Penonton pada baris ke-3 (foreach): ");
        for (String nama : penonton[2]) {
            System.out.println(nama);
        }

        // 7. Tampilkan nama penonton untuk setiap baris
        for (int i = 0; i < penonton.length; i++) {
            System.out.println("Penonton pada baris ke-" + (i + 1) + ": " + String.join(", ", penonton[i]));
        }
    }
}
