package workshop;

public class q7 {

    public static void main(String[] args) {

        NamePiyush name = new NamePiyush("Piyush", "Rouniyar");

        PiyushCompetitor c =
            new AdvancedCompetitor(101, name, "Nepal");

        System.out.println("Overall Score: " + c.getOverallScore());

        ((AdvancedCompetitor) c).extraTraining();
    }
}