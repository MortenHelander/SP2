package Package;

public class LibraryRoyaltyCalculator {
    public static void main(String[] args) {
        //Create authors.
        Author tove = new Author("Tove Ditlevsen");

        //Create book titles.
        AudioBook blinkendeLygter = new AudioBook("Blinkende lygter", "SKØN", 140, 192);
        PrintedBook barndommensGade = new PrintedBook("Barndommens Gade", "SKØN", 140, 166);
        //PrintedBook ungdom = new PrintedBook("Ungdom", "FAG", 400, 620);

        //Add book titles to author.
        tove.addTitle(blinkendeLygter);
        tove.addTitle(barndommensGade);
        //tove.addTitle(ungdom);

        //Print.
        System.out.printf("Author: %s, Royalties: %skr.", tove.getName(), String.format(java.util.Locale.US, "%.2f", tove.calculateRoyalties()));
    }
}
