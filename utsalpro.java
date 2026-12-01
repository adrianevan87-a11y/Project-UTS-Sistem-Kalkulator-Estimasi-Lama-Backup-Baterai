import java.util.Scanner;

public class utsalpro {
	private static final Scanner input = new Scanner(System.in);

	public static void main(String[] args) {
		int pilihan;

		do {
			System.out.println("\n==================================================");
			System.out.println(" SISTEM KALKULATOR ESTIMASI LAMA BACKUP BATERAI");
			System.out.println("==================================================");
			System.out.println("1. Menghitung Energi Total Baterai");
			System.out.println("2. Menghitung Energi Efektif Baterai");
			System.out.println("3. Menghitung Estimasi Lama Backup");
			System.out.println("4. Menghitung Durasi Backup (Jam dan Menit)");
			System.out.println("5. Menghitung Semua Secara Lengkap");
			System.out.println("6. Informasi Rumus");
			System.out.println("7. Keluar");
			pilihan = bacaPilihan();

			switch (pilihan) {
				case 1:
					hitungEnergiTotal();
					break;
				case 2:
					hitungEnergiEfektif();
					break;
				case 3:
					hitungLamaBackup(false);
					break;
				case 4:
					hitungLamaBackup(true);
					break;
				case 5:
					hitungSemua();
					break;
				case 6:
					tampilkanRumus();
					break;
				case 7:
					System.out.println("Terima kasih telah menggunakan program ini.");
					break;
				default:
					System.out.println("Pilihan tidak valid. Masukkan angka 1 sampai 7.");
			}
		} while (pilihan != 7);

		input.close();
	}

	private static int bacaPilihan() {
		while (true) {
			System.out.print("Pilih menu (1-7): ");
			if (!input.hasNextInt()) {
				System.out.println("Pilihan tidak valid. Masukkan angka 1 sampai 7.");
				input.next();
				continue;
			}

			int pilihan = input.nextInt();
			if (pilihan >= 1 && pilihan <= 7) {
				return pilihan;
			}

			System.out.println("Pilihan tidak valid. Masukkan angka 1 sampai 7.");
		}
	}

	private static double bacaPositif(String nama, String satuan) {
		double nilai;
		while (true) {
			System.out.print("Masukkan " + nama + " (" + satuan + "): ");
			if (!input.hasNextDouble()) {
				System.out.println("Kesalahan: masukkan angka yang valid.");
				input.next();
			} else {
				nilai = input.nextDouble();
				if (nilai > 0) {
					return nilai;
				} else {
					System.out.println("Kesalahan: " + nama + " harus lebih dari 0.");
				}
			}
		}
	}

	private static double bacaEfisiensi() {
		double efisiensi;
		while (true) {
			System.out.print("Masukkan efisiensi sistem (%): ");
			if (!input.hasNextDouble()) {
				System.out.println("Kesalahan: masukkan angka yang valid.");
				input.next();
			} else {
				efisiensi = input.nextDouble();
				if (efisiensi > 0 && efisiensi <= 100) {
					return efisiensi;
				} else {
					System.out.println("Kesalahan: efisiensi harus lebih dari 0 dan maksimal 100%.");
				}
			}
		}
	}

	private static double bacaTegangan() {
		return bacaPositif("tegangan baterai", "V");
	}

	private static double bacaKapasitas() {
		return bacaPositif("kapasitas baterai", "Ah");
	}

	private static double bacaDaya() {
		return bacaPositif("daya perangkat", "W");
	}

	private static void cetakPemisah() {
		System.out.println("--------------------------------------------------");
	}

	private static void hitungEnergiTotal() {
		double tegangan = bacaTegangan();
		double kapasitas = bacaKapasitas();
		double energiTotal = tegangan * kapasitas;

		cetakPemisah();
		System.out.printf("Energi total baterai: %.2f Wh%n", energiTotal);
		cetakPemisah();
	}

	private static void hitungEnergiEfektif() {
		double tegangan = bacaTegangan();
		double kapasitas = bacaKapasitas();
		double efisiensi = bacaEfisiensi();
		double energiTotal = tegangan * kapasitas;
		double energiEfektif = energiTotal * (efisiensi / 100);

		cetakPemisah();
		System.out.printf("Energi total baterai: %.2f Wh%n", energiTotal);
		System.out.printf("Energi efektif baterai: %.2f Wh%n", energiEfektif);
		cetakPemisah();
	}

	private static void hitungLamaBackup(boolean tampilkanDurasi) {
		double tegangan = bacaTegangan();
		double kapasitas = bacaKapasitas();
		double daya = bacaDaya();
		double efisiensi = bacaEfisiensi();
		double energiEfektif = (tegangan * kapasitas) * (efisiensi / 100);
		double lamaBackup = energiEfektif / daya;

		cetakPemisah();
		System.out.printf("Estimasi lama backup: %.2f jam%n", lamaBackup);
		if (tampilkanDurasi) {
			cetakDurasi(lamaBackup);
		}
		cetakPemisah();
	}

	private static void hitungSemua() {
		double tegangan = bacaTegangan();
		double kapasitas = bacaKapasitas();
		double daya = bacaDaya();
		double efisiensi = bacaEfisiensi();
		double energiTotal = tegangan * kapasitas;
		double energiEfektif = energiTotal * (efisiensi / 100);
		double lamaBackup = energiEfektif / daya;

		cetakPemisah();
		System.out.printf("Energi total baterai: %.2f Wh%n", energiTotal);
		System.out.printf("Efisiensi sistem: %.2f%%%n", efisiensi);
		System.out.printf("Energi efektif baterai: %.2f Wh%n", energiEfektif);
		System.out.printf("Estimasi lama backup: %.2f jam%n", lamaBackup);
		cetakDurasi(lamaBackup);
		cetakPemisah();
	}

	private static void cetakDurasi(double lamaBackup) {
		long totalMenit = Math.round(lamaBackup * 60);
		long jam = totalMenit / 60;
		long menit = totalMenit % 60;
		System.out.println("Durasi backup: " + jam + " jam " + menit + " menit");
	}

	private static void tampilkanRumus() {
		cetakPemisah();
		System.out.println("INFORMASI RUMUS");
		System.out.println("Energi total baterai = Tegangan x Kapasitas");
		System.out.println("Efisiensi desimal = Efisiensi persen / 100");
		System.out.println("Energi efektif = Energi total x Efisiensi desimal");
		System.out.println("Lama backup = Energi efektif / Daya perangkat");
		System.out.println("Konversi menit = Bagian desimal jam x 60");
		cetakPemisah();
	}
}
