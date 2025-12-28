public class AmateurAthlete extends Athlete {
    private String schoolName;

    public AmateurAthlete(String name, int age, String sport, String schoolName) {
        super(name, age, sport);
        this.schoolName = schoolName;
    }
    @Override
    public String getDetails() {
        return "Amateur Athlete: " + getName() + ", School: " + schoolName;
    }
    @Override
    public String toString() {
        return super.toString() + ", schoolName='" + schoolName + "'";
    }
}