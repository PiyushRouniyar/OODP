
package workshop;

class NamePiyush {

    private String firstName;
    private String lastName;

    public NamePiyush(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}

class PiyushCompetitor {

    private final int competitorID;
    private NamePiyush name;
    private String level;
    private String country;

    public PiyushCompetitor(int competitorID, NamePiyush name, String level, String country) {

        if (competitorID < 0) {
            throw new IllegalArgumentException("Competitor ID cannot be negative!");
        }

        this.competitorID = competitorID;
        this.name = name;
        setLevel(level);
        this.country = country;
    }

    public int getCompetitorID() {
        return competitorID;
    }

    public NamePiyush getName() {
        return name;
    }

    public void setName(NamePiyush name) {
        this.name = name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        if (level != null && (level.equals("Beginner") ||
            level.equals("Intermediate") ||
            level.equals("Advanced"))) {

            this.level = level;

        } else {
            System.out.println("Invalid Level!");
        }
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getOverallScore() {
        return 85.5;
    }

    public double getOverallScore(double[] scores) {

        double total = 0;

        for (double score : scores) {
            total += score;
        }

        return total / scores.length;
    }

    public double getOverallScore(double[] scores, double[] weights) {

        if (scores.length == 0 || scores.length != weights.length) {
            throw new IllegalArgumentException("Invalid scores or weights!");
        }

        double total = 0;
        double totalWeight = 0;

        for (int i = 0; i < scores.length; i++) {
            total += scores[i] * weights[i];
            totalWeight += weights[i];
        }

        if (totalWeight == 0) {
            throw new IllegalArgumentException("Total weight cannot be zero!");
        }

        return total / totalWeight;
    }

    public void displayDetails() {
        System.out.println("Competitor ID: " + competitorID);
        System.out.println("Name: " + name.getFullName());
        System.out.println("Level: " + level);
        System.out.println("Country: " + country);
        System.out.println("Overall Score: " + getOverallScore());
    }
}

public class q1 {

    public static void main(String[] args) {

        NamePiyush name = new NamePiyush("Piyush", "Rouniyar");

        PiyushCompetitor competitor =
            new PiyushCompetitor(101, name, "Beginner", "Nepal");

        competitor.setLevel("Advanced");
        competitor.setLevel("Expert");

        System.out.println("\nFinal Details:");
        competitor.displayDetails();

        double[] scores = {80, 90, 100};
        double[] weights = {1, 2, 3};

        System.out.println("\nAverage Score: " +
            competitor.getOverallScore(scores));

        System.out.println("Weighted Average: " +
            competitor.getOverallScore(scores, weights));
    }
}
