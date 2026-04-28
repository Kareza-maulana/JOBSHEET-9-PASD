public class stack_surat {
    datasurat[] stack;
    int top;
    int size;
    public stack_surat(){

    }

    public void stack_surat(int size){
        this.size = size;
        stack = new datasurat[size];
        top = -1;
    }
    public boolean isfull(){
        if (top == size - 1){
            return true;
        } else {
            return false;
        }
    }
    public boolean isempty(){
        if (top == -1){
            return true;
        } else {
            return false;
        }
    }
    public void push(datasurat surat){
        if (!isfull()){
            top++;
            stack[top] = surat;
        } else {
            System.out.println("Stack Penuh! tidak bisa menambahkan lagi ");
        }
    }
    public datasurat pop(){
        if (!isempty()){
            datasurat surat = stack[top];
            top--;
            return surat;
        } else {
            System.out.println("Stack Kosong! tidak bisa menghapus lagi");
            return null;
        }
    }
    public datasurat peek(){
        if (!isempty()){
            return stack[top];
        } else {
            System.out.println("Stack Kosong! tidak bisa melihat elemen teratas");
            return null;
        }
    }
    public void print(){
        if (!isempty()){
            System.out.println("Daftar Surat Izin: ");
            for (int i = top; i >= 0; i--){
                System.out.println("ID Surat: " + stack[i].id_surat + ", Nama Mahasiswa: " + stack[i].nama_mahasiswa + ", Kelas: " + stack[i].kelas + ", Jenis Izin: " + stack[i].jenis_izin + ", Durasi: " + stack[i].durasi);
            }
        } else {
            System.out.println("Stack Kosong! tidak ada surat izin yang dapat ditampilkan");
        }
    }
}
