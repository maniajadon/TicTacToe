package Queue;

public class Main {
    public static void main(String[] args) {
        Queue<Integer> Kunden = new Queue<>();
        Kunden.enqueue(1);
        Kunden.enqueue(2);
        Kunden.enqueue(3);
        System.out.println(Kunden.front());
        Kunden.dequeue();
        System.out.println(Kunden.front()); 
    }    
}
