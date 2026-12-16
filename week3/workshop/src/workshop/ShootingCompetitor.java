package workshop;

public class ShootingCompetitor extends Competitor {

    @Override
    public double getOverallScore() {
        return 92.0;
    }

    @Override
    public void getFullDetails() {
        System.out.println("Sport: Shooting");
        System.out.println("Overall Score: " + getOverallScore());
        System.out.println("Category: Rifle Shooting");
    }
    public void displayShootingCategory() {
        System.out.println("Category: Rifle Shooting");
    }
}