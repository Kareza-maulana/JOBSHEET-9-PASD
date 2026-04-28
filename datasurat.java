public class datasurat {
    String id_surat, nama_mahasiswa, kelas;
    char jenis_izin; 
    int durasi;

    public datasurat(){

    }

    public datasurat(String id_surat , String nama_mahasiswa, String kelas, char jenis_izin, int durasi){
        this.id_surat = id_surat;
        this.nama_mahasiswa = nama_mahasiswa;
        this.kelas = kelas;
        this.jenis_izin = jenis_izin;
        this.durasi = durasi;
    }

}
