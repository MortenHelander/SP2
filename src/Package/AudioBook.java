package Package;

public class AudioBook extends Title{
    private int durationInMinutes;
    private int copies;

    public AudioBook(String title, String litteratureType, int copies, int durationInMinutes) {
        super(title, litteratureType);
        this.copies = copies;
        this.durationInMinutes = durationInMinutes;
    }

    protected double calculatePoints() { //Returnerer den samlede mængde point, ved at udregne minutpris*type*antal kopier.
        double minutePrice = durationInMinutes*0.5;
        return minutePrice*convertLitteratureType()*copies;
    }

}
