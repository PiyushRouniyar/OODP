
package workshop;

public class q5 {

    public static void main(String[] args) {

        ArcheryCompetitor archery = new ArcheryCompetitor();

        Competitor competitor = archery;

        System.out.println("Overall Score: " + competitor.getOverallScore());

        competitor.getFullDetails();
        
        //competitor.displayBowType();
       
    }
}
