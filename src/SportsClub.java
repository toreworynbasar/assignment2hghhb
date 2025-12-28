import java.util.*;
import java.util.stream.Collectors;
public class SportsClub {
    private  String clubName;
    private List<Athlete> athletes;
    public SportsClub(String clubName){
        this.clubName = clubName;
        this.athletes = new ArrayList<>();
    }
    public void addAthlete(Athlete athlete){
        this.athletes.add(athlete);
    }
    public void displayAllAthletes(){
        System.out.println("Club: " + clubName);
        for (Athlete athlete: athletes){
            System.out.println(athlete.getDetails());
        }
    }
    public void searchAthleteByName(String name) {
        boolean found = false;
        for (Athlete a : athletes) {
            if (a.getName().equalsIgnoreCase(name)) {
                System.out.println("Found: " + a.getDetails());
                found = true;
            }
        }
        if (!found) {
            System.out.println("An athlete with this name couldn't be found.");
        }
    }
}
