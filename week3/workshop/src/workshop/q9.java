package workshop;

public class q9 {

    public static void main(String[] args) {

        EsportsCompetitor esports = new EsportsCompetitor();

        // Upcasting
        Competitor competitor = esports;

        System.out.println("Upcasting successful.");

        // Safe downcasting
        if (competitor instanceof EsportsCompetitor) {

            EsportsCompetitor e =
                (EsportsCompetitor) competitor;

            e.getGamePlayed();
        }
    }
}