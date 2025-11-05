import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class KasirSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // List untuk menyimpan data barang yang dibeli
        List<String> namaBarang = new ArrayList<>();
        List<Integer> hargaBarang = new ArrayList<>();
        List<Integer> jumlahBarang = new ArrayList<>();

        double total = 0;
        boolean lanjut = true;

        System.out.println("=== Rumah Makan Rizky ===");

        // Metode pemesanan default: Di Rumah Makan
        String metode = "Di Rumah Makan";
        String namaPelanggan = "";

        while (lanjut) {
            // Menu pilihan barang
            System.out.println("\nPilih Menu:");
            System.out.println("1. Nasi Goreng - Rp 12,000");
            System.out.println("2. Mie Ayam - Rp 10,000");
            System.out.println("3. Bakso Mercon - Rp 15,000");
            System.out.println("4. Nasi Padang - Rp 12,000");
            System.out.println("5. Es Teh - Rp 5,000");
            System.out.print("Masukkan pilihan (1-5): ");
            int pilihan = input.nextInt();

            String nama = "";
            int harga = 0;

            // Switch-case untuk menentukan barang berdasarkan pilihan
            switch (pilihan) {
                case 1:
                    nama = "Nasi Goreng";
                    harga = 12000;
                    break;
                case 2:
                    nama = "Mie Ayam";
                    harga = 10000;
                    break;
                case 3:
                    nama = "Bakso Mercon";
                    harga = 15000;
                    break;
                case 4:
                    nama = "Nasi Padang";
                    harga = 12000;
                    break;
                case 5:
                    nama = "Es Teh";
                    harga = 5000;
                    break;
                default:
                    System.out.println("Pilihan tidak valid. Coba lagi.");
                    continue; // Kembali ke awal loop jika pilihan salah
            }

            System.out.print("Masukkan jumlah: ");
            int jumlah = input.nextInt();

            // Tambahkan ke list
            namaBarang.add(nama);
            hargaBarang.add(harga);
            jumlahBarang.add(jumlah);

            // Hitung subtotal dan tambahkan ke total keseluruhan
            double subtotal = harga * jumlah;
            total += subtotal;

            System.out.println("Barang ditambahkan: " + nama + " x " + jumlah + " = Rp " + subtotal);

            // Opsi untuk belanja lagi
            System.out.print("Tambah barang lagi? (y/n): ");
            char lagi = input.next().charAt(0);
            if (lagi != 'y' && lagi != 'Y') {     
                lanjut = false;
            }
        }

        // Hitung diskon berdasarkan total keseluruhan
        double diskon = 0;
        if (total >= 100000) {
            diskon = 0.10; // 10%
        } else if (total >= 50000) {
            diskon = 0.05; // 5%
        }
        double totalBayar = total - (total * diskon);

        // Fitur pembayaran: cash atau debit
        System.out.print("Pilih metode pembayaran (cash/debit): ");
        String metodeBayar = input.next();

        if (metodeBayar.equalsIgnoreCase("cash")) {
            // Pembayaran cash
            System.out.print("Masukkan uang pembayaran: ");
            int bayar = input.nextInt();
            double kembalian = bayar - totalBayar;
            if (kembalian < 0) {
                System.out.println("Uang tidak cukup. Pembayaran gagal.");
            } else {
                // Tampilkan struk setelah pembayaran berhasil
                tampilkanStruk(namaBarang, hargaBarang, jumlahBarang, total, diskon, totalBayar, metode, "Cash", kembalian, 0, "", namaPelanggan);
            }
        } else if (metodeBayar.equalsIgnoreCase("debit")) {
            // Pembayaran debit dengan pemilihan bank
            boolean pembayaranBerhasil = false;
            while (!pembayaranBerhasil) {
                System.out.println("Pilih bank:");
                System.out.println("1. Dana");
                System.out.println("2. Gopay");
                System.out.println("3. Shopeepay");
                System.out.println("4. BCA");
                System.out.println("5. BNI");
                System.out.print("Masukkan pilihan bank (1-5): ");
                int pilihanBank = input.nextInt();

                String bank = "";
                String nomorValid = "";
                double saldo = 0;

                switch (pilihanBank) {
                    case 1:
                        bank = "Dana";
                        nomorValid = "111"; // Hardcode nomor untuk simulasi
                        saldo = 50000; // Saldo awal simulasi
                        break;
                    case 2:
                        bank = "Gopay";
                        nomorValid = "222";
                        saldo = 100000;
                        break;
                    case 3:
                        bank = "Shopeepay";
                        nomorValid = "333";
                        saldo = 150000;
                        break;
                    case 4:
                        bank = "BCA";
                        nomorValid = "444";
                        saldo = 200000;
                        break;
                    case 5:
                        bank = "BNI";
                        nomorValid = "555";
                        saldo = 250000;
                        break;
                    default:
                        System.out.println("Pilihan bank tidak valid. Coba lagi.");
                        continue;
                }

                // Lanjut ke pembayaran
                System.out.print("Masukkan nomor " + bank + " untuk pembayaran: ");
                String nomorInput = input.next();

                if (nomorInput.equals(nomorValid)) {
                    if (saldo >= totalBayar) {
                        saldo -= totalBayar;
                        // Tampilkan struk setelah pembayaran berhasil
                        tampilkanStruk(namaBarang, hargaBarang, jumlahBarang, total, diskon, totalBayar, metode, "Debit (" + bank + ")", 0, saldo, bank, namaPelanggan);
                        pembayaranBerhasil = true;
                    } else {
                        System.out.println("Saldo " + bank + " tidak cukup (Saldo: Rp " + saldo + ").");
                        System.out.print("Pilih opsi: 1. Gunakan cash, 2. Pilih bank lain: ");
                        int opsi = input.nextInt();
                        if (opsi == 1) {
                            // Beralih ke pembayaran cash
                            System.out.print("Masukkan uang pembayaran: ");
                            int bayar = input.nextInt();
                            double kembalian = bayar - totalBayar;
                            if (kembalian < 0) {
                                System.out.println("Uang tidak cukup. Pembayaran gagal.");
                            } else {
                                // Tampilkan struk setelah pembayaran berhasil
                                tampilkanStruk(namaBarang, hargaBarang, jumlahBarang, total, diskon, totalBayar, metode, "Cash", kembalian, 0, "", namaPelanggan);
                                pembayaranBerhasil = true;
                            }
                        } else if (opsi == 2) {
                            // Kembali ke pemilihan bank
                            continue;
                        } else {
                            System.out.println("Opsi tidak valid. Kembali ke pemilihan bank.");
                        }
                    }
                } else {
                    System.out.println("Nomor " + bank + " tidak valid. Coba lagi.");
                }
            }
        } else {
            System.out.println("Metode pembayaran tidak valid. Pembayaran gagal.");
        }

        input.close();
    }

    // Metode untuk menampilkan struk dengan format seperti kertas
    public static void tampilkanStruk(List<String> namaBarang, List<Integer> hargaBarang, List<Integer> jumlahBarang, double total, double diskon, double totalBayar, String metode, String metodeBayar, double kembalian, double saldoTersisa, String bank, String namaPelanggan) {
        // Generate nomor struk dan tanggal
        Random rand = new Random();
        int nomorStruk = rand.nextInt(100000) + 10000; // Nomor struk 5 digit
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String tanggal = now.format(formatter);

        System.out.println("=======================================");
        System.out.println("           RUMAH MAKAN RIZKY           ");
        System.out.println("=======================================");
        System.out.println("No. Struk: " + nomorStruk);
        System.out.println("Tanggal  : " + tanggal);
        if (!namaPelanggan.isEmpty()) {
            System.out.println("Nama     : " + namaPelanggan);
        }
        System.out.println("Metode Pemesanan: " + metode);
        System.out.println("---------------------------------------");
        for (int i = 0; i < namaBarang.size(); i++) {
            int subTotalItem = hargaBarang.get(i) * jumlahBarang.get(i);
            System.out.printf("%-15s Rp %5d x %d = Rp %6d%n", namaBarang.get(i), hargaBarang.get(i), jumlahBarang.get(i), subTotalItem);
        }
        System.out.println("---------------------------------------");
        System.out.printf("Total Belanja: Rp %10.0f%n", total);
        System.out.printf("Diskon       : %10.1f%%%n", diskon * 100);
        System.out.printf("Total Bayar  : Rp %10.0f%n", totalBayar);
        System.out.println("---------------------------------------");
        if (metodeBayar.startsWith("Cash")) {
            System.out.printf("Kembalian    : Rp %10.0f%n", kembalian);
        } else {
            System.out.println("Metode Bayar : " + metodeBayar);
            System.out.printf("Saldo Tersisa: Rp %10.0f%n", saldoTersisa);
        }
        System.out.println("=======================================");
        System.out.println("     Terima Kasih Telah Berkunjung!    ");
        System.out.println("=======================================");
    }
}
