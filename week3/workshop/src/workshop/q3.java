package workshop;

public class q3 {

    public static void main(String[] args) {

        NamePiyush name = new NamePiyush("Piyush", "Rouniyar");

        PiyushCompetitor c = new AdvancedCompetitor(
            101, name, "Nepal"
        );

        System.out.println("Subclass Overall Score: " + c.getOverallScore());

        double[] scores = {80, 90, 100};

        System.out.println("Average Score: " +
            c.getOverallScore(scores));

        double[] weights = {1, 2, 3};

        System.out.println("Weighted Average: " +
            c.getOverallScore(scores, weights));
    }
}