package workshop;

public class q10 {

    public static void main(String[] args) {

        Competitor competitor = new ArcheryCompetitor();

        try {

            EsportsCompetitor esports =
                (EsportsCompetitor) competitor;

            esports.getGamePlayed();

        } catch (ClassCastException e) {

            System.out.println("Invalid downcasting!");
            System.out.println("ArcheryCompetitor cannot be converted into EsportsCompetitor.");
        }
    }
}