import java.util.Scanner;

public class Spiel {
    char[][]feld = new char[3][3];
    private int spieler = 2;
    private boolean stimmt = false;
    private boolean alleine = false;
    private boolean a = false;
    private boolean b = false;
    private int reihe;
    private int spalte;

    public Spiel (int spieler, int runden){
        Scanner S1 = new Scanner(System.in);
            System.out.println("Spielst du alleine? (ja/nein)");
            String antwort = S1.nextLine();
            if(antwort.equals("ja")){
                alleine = true;
            }
        this.spieler = spieler;
        for(int x = 0; x < feld.length ; x++){
            for (int y = 0; y < feld.length ; y++){
                feld[x][y]= '?';
            }
        }
    }
    public void Ausgabe(){
        System.out.println(feld[0][0] + " | " + feld[1][0] + " | " + feld[2][0]);
        System.out.println(feld[0][1] + " | " + feld[1][1] + " | " + feld[2][1]);
        System.out.println(feld[0][2] + " | " + feld[1][2] + " | " + feld[2][2]);
    } 
    public void play(){
        spieler = 1;
        stimmt =  false;
        
        
        Scanner s = new Scanner (System.in);
            while( gewonnen() == 0 ){
                if(alleine == false){
                    System.out.println("Spieler" + spieler+", du bist dran");
                }
                do {
                    while(a == false && (spieler ==1 || spieler == 2)){
                        System.out.println("Spalte?");
                        reihe = Integer.parseInt(s.nextLine());
                        if(reihe == 1){
                            reihe = 0;
                        }
                        if(reihe == 2){
                            reihe = 1;
                        }
                        if(reihe == 3){
                            reihe = 2;
                        }
                        if(reihe < 0 || reihe > 2){
                            System.out.println("Bitte eine Zahl zwischen 1 und 3 eingeben");
                        }
                        else{
                            a = true;
                            break;
                        }
                    }               
                    while(b == false && (spieler ==1 || spieler == 2)){
                        System.out.println("Reihe?");
                        spalte = Integer.parseInt(s.nextLine());
                        if(spalte == 1){
                            spalte = 0;
                            }                            
                        if(spalte == 2){
                            spalte = 1;
                        }
                        if(spalte == 3){
                            spalte = 2;
                        }
                        if(spalte < 0 || spalte > 2){
                            System.out.println("Bitte eine Zahl zwischen 1 und 3 eingeben");
                        }
                        else{
                            b = true;
                            break;
                        } 
                    }  
                    if(alleine == true && spieler == 3){
                        System.out.println("Computer ist dran");
                        computer();
                        spieler = 4;
                        
                    }
                    if(feld[reihe][spalte] != '?'){
                        System.out.println("Dieses Feld ist schon belegt");
                        Ausgabe();
                        
                        a = false;
                        b = false;
                    }
                    else if(feld[reihe][spalte] == '?'){
                        if(spieler == 1){
                            feld[reihe][spalte]='o';    
                            if(alleine == false){
                                spieler = 2;
                            }
                            else{
                                spieler = 3;
                            }
                        }
                        else {
                            feld[reihe][spalte] = 'x';
                            spieler = 1;
                        }
                        a = false;
                        b = false;
                        Ausgabe();
                        stimmt = true;
                        break;
                        }
                    }
                while(stimmt == false);
                
               
            }
        if (gewonnen() == 1){
            if(alleine == true){
                System.out.println("Das Spiel ist zu Ende");
                System.out.println("Der Computer hat gewonnen");
            }
            else{
                System.out.println("Das Spiel ist zu Ende");
                System.out.println("Spieler 2 hat gewonnen");
        }
        }
        if (gewonnen() == 2){
            System.out.println("Das Spiel ist zu Ende");
            System.out.println("Spieler 1 hat gewonnen");
            }
        if (gewonnen() == 3){
            System.out.println("Das Spiel ist zu Ende");
            System.out.println("Unentschieden");
        }

    }
    public int gewonnen(){
        if (feld[0][0]== 'x' && feld[0][1] == 'x' && feld[0][2]== 'x' ){
            return 1;
        }
        else if (feld[1][0]== 'x' && feld[1][1] == 'x' && feld[1][2]== 'x' ){
            return 1;
        }
        else if (feld[2][0]== 'x' && feld[2][1] == 'x' && feld[2][2]== 'x' ){
            return 1;
        }
        else if (feld[0][0]== 'x' && feld[1][0] == 'x' && feld[2][0]== 'x' ){
            return 1;
        }
        else if (feld[0][1]== 'x' && feld[1][1] == 'x' && feld[2][1]== 'x' ){
            return 1;
        }
        else if (feld[0][2]== 'x' && feld[1][2] == 'x' && feld[2][2]== 'x' ){
            return 1;
        }
        else if (feld[0][0]== 'x' && feld[1][1] == 'x' && feld[2][2]== 'x' ){
            return 1;
        }
        else if (feld[0][2]== 'x' && feld[1][1] == 'x' && feld[2][0]== 'x' ){
            return 1;
        }

        //Sieg für o

        if (feld[0][0]== 'o' && feld[0][1] == 'o' && feld[0][2]== 'o' ){
            return 2;
        }
        else if (feld[1][0]== 'o' && feld[1][1] == 'o' && feld[1][2]== 'o' ){
            return 2;
        }
        else if (feld[2][0]== 'o' && feld[2][1] == 'o' && feld[2][2]== 'o' ){
            return 2;
        }
        else if (feld[0][0]== 'o' && feld[1][0] == 'o' && feld[2][0]== 'o' ){
            return 2;
        }
        else if (feld[0][1]== 'o' && feld[1][1] == 'o' && feld[2][1]== 'o' ){
            return 2;
        }
        else if (feld[0][2]== 'o' && feld[1][2] == 'o' && feld[2][2]== 'o' ){
            return 2;
        }
         else if (feld[0][0]== 'o' && feld[1][1] == 'o' && feld[2][2]== 'o' ){
            return 2;
        }
        else if (feld[0][2]== 'o' && feld[1][1] == 'o' && feld[2][0]== 'o' ){
            return 2;
        }
        else if(feld[0][0] != '?' && feld[0][1] != '?' && feld[0][2] != '?' && feld[1][0] != '?' && feld[1][1] != '?' && feld[1][2] != '?' && feld[2][0] != '?' && feld[2][1] != '?' && feld[2][2] != '?'){
            return 3;
        }
        else{
            return 0;
        }
    }
    public void computer(){
        if(alleine == true){
            if(feld[0][0]== 'o' && feld[0][1] == 'o' && feld[0][2]== '?'){
                reihe = 0;
                spalte = 2;
            }
            else if(feld[0][0]== 'o' && feld[0][1] == '?' && feld[0][2]== 'o'){
                reihe = 0;
                spalte = 1;
            }
            else if(feld[0][0]== '?' && feld[0][1] == 'o' && feld[0][2]== 'o'){
                reihe = 0;
                spalte = 0;

            }
            else if(feld[1][0]== 'o' && feld[1][1] == 'o' && feld[1][2]== '?' ){
                reihe = 1;
                spalte = 2;
            }
            else if(feld[1][0]== 'o' && feld[1][1] == '?' && feld[1][2]== 'o'){
                reihe = 1;
                spalte = 1;
            }
            else if(feld[1][0]== '?' && feld[1][1] == 'o' && feld[1][2]== 'o'){
                reihe = 1;
                spalte = 0;

            }
            else if(feld[2][0]== 'o' && feld[2][1] == 'o' && feld[2][2]== '?' ){
                reihe = 2;
                spalte = 2;
            }
            else if(feld[2][0]== 'o' && feld[2][1] == '?' && feld[2][2]== 'o'){
                reihe = 2;
                spalte = 1;
            }
            else if(feld[2][0]== '?' && feld[2][1] == 'o' && feld[2][2]== 'o'){
                reihe = 2;
                spalte = 0;
            }
            else if(feld[0][0]== 'o' && feld[1][0] == 'o' && feld[2][0]== '?' ){
                reihe = 2;
                spalte = 0;
            }
            else if(feld[0][0]== 'o' && feld[1][0] == '?' && feld[2][0]== 'o'){
                reihe = 1;
                spalte = 0;
            }
            else if(feld[0][0]== '?' && feld[1][0] == 'o' && feld[2][0]== 'o'){
                reihe = 0;
                spalte = 0;

            }
            else if(feld[0][1]== 'o' && feld[1][1] == 'o' && feld[2][1]== '?' ){
                reihe = 2;
                spalte = 1;
            }
            else if(feld[0][1]== 'o' && feld[1][1] == '?' && feld[2][1]== 'o'){
                reihe = 1;
                spalte = 1;
            }
            else if(feld[0][1]== '?' && feld[1][1] == 'o' && feld[2][1]== 'o'){
                reihe = 0;
                spalte = 1;

            }
            else if(feld[0][2]== 'o' && feld[1][2] == 'o' && feld[2][2]== '?' ){
                reihe = 2;
                spalte = 2;
            }
            else if(feld[0][2]== 'o' && feld[1][2] == '?' && feld[2][2]== 'o'){
                reihe = 1;
                spalte = 2;
            }
            else if(feld[0][2]== '?' && feld[1][2] == 'o' && feld[2][2]== 'o'){
                reihe = 0;
                spalte = 2;
            }
            else if(feld[0][0]== 'o' && feld[1][1] == 'o' && feld[2][2]== '?' ){
                reihe = 2;
                spalte = 2;
            }
            else if(feld[0][0]== 'o' && feld[1][1] == '?' && feld[2][2]== 'o'){
                reihe = 1;
                spalte = 1;
            }
            else if(feld[0][0]== '?' && feld[1][1] == 'o' && feld[2][2]== 'o'){
                reihe = 0;
                spalte = 0;

            }
            else if(feld[0][2]== 'o' && feld[1][1] == 'o' && feld[2][0]== '?' ){
                reihe = 2;
                spalte = 0;
            }
            else if(feld[0][2]== 'o' && feld[1][1] == '?' && feld[2][0]== 'o'){
                reihe = 1;
                spalte = 1;
            }
            else if(feld[0][2]== '?' && feld[1][1] == 'o' && feld[2][0]== 'o'){
                reihe = 0;
                spalte = 2;
            }   
            else if(feld[0][0] == '?' || feld[0][0] == 'x' && feld[0][1] == '?'  || feld[0][1] == 'x' && feld[0][2] == '?'|| feld[0][2] == 'x'){
                if(feld[0][0] == '?'){
                    reihe = 0;
                    spalte = 0;
                }
                else if(feld[0][2] == '?'){
                    reihe = 0;
                    spalte = 2;
                }
                else if(feld[0][1] == '?'){
                    reihe = 0;
                    spalte = 1;
                }
            }
            else if (feld[1][0]== '?' || feld[1][0] == 'x' && feld[1][1] == '?' || feld[1][1] == 'x' && feld[1][2]== '?' || feld[1][2] == 'x'){
                if(feld[1][0] == '?'){
                    reihe = 1;
                    spalte = 0;
                }
                else if(feld[1][2] == '?'){
                    reihe = 1;
                    spalte = 2;
                }
                else if(feld[1][1] == '?'){
                    reihe = 1;
                    spalte = 1;
                }
            }
            else if (feld[2][0]== '?' || feld[2][0] == 'x' && feld[2][1] == '?' || feld[2][1] == 'x' && feld[2][2]== '?' || feld[2][2] == 'x'){
                if(feld[2][0] == '?'){
                    reihe = 2;
                    spalte = 0;
                }
                else if(feld[2][2] == '?'){
                    reihe = 2;
                    spalte = 2;
                }
                else if(feld[2][1] == '?'){
                    reihe = 2;
                    spalte = 1;
                }
            }
            else if (feld[0][0]== '?' || feld[0][0] == 'x' && feld[1][0] == '?' || feld[1][0] == 'x' && feld[2][0]== '?' || feld[2][0] == 'x'){
                if(feld[0][0] == '?'){
                    reihe = 0;
                    spalte = 0  ;
                }
                else if(feld[2][0] == '?'){
                    reihe = 2;
                    spalte = 0;
                }
                else if(feld[1][0] == '?'){
                    reihe = 1;
                    spalte = 0;
                }
            }
            else if (feld[0][1]== '?' || feld[0][1] == 'x' && feld[1][1] == '?' || feld[1][1] == 'x' && feld[2][1]== '?' || feld[2][1] == 'x'){
                if(feld[0][1] == '?'){
                    reihe = 0;
                    spalte = 1;
                }
                else if(feld[2][1] == '?'){
                    reihe = 2;
                    spalte = 1;
                }
                else if(feld[1][1] == '?'){
                    reihe = 1;
                    spalte = 1;
                }
            }
            else if (feld[0][2]== '?' || feld[0][2] == 'x' && feld[1][2] == '?' || feld[1][2] == 'x' && feld[2][2]== '?' || feld[2][2] == 'x'){
                if(feld[0][2] == '?'){
                    reihe = 0;
                    spalte = 2;
                }
                else if(feld[2][2] == '?'){
                    reihe = 2;
                    spalte = 2;
                }
                else if(feld[1][2] == '?'){
                    reihe = 1;
                    spalte = 2;
                }
            }
            else if (feld[0][0]== '?' || feld[0][0] == 'x' && feld[1][1] == '?' || feld[1][1] == 'x' && feld[2][2]== '?' || feld[2][2] == 'x'){
                if(feld[0][0] == '?'){
                    reihe = 0;
                    spalte = 0;
                }
                else if(feld[2][2] == '?'){
                    reihe = 2;
                    spalte = 2;
                }
                else if(feld[1][1] == '?'){
                    reihe = 1;
                    spalte = 1;
                }
            }
            else if (feld[0][2]== '?' || feld[0][2] == 'x' && feld[1][1] == '?' || feld[1][1] == 'x' && feld[2][0]== '?' || feld[2][0] == 'x'){
                if(feld[0][2] == '?'){
                    reihe = 0;
                    spalte = 2;
                }
                else if(feld[2][0] == '?'){
                    reihe = 2;
                    spalte = 0;
                }
                else if(feld[1][1] == '?'){
                    reihe = 1;
                    spalte = 1;
                } 
            else{
                if(feld[0][0] == '?'){
                    reihe = 0;
                    spalte = 0;
                }
                else if(feld[0][1] == '?'){
                    reihe = 0;
                    spalte = 1;
                }
                else if(feld[0][2] == '?'){
                    reihe = 0;
                    spalte = 2;
                }
                else if(feld[1][0] == '?'){
                    reihe = 1;
                    spalte = 0;
                }
                else if(feld[1][1] == '?'){
                    reihe = 1;
                    spalte = 1;
                }
                else if(feld[1][2] == '?'){
                    reihe = 1;
                    spalte = 2;
                }
                else if(feld[2][0] == '?'){
                    reihe = 2;
                    spalte = 0;
                }
                else if(feld[2][1] == '?'){
                    reihe = 2;
                    spalte = 1;
                }
                else if(feld[2][2] == '?'){
                    reihe = 2;
                    spalte = 2;
                }
            }
        }

    }
    
}
}
 