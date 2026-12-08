package Queue;

public class Main {
    public static void main(String[] args) {
        Queue<Kunden> Kunden = new Queue<>();
        Kunden.enqueue(new Kunden(1, "Alice"));
        Kunden.enqueue(new Kunden(2, "Bob"));
        Kunden.enqueue(new Kunden(3, "Charlie"));
        System.out.println("Anzahl der wartenden Kunden: " + Kunden.anzhalWartende());
        Kunden.alleAusgeben();
        System.out.println("Kunde an der Spitze der Warteschlange: " + Kunden.front());
        Kunden.dequeue();
        System.out.println("Anzahl der wartenden Kunden nach dem Dequeue: " + Kunden.anzhalWartende());
    }    
}
