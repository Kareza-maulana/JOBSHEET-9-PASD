public class StackTugasMahasiswa {
    mahasiswa09[] stack;
    int top;
    int size;
    public StackTugasMahasiswa(){

    }

    public void StackTugasMahasiswa09(int size){
       this.size = size;
       stack = new mahasiswa09[size];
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

    public void push(mahasiswa09 mhs){
        if (!isfull()){
            top++;
            stack[top] = mhs;
        } else {
            System.out.println("Stack Penuh! tidka bisa menambahkan lagi ");
        }
    }

    public mahasiswa09 pop(){
        if (!isempty()){
            mahasiswa09 mhs = stack[top];
            top--;
            return mhs;
        } else {
            System.out.println("Stack Kosong! tidak bisa menghapus lagi");
            return null;
        }
    }
    public mahasiswa09 peek(){
        if (!isempty()){
            return stack[top];
        } else {
            System.out.println("Stack Kosong! tidak bisa melihat elemen teratas");
            return null;
        }


    }

    public void print(){
        for (int i= 0 ; i<=top ; i++){
            System.out.println(stack[i].nama + " " + stack[i].NIM + " " + stack[i].nilai);
        }
        System.out.println();
    }

    public String KonversiDesimalKeBiner(int nilai ){
        StackKonversi1 Stack = new StackKonversi1();
        while(nilai > 0 ){
            int sisa = nilai % 2;
            Stack.push(sisa);
            nilai = nilai / 2;
        }
        String Biner = new String();
        while (!Stack.isempty()){
            Biner = Biner + Stack.pop();
        }
        return Biner;
    }
}

