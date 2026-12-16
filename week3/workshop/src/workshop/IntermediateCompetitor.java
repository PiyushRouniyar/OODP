package workshop;

public class IntermediateCompetitor extends PiyushCompetitor {

    public IntermediateCompetitor(int id, NamePiyush name, String country) {
        super(id, name, "Intermediate", country);
    }

    @Override
    public double getOverallScore() {
        return 75.0;
    }
}