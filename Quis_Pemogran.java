import java.util.Scanner;
public class Quis_Pemogran {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Deklarasi variabel

        String nama, Status_Cucian = "";
        String[] proses = {
            ". Cucian Diterima", 
            ". Cucian Proses Pencucian",
            ". Cucian Proses Pengeringan",
            ". Cucian Proses Pelipatan/Setlika"
        };

        // Input nama customer

        System.out.println("--------------------------------");
        System.out.print("Masukan Nama Customer?\n");
        nama = scanner.nextLine();


        System.out.println("====================================");
        System.out.println("-------Proses Cucian Customer-------");
        System.out.println("====================================");


        //Proses perulangan / looping

        for (int i = 0; i < proses.length; i++) {
            System.out.print((i + 1) + proses[i] + "\nPilihan Status Cucian : \nSudah/Belum\n");
            Status_Cucian = scanner.nextLine();

            if (Status_Cucian.equalsIgnoreCase("Sudah")) {
                System.out.println();
            }
            else {
                //Output jika belum selesai di salah satu proses
                System.out.println("\n=========================================================================================");
                System.out.println("---Cucian Atas Nama: " + nama + " Masih Dalam Proses: " + (i+1) + proses[i] + "---" );
                System.out.println("=========================================================================================");
                return;
            }
        }

        //Output jika sudah melewati semua proses
        System.out.println("\n============================================================");
        System.out.println("---Cucian Atas Nama: " + nama + " Sudah Selesai---" );
        System.out.println("================================================================");
        
    

        scanner.close();
    }
}