package Stack;

public class münzenSortieren{
    Stack<Muenze> s1 = new Stack();
    Stack<Muenze> s2 = new Stack();
    Stack<Muenze> s5 = new Stack();
    Stack<Muenze> s10 = new Stack();
    Stack<Muenze> s20 = new Stack();
    Stack<Muenze> s50 = new Stack();
    Stack<Muenze> unsortiert = new Stack();
    Stack<Muenze> sortiert = new Stack();

    public münzenSortieren(){
        int[] werte = {1,2,5,10,20,50};
        java.util.Random rand = new java.util.Random();
        for(int i = 0; i < 10; i++){
            int zufall = rand.nextInt(werte.length);
            int wert = werte[zufall];
            unsortiert.push(new Muenze(werte[zufall]));
        }
    }
    public String sortiereAufStapel(){
        while(!unsortiert.isEmpty()){
            Muenze m = unsortiert.top();
            unsortiert.pop();
            if(m.getWert() == 1){
                s1.push(m);
            } else if(m.getWert() == 2){
                s2.push(m);
            } else if(m.getWert() == 5){
                s5.push(m);
            } else if(m.getWert() == 10){
                s10.push(m);
            } else if(m.getWert() == 20){
                s20.push(m);
            } else if(m.getWert() == 50){
                s50.push(m);
            }
        }
        return "sortiert";
    }
    public void alleAufEinen(){
        while(!s1.isEmpty()){
            sortiert.push(s1.top());
            s1.pop();
        }
        while(!s2.isEmpty()){
            sortiert.push(s2.top());
            s2.pop();
        }
        while(!s5.isEmpty()){
            sortiert.push(s5.top());
            s5.pop();
        }
        while(!s10.isEmpty()){
            sortiert.push(s10.top());
            s10.pop();
        }
        while(!s20.isEmpty()){
            sortiert.push(s20.top());
            s20.pop();
        }
        while(!s50.isEmpty()){
            sortiert.push(s50.top());
            s50.pop();
        }
    }
    public void getsortiertWert(){
       while(!sortiert.isEmpty()){
            Muenze m = sortiert.top();
            sortiert.pop();
            System.out.println(m.getWert());
        }
    }
    
    
}