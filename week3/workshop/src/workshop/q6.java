package workshop;

import java.util.ArrayList;

public class q6 {

    public static void main(String[] args) {

        ArrayList<Competitor> competitors = new ArrayList<>();

        Competitor c1 = new ArcheryCompetitor();
        Competitor c2 = new EsportsCompetitor();
        Competitor c3 = new ShootingCompetitor();

        competitors.add(c1);
        competitors.add(c2);
        competitors.add(c3);

        for (Competitor c : competitors) {

            c.getFullDetails();

            System.out.println("--------------------");
        }
    }
}