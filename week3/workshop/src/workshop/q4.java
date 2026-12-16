
package workshop;

public class q4 {

    public static void main(String[] args) {

        NamePiyush name = new NamePiyush("Piyush", "Rouniyar");

        PiyushCompetitor competitor =
            new PiyushCompetitor(101, name, "Advanced", "Nepal");

        System.out.println("Competitor ID: " + competitor.getCompetitorID());
        
        //competitor.competitorID = 102;

        
    }
}
