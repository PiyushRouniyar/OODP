package workshop;

public class ArcheryCompetitor extends Competitor {

    @Override
    public double getOverallScore() {
        return 95.5;
    }

    @Override
    public void getFullDetails() {
        System.out.println("Sport: Archery");
        System.out.println("Overall Score: " + getOverallScore());
        System.out.println("Bow Type: Recurve Bow");
    }

    public void displayBowType() {
        System.out.println("Bow Type: Recurve Bow");
    }
}