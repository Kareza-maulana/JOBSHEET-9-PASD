public class mahasiswa09 {
    String nama, NIM, Kelas;
    int nilai;

    public mahasiswa09(){

    }
    public mahasiswa09(String nama, String NIM, String Kelas, int nilai){
        this.nama = nama;
        this.NIM = NIM;
        this.Kelas = Kelas;
        nilai = -1;
    }

    void Tugasdinilai(int nilai){
        this.nilai = nilai;
    }
}
