import java.util.Scanner;

public class suratdemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int Pilih;
       stack_surat stack = new stack_surat();

    
       do { 
           System.out.println("Menu: ");
           System.out.println("1. Terima Surat Izin");
           System.out.println("2. proses surat izin");
           System.out.println("3. lihat surat izin terakhir yang diterima");
           System.out.println("4. cari surat izin berdasarkan nama mahasiswa");
           Pilih = input.nextInt();
           switch (Pilih) {
               case 1:
                System.out.println("Masukkan ID Surat: ");
                String id_surat = input.next();
                System.out.println("Masukkan Nama Mahasiswa: ");
                String nama_mahasiswa = input.next();
                System.out.println("Masukkan Kelas: ");
                String kelas = input.next();
                System.out.println("Masukkan Jenis Izin (S = Sakit, A = Izin, L = Lainnya): ");
                char jenis_izin = input.next().charAt(0);
                System.out.println("Masukkan Durasi (dalam hari): ");
                int durasi = input.nextInt();
                datasurat surat = new datasurat(id_surat, nama_mahasiswa, kelas, jenis_izin, durasi);
                stack.push(surat);
                   break;
                case 2: 
                    datasurat suratDiproses = stack.pop();
                    if (suratDiproses != null){
                        System.out.println("Memproses surat izin dari " + suratDiproses.nama_mahasiswa);
                    }
                    break;
                case 3:
                    datasurat suratTeratas = stack.peek();
                    if (suratTeratas != null){
                        System.out.println("Surat izin terakhir yang diterima adalah dari " + suratTeratas.nama_mahasiswa + " dengan ID Surat " + suratTeratas.id_surat);
                    }
                    break;
                case 4:
                    System.out.println("Masukkan nama mahasiswa yang ingin dicari: ");
                    String CariNama = input.next();
                    boolean ditemukan = false;
                    for (int i = stack.top; i >= 0; i--){
                        if (stack.stack[i].nama_mahasiswa.equalsIgnoreCase(CariNama)){
                            System.out.println("Surat izin ditemukan: ID Surat: " + stack.stack[i].id_surat + ", Nama Mahasiswa: " + stack.stack[i].nama_mahasiswa + ", Kelas: " + stack.stack[i].kelas + ", Jenis Izin: " + stack.stack[i].jenis_izin + ", Durasi: " + stack.stack[i].durasi);
                            ditemukan = true;
                            break;
                        }
                    }
                    if (!ditemukan){
                        System.out.println("Surat izin tidak ditemukan.");
                    }
                    break;
           }

       } while (Pilih != 5 && Pilih != 0);
    }
}
