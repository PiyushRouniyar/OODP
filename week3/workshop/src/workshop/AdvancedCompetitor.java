package workshop;

public class AdvancedCompetitor extends PiyushCompetitor {

    public AdvancedCompetitor(int id, NamePiyush name, String country) {
        super(id, name, "Advanced", country);
    }

    @Override
    public double getOverallScore() {
        return 95.0;
    }

    public void extraTraining() {
        System.out.println("Advanced competitor is doing extra training.");
    }
}