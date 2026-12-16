package workshop;

public class BeginnerCompetitor extends PiyushCompetitor {

    public BeginnerCompetitor(int id, NamePiyush name, String country) {
        super(id, name, "Beginner", country);
    }

    @Override
    public double getOverallScore() {
        return 50.0;
    }
}