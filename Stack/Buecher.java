package Stack;

public class Buecher {

    public static void main (String[] args){
        Stack <String> Buecher = new Stack<String>();
        Buecher.push("Harry Potter"); 

        System.out.println(Buecher.top());
        
        Buecher.push("tintenherz");

        System.out.println(Buecher.top());

        Buecher.push("Eragon");

        System.out.println(Buecher.top());

        Buecher.pop();
        System.out.println(Buecher.top());

        Buecher.push("Momo");

        System.out.println(Buecher.top());

        Buecher.pop();

        System.out.println(Buecher.top());

        Buecher.pop();

        System.out.println(Buecher.top());

        Buecher.pop();
        
        System.out.println(Buecher.top());

    }
}
