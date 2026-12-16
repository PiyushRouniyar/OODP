package workshop;

import java.util.ArrayList;

public class q8 {

    public static void main(String[] args) {

        ArrayList<Competitor> competitors = new ArrayList<>();

        competitors.add(new ArcheryCompetitor());
        competitors.add(new EsportsCompetitor());
        competitors.add(new ShootingCompetitor());

        for (Competitor c : competitors) {

            if (c instanceof ArcheryCompetitor) {

                ArcheryCompetitor a = (ArcheryCompetitor) c;
                a.displayBowType();

            } else if (c instanceof EsportsCompetitor) {

                EsportsCompetitor e = (EsportsCompetitor) c;
                e.getGamePlayed();

            } else if (c instanceof ShootingCompetitor) {

                ShootingCompetitor s = (ShootingCompetitor) c;
                s.displayShootingCategory();
            }
        }
    }
}