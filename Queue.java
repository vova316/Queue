import java.util.EmptyStackException;

public class Queue<E> {
    private Object[] a;
    private int size;
    private int initialCapacity;
    public Queue() {
        this(8);
    }

    public Queue(int initialCapacity) {
        this.a = new Object[initialCapacity];
        this.size = 0;
        this.initialCapacity = initialCapacity;
        if(initialCapacity < 1){
            throw new IndexOutOfBoundsException("Размер очереди должен быть больше 0");
        }
    }
    public int size(){
        return this.size;
    }

    public void clear(){
        this.a = new Object[this.initialCapacity];
        this.size = 0;
    }

    public  boolean IsEmpty(){
        return this.size == 0;
    }
    public String toString(){
        if(this.IsEmpty()){return "[]";}
        else{
            String s = "[";
            for(int i = 0; i < this.size; i++) {
                s += a[i].toString();
                if (i == this.size - 1) {
                    s += "]";
                } else {
                    s += ", ";
                }
            }
            return s;
        }
    }
    public boolean ShrinkIsNeeded(){
        if((int)(initialCapacity * 0.5) >= this.size){
            return true;
        }
        else{return false;}
    }

    public void add(E e) {
        if (this.size < this.initialCapacity) {
            a[this.size++] = e;
        }
        else {throw new IndexOutOfBoundsException("Ле брат очередь полна!");}
    }
    public void offer(E e){
        if(this.size < this.initialCapacity){
            a[this.size++]  = e;}
        else{
            initialCapacity *= 2;
            Object[] a_1 = new Object[initialCapacity];
            for (int i =0 ; i < size; i++){
                a_1[i] = this.a[i];
            }
            this.a = a_1;
        }
    }
    public E poll(){
        if (this.size > 0){
            Object[] a1 = new Object[this.initialCapacity];
            E popElement = (E) a[0];
            for (int i = 0; i < this.size - 1; i++){
                a1[i] = a[i + 1];
            }
            size--;
            this.a = a1;
            return popElement;
        }
        else{throw new EmptyStackException();}

    }
    public void remove(){
        this.poll();
    }
}



