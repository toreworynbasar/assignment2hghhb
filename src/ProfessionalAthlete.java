public class ProfessionalAthlete extends Athlete {
            private double salary;
            private String agent;

            public ProfessionalAthlete(String name, int age, String sport, double salary, String agent) {
                super(name, age, sport);
                this.salary = salary;
                this.agent = agent;
    }
    @Override
    public String getDetails() {
        return "Professional Athlete: " + getName() + ", Salary=" + salary + ", Agent=" + agent;
    }
    @Override
    public String toString() {
        return super.toString() + ", salary=" + salary + ", agent='" + agent + "'";
    }
}