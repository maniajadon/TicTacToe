package Stack;

public class Gallerie {
    private String name;
    private Stack<Picture> pictures;

    public Gallerie(String pName){
        this.name = pName;
        this.pictures = new Stack<Picture>();
    }


    public void add(String pdate, String pSymbol){
        Picture picture = new Picture(pdate, pSymbol);
        pictures.push(picture);
    }

    public void showNewest(){
        if(!pictures.isEmpty()){
            Picture picture = pictures.top();
            System.out.println("Neuestes Bild: " + picture.getDate() + " " + picture.getSymbol());
        } else {
            System.out.println("Keine Bilder vorhanden.");
        }
    }
    public void showAll(){
        System.out.println("Bilder in der Gallerie " + name + ":");
        while(!pictures.isEmpty()){
            Picture picture = pictures.top();
            System.out.println(picture.getDate() + " " + picture.getSymbol());
            pictures.pop();
        }
    }

}
