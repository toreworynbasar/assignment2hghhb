import java.util.Objects;

public abstract class Athlete {
    private String name;
    private int age;
    private String sport;

    public Athlete(String name, int age, String sport) {
        this.name = name;
        this.age = age;
        this.sport = sport;
    }
    public String getName() {return name;}
    public int getAge() {return age;}
    public String getSport() {return sport;}

    public abstract String getDetails();

    @Override
    public String toString() {
        return "Athlete {name=" + name + ", age=" + age + ", sport=" + sport + "}";
    }
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Athlete))
            return false;
        Athlete athlete = (Athlete) o;
        return age == athlete.age && sport.equals(athlete.sport);
    }
    @Override
    public int hashCode() {
        return name.hashCode() + age;
    }
}