package Package;

import java.util.ArrayList;

public class Author {

    //Class attributes.
    private String name;
    private ArrayList<Title>titles = new ArrayList<>();

    //Constructor.
    public Author(String name) {
        this.name = name;
    }

    //Metoder.

    public void addTitle(Title title){
        titles.add(title);
    }

    public double calculateRoyalties() { //Fungerer ved at køre et for-each loop igennem titles arrayet med et kald på metoden calculateRoyalty for hvert element.
        double sum = 0;
        for(Title e : titles){
            sum+=e.calculateRoyalty();
        }
        return sum;
    }

    public String getName() {
        return name;
    }
}
