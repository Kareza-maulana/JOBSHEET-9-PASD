import java.util.Scanner;

public class mahasiswademo09 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int Pilih;
        StackTugasMahasiswa stack = new StackTugasMahasiswa();
        stack.StackTugasMahasiswa09(5);
       do { 
           System.out.println("Menu: ");
           System.out.println("mengumpulkan Tugas");
           System.out.println( "menilai tugas" );
           System.out.println("melihat tugas teratas");
           System.out.println("melihat daftar tugas");
           System.out.println("pilih menu:");
            Pilih = input.nextInt();
           switch (Pilih){
               case 1:
                   System.out.println("Masukkan nama mahasiswa: ");
                   String nama = input.next();
                   System.out.println("Masukkan NIM mahasiswa: ");
                   String nim = input.next();
                   System.out.println("Masukkan kelas mahasiswa: ");
                   String Kelas = input.next();
                   System.out.println("Masukkan nilai tugas: ");
                   int nilai = input.nextInt();
                   mahasiswa09 mhs = new mahasiswa09(nama, nim,Kelas, nilai);
                   stack.push(mhs);
                   break;
               case 2:
                   mahasiswa09 mhsDinilai = stack.pop();
                   if (mhsDinilai != null){
                    System.out.println("menilai tugs dari "+ mhsDinilai.nama);
                    System.out.println("masukan nilai tugas (1-100`): ");
                    int Nilai = input.nextInt();
                    mhsDinilai.Tugasdinilai(Nilai);
                    System.out.println("nilai tugas dari " + mhsDinilai.nama + " dengan Nilai " + mhsDinilai.nilai);
                    String biner = stack.KonversiDesimalKeBiner(mhsDinilai.nilai);
                    System.out.println("nilai tugas dalam biner: " + biner);
                    
                   }
               case 3:
                   mahasiswa09 mhsLihat = stack.peek();
                   if (mhsLihat != null){
                       System.out.println("Tugas teratas adalah " + mhsLihat.nama + " dengan NIM " + mhsLihat.NIM + " dan nilai " + mhsLihat.nilai);}
                   break;
               case 4:
                   stack.print();
                   break;
               default:
                   System.out.println("Menu tidak valid!");
           }

       } while ( Pilih != 5 && Pilih != 0);
    };



}
