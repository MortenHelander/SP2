package Package;

public class PrintedBook extends Title{
    private int pages;
    private int copies;


    public PrintedBook(String title, String litteratureType, int copies, int pages) {
        super(title, litteratureType);
        this.pages = pages;
        this.copies = copies;
    }

    protected double calculatePoints() { //Returner den udregnede samlede mængde point, sider*litteraturtype*antal kopier.
        return pages*convertLitteratureType()*copies;
    }

}
