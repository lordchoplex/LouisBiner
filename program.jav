import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilih;

        do {
            System.out.println("\n=== Konversi Bilangan ===");
            System.out.println("1. Desimal ke Biner");
            System.out.println("2. Desimal ke Oktal");
            System.out.println("3. Desimal ke Heksadesimal");
            System.out.println("4. Biner ke Desimal");
            System.out.println("5. Biner ke Oktal");
            System.out.println("6. Biner ke Heksadesimal");
            System.out.println("7. Oktal ke Desimal");
            System.out.println("8. Oktal ke Biner");
            System.out.println("9. Oktal ke Heksadesimal");
            System.out.println("10. Heksadesimal ke Desimal");
            System.out.println("11. Heksadesimal ke Biner");
            System.out.println("12. Heksadesimal ke Oktal");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = input.nextInt();
            input.nextLine();

            if (pilih == 1) {
                System.out.print("Masukkan Desimal: ");
                int dec = input.nextInt();
                System.out.println("Biner: " + dariDesimal(dec, 2));

            } else if (pilih == 2) {
                System.out.print("Masukkan Desimal: ");
                int dec = input.nextInt();
                System.out.println("Oktal: " + dariDesimal(dec, 8));

            } else if (pilih == 3) {
                System.out.print("Masukkan Desimal: ");
                int dec = input.nextInt();
                System.out.println("Heksa: " + dariDesimal(dec, 16));

            } else if (pilih == 4) {
                System.out.print("Masukkan Biner: ");
                String bin = input.nextLine();
                System.out.println("Desimal: " + keDesimal(bin, 2));

            } else if (pilih == 5) {
                System.out.print("Masukkan Biner: ");
                String bin = input.nextLine();
                int dec = keDesimal(bin, 2);
                System.out.println("Oktal: " + dariDesimal(dec, 8));

            } else if (pilih == 6) {
                System.out.print("Masukkan Biner: ");
                String bin = input.nextLine();
                int dec = keDesimal(bin, 2);
                System.out.println("Heksa: " + dariDesimal(dec, 16));

            } else if (pilih == 7) {
                System.out.print("Masukkan Oktal: ");
                String okt = input.nextLine();
                System.out.println("Desimal: " + keDesimal(okt, 8));

            } else if (pilih == 8) {
                System.out.print("Masukkan Oktal: ");
                String okt = input.nextLine();
                int dec = keDesimal(okt, 8);
                System.out.println("Biner: " + dariDesimal(dec, 2));

            } else if (pilih == 9) {
                System.out.print("Masukkan Oktal: ");
                String okt = input.nextLine();
                int dec = keDesimal(okt, 8);
                System.out.println("Heksa: " + dariDesimal(dec, 16));

            } else if (pilih == 10) {
                System.out.print("Masukkan Heksadesimal: ");
                String hex = input.nextLine();
                System.out.println("Desimal: " + keDesimal(hex, 16));

            } else if (pilih == 11) {
                System.out.print("Masukkan Heksadesimal: ");
                String hex = input.nextLine();
                int dec = keDesimal(hex, 16);
                System.out.println("Biner: " + dariDesimal(dec, 2));

            } else if (pilih == 12) {
                System.out.print("Masukkan Heksadesimal: ");
                String hex = input.nextLine();
                int dec = keDesimal(hex, 16);
                System.out.println("Oktal: " + dariDesimal(dec, 8));
            }
        } while (pilih != 0);

        input.close();
    }

    static String dariDesimal(int angka, int basis) {
        if (angka == 0) return "0";
        
        String karakter = "0123456789ABCDEF";
        String hasil = "";
        
        while (angka > 0) {
            int sisa = angka % basis;
            hasil = karakter.charAt(sisa) + hasil;
            angka = angka / basis;
        }
        return hasil;
    }

    static int keDesimal(String teks, int basis) {
        teks = teks.toUpperCase();
        String karakter = "0123456789ABCDEF";
        int hasil = 0;
        int pangkat = 1;

        for (int i = teks.length() - 1; i >= 0; i--) {
            char c = teks.charAt(i);
            int nilai = karakter.indexOf(c);
            hasil += nilai * pangkat;
            pangkat *= basis;
        }
        return hasil;
    }
}