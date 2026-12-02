/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTS;
import java.util.Scanner;

/**
 *
 * @author Richard
 */
public class KasirTokoBaju {

    static Scanner input = new Scanner(System.in);
    static final int maksBarang = 100;
    static String[] kodeBaju = new String[maksBarang];
    static String[] namaBaju = new String[maksBarang];
    static String[] ukuranBaju = new String[maksBarang];
    static double[] hargaBaju = new double[maksBarang];
    static int[] stokBaju = new int[maksBarang];
    static int jumlahBarang = 0;

    static final int maksTransaksi = 100;
    static String[] riwayatNota = new String[maksTransaksi];
    static int[] riwayatTotalPcs = new int[maksTransaksi];
    static double[] riwayatTotalBayar = new double[maksTransaksi];
    static int jumlahTransaksi = 0;

    public static void main(String[] args) {
        int menu;
        do {
            System.out.println("=================================================");
            System.out.println("\tKasir Toko Baju jaya");
            System.out.println("=================================================");
            System.out.println("DAFTAR MENU         :");
            System.out.println("1. Input Baju & stock");
            System.out.println("2. Lihat Katalog & Stok");
            System.out.println("3. Transaksi Baru");
            System.out.println("4. Tambah / Update Stok barang");
            System.out.println("5. Laporan Penjualan Harian & Cek Stok menipis");
            System.out.println("6. Keluar");
            System.out.println("================================================");
            System.out.print("Pilih Menu : ");
            menu = input.nextInt();
            switch (menu) {
                case 1:
                    inputBarang();
                    break;
                case 2:
                    tampilKatalog();
                    break;
                case 3:
                    inputKeranjang();
                    break;
                case 4:
                    tambahStock();
                    break;
                case 5:
                    laporanHarian();
                    break;
                case 6:
                    System.out.println("Kasir ditutup!. Program selesai!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid");
                    System.out.println();
                    break;
            }
        } while (menu != 6);
    }

    static void inputBarang() {
        char lanjut;
        do {
            if (jumlahBarang >= maksBarang) {
                System.out.println("Barang telah mencapai kapasitas");
                return;
            }
            System.out.println();
            System.out.println("\t\tInput Barang baru");
            input.nextLine();
            System.out.print("Masukkan kode baju (Misalnya B01) :");
            String kode = input.nextLine();  
            if (cariIndeksBaju(kode) != -1) {
                System.out.println("Kode baju sudah di registrasi [!}");
                System.out.println("Tambahkan stock pada menu ke 4 [!]");
                System.out.println();
                break;
            } else {
                System.out.print("Masukkan nama baju :");
                String nama = input.nextLine();
                System.out.print("Masukkan ukuran baju S, M, L, XL, XXl, All Size :");
                String ukuran = input.nextLine().toUpperCase();
                double harga;
                while (true) {
                    System.out.print("Masukkan harga baju :");
                    harga = input.nextDouble();
                    if (harga > 0) {
                        break;
                    }
                    System.out.println("Masukkan harga dengan benar [!]");
                }
                int stok;
                while (true) {
                    System.out.print("Masukkan stok baju :");
                    stok = input.nextInt();
                    input.nextLine();
                    if (stok >= 0) {
                        break;
                    }
                    System.out.println("Masukkan stok baju lebih dari 0.");
                }

                kodeBaju[jumlahBarang] = kode;
                namaBaju[jumlahBarang] = nama;
                ukuranBaju[jumlahBarang] = ukuran;
                hargaBaju[jumlahBarang] = harga;
                stokBaju[jumlahBarang] = stok;
                jumlahBarang++;
                System.out.println("[OK] (nama " + nama + ") (ukuran " + ukuran + ") berhasil ditambahkan!");
            }
            System.out.print("Apakah masi inggin menambahkabn baju? (y/n)");
            lanjut = input.nextLine().charAt(0);
        } while (lanjut == 'y' || lanjut == 'Y');
    }

    static void tampilKatalog() {
        if (jumlahBarang == 0) {
            System.out.println("Tidak ada produk yang tersedia, pilih nomor 1 untuk memasukkan produk");
            System.out.println();
        } else {
            System.out.println("============================================================================");
            System.out.println("Kode Baju\tNama Baju\tUkuran Baju\tHarga Baju\tStok Baju");
            System.out.println("============================================================================");
            for (int i = 0; i < jumlahBarang; i++) {
                System.out.println(kodeBaju[i]+"\t\t"+ namaBaju[i]+"\t\t" + ukuranBaju[i] +"\t\t"+ hargaBaju[i] +"\t\t"+stokBaju[i]);
            }
            System.out.println("=============================================================================");
        }
    }

    static void tambahStock() {
        if (jumlahBarang == 0) {
            System.out.println("Tidak ada produk yang tersedia, pilih nomor 1 untuk memasukkan produk");
            System.out.println();
            return;
        }
        tampilKatalog();
        System.out.println("Masukkan kode baju ");
        String kode = input.nextLine();
        int idx = cariIndeksBaju(kode);

        if (idx == -1) {
            System.out.println("Kode baju tidak tersedia!");
            return;
        }

        System.out.println("Jumlah stok yang dingin diperbarui : " + namaBaju[idx]);
        int tambahan = input.nextInt();
        input.nextLine();

        if (tambahan > 0) {
            stokBaju[idx] += tambahan;
        } else {
            System.out.println("jumlah masuk stok harus lebih dari 0.");
        }
    }

    //bagian ella
    static int cariIndeksBaju(String kodeCari) {
        for (int i = 0; i < jumlahBarang; i++) {
            if (kodeBaju[i].equalsIgnoreCase(kodeCari)) {
                return i;
            }
        }
        return -1;
    }

    static void inputKeranjang() {
        if (jumlahBarang == 0) {
            System.out.println("Tidak ada produk yang tersedia, pilih nomor 1 untuk memasukkan produk");
            System.out.println();
            return;
        }
        if (jumlahTransaksi == maksTransaksi) {
            System.out.println("Total transaksi telah mencapai batas!");
            return;
        }
        int[] keranjang = new int[20];
        int[] keranjangBanyakBeli = new int[20];
        double[] keranjangSubTotal = new double[20];

        int jumlahKeranjang = 0;
        int totalBanyakBeli = 0;
        double subTotalBelanja = 0;
        char lanjut;
        do {
            tampilKatalog();
             System.out.println("Masukkan kode baju ");
             String kode = input.nextLine();
             int idx = cariIndeksBaju(kode);
             if (idx == -1) {
             System.out.println("Kode baju tidak tersedia!");
             return;
             }else if (stokBaju[idx] == 0){
                 System.out.println("Stok baju sedang kosong !");
             }else {
                 System.out.println("Jumlah beli (stock tersisa "+ stokBaju[idx]+") : ");
                 int banyakBeli = input.nextInt();
                 
                 if (banyakBeli < 0 || banyakBeli > stokBaju[idx]){
                     System.out.println("jumlah yang di beli 0 atau melebihi batas stok");
                 }else {
                     stokBaju[idx] -= banyakBeli;
                     double sub = hargaBaju[idx] * banyakBeli;
                     
                     keranjang[jumlahKeranjang] = idx;
                     keranjangBanyakBeli[jumlahKeranjang] = banyakBeli;
                     keranjangSubTotal[jumlahKeranjang] = sub;
                     
                     jumlahKeranjang++;
                     totalBanyakBeli += banyakBeli;
                     subTotalBelanja += sub;        
                 }   
             }
             
            System.out.println("Apakah ingin menambah belanja ke keranjang lagi? (y/n) : ");
            lanjut = input.nextLine().charAt(0);
        } while (lanjut == 'y' || lanjut == 'Y');
        if (jumlahKeranjang == 0) {
                 System.out.println("Transaksi dibatalkan, keranjang belanja kosong!");
        }
        prosesBayarDanStruk(keranjang, keranjangBanyakBeli, keranjangSubTotal, jumlahKeranjang, totalBanyakBeli, subTotalBelanja);
    }

    //bagian della
    static void prosesBayarDanStruk(int[] k, int[] kBB, double[] kST, int jumlahKeranjang, int totalBanyakBeli, double subTotalBelanja) {
        System.out.print("Apakah konsume merupakan member? 1 = Ya, 0 = Tidak");
        boolean adalahMember = (input.nextInt() == 1);
        
        double diskon = hitungDiskon(totalBanyakBeli, subTotalBelanja, adalahMember);
        double totalAkhir = subTotalBelanja - diskon;
        
        System.out.println("Sub total  : "+subTotalBelanja);
        System.out.println("Diskon     : "+diskon);
        System.out.println("Total akhir: "+totalAkhir);
        
        double uangBayar;
        do{
            System.out.print("Masukkan uang yang diabayar : ");
            uangBayar = input.nextDouble();
            if (uangBayar < totalAkhir){
                System.out.println("Uang kurang dari total akhir!");
            }
        }while (uangBayar < totalAkhir);
        double uangKembalian = uangBayar - totalAkhir;
        
        String noNota = "No. " +(1001+jumlahTransaksi);
         riwayatNota [jumlahTransaksi] = noNota;
         riwayatTotalPcs[jumlahTransaksi] = totalBanyakBeli;
         riwayatTotalBayar[jumlahTransaksi] = totalAkhir;
         jumlahTransaksi++;
         
         System.out.println("==========================================");
         System.out.println("      Struk Pembelian di Baju Jaya    ");
         System.out.println(noNota);
         System.out.println("------------------------------------------");
         for (int i = 0; i < jumlahTransaksi; i++) {
            int baju = k[i];
             System.out.println(namaBaju[baju]+"\t"+ukuranBaju[baju]+"\t"+kBB[i]+"\t"+kST[i]);
         }
         System.out.println("-------------------------------------------");
         System.out.println("Sub total    : "+subTotalBelanja);
         System.out.println("Diskon       : "+diskon);
         System.out.println("Total akhir  : "+totalAkhir);
         System.out.println("Jumlah Bayar : "+uangBayar);
         System.out.println("Kembalian    : "+uangKembalian);
        
    }
    static double hitungDiskon(int totalBanyakBeli, double subTotalBelanja, boolean adalahMember) {
        double diskon = 0;
        if (subTotalBelanja > 200000 || totalBanyakBeli >= 5){
            System.out.println("Selamat anda mendapatkan diskon 10%");
            diskon += subTotalBelanja * 0.10;
        }
        if (adalahMember){
            System.out.println("Karena Member maka diberikan diskon 5%");
            diskon += subTotalBelanja * 0.5;
        }
        return diskon;
    }
    //bagian andro
    static void laporanHarian() {
        System.out.println("==============================================");
        System.out.println("=          LAPORAN PENJUALAN HARIAN          =");
        System.out.println("==============================================");
         if (jumlahTransaksi == 0) {
            System.out.println("Belum ada transaksi yang dilakukan hari ini.");
            System.out.println();
         } else {
             double totalOmset = 0;
             int totalBajuTerjual = 0;
         System.out.println("noNota         Baju Terjual        Omset");
             for (int i = 0; i < jumlahTransaksi; i++) {
                 System.out.println(riwayatNota[i]+" "+riwayatTotalPcs[i]+" "+riwayatTotalBayar[i]);
                 totalOmset += riwayatTotalBayar[i];
                 totalBajuTerjual += riwayatTotalPcs[i];
             }
             System.out.println("----------------------------------------------");
             System.out.println("Total transaksi      : "+jumlahTransaksi);
             System.out.println("Total baju terjual   : "+totalBajuTerjual+" pcs");
             System.out.println("Total omset harian   : "+totalOmset);
         }
         System.out.println();
         System.out.println("   Peringatan Stock Baju Menipis !");
         boolean menipis = false;
         for (int i = 0; i < jumlahTransaksi; i++) {
             if (stokBaju[i] <= 3){
             System.out.println("- ["+kodeBaju[i]+"] "+namaBaju[i]+" (Size "+ukuranBaju[i]+")| Sisa : "+stokBaju[i]);
             menipis = true;
             }
             if (!menipis){
                 System.out.println("Semua stok baju masih aman");
             }
        }
         System.out.println("==============================================");
    }
}
