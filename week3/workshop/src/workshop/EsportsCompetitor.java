package workshop;

public class EsportsCompetitor extends Competitor {

    @Override
    public double getOverallScore() {
        return 88.5;
    }

    @Override
    public void getFullDetails() {
        System.out.println("Sport: Esports");
        System.out.println("Overall Score: " + getOverallScore());
        System.out.println("Game: PUBG");
    }
    public void getGamePlayed() {
        System.out.println("Game Played: PUBG");
    }
}