public class StackKonversi1 {
    int[] stack;
    int top;
    int size;

    public StackKonversi1(){

    }

    public void StackKonversi1(int size){
        this.size = size;
        stack = new int[size];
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

    public void push(int nilai){
        if (!isfull()){
            top++;
            stack[top] = nilai;
        } else {
            System.out.println("Stack Penuh! tidak bisa menambahkan lagi ");
        }
    }

    public int pop(){
        if (!isempty()){
            int nilai = stack[top];
            top--;
            return nilai;
        } else {
            System.out.println("Stack Kosong! tidak bisa menghapus lagi");
            return -1; // Return a sentinel value to indicate an error
        }
    }

    public int peek(){
        if (!isempty()){
            return stack[top];
        } else {
            System.out.println("Stack Kosong! tidak bisa melihat elemen teratas");
            return -1; 
        }
    }
}