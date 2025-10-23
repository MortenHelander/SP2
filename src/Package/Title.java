package Package;

public abstract class Title {
    private String title;
    protected String litteratureType;
    private static final double RATE =0.067574;

    public Title(String title, String litteratureType) {
        this.title = title;
        this.litteratureType = litteratureType;
    }

    public double calculateRoyalty(){ //Returner den udregnede kroner værdi ved at gange samlede point med den faste rate.
        return calculatePoints()*RATE;
    }

    protected abstract double calculatePoints();

    protected double convertLitteratureType(){ //Switch case der giver titlen en talværdi alt efter hvilken type.
        switch (litteratureType) {
            case "BI", "TE":
                return 3;

            case "LYRIK":
                return 6;

            case "SKØN":
                return 1.7;

            case "FAG":
                return 1;

            default:
                return 0;
        }
        }
}
