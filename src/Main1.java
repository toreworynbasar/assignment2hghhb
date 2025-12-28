public class Main1 {
    public static void main (String[] args) {
        Sport football = new Sport("Football", "Team sport");
        Sport mma = new Sport("MMA", "Individual sport");

        Athlete ProAthlete = new ProfessionalAthlete("Zeyin", 19, "Football", 1800000, "ProSportManagment" );
        Athlete AmaAthlete = new AmateurAthlete("Nursultan", 20, "MMA", "№7 IT School");

        SportsClub club = new SportsClub("Furia");

        club.addAthlete(ProAthlete);
        club.addAthlete(AmaAthlete);

        System.out.println("All Athletes");
        club.displayAllAthletes();

        System.out.println("Search: Zeyin");
        club.searchAthleteByName("Zeyin");

        System.out.println("Search: Nursultan");
        club.searchAthleteByName("Nursultan");

        System.out.println("Search: Daulet");
        club.searchAthleteByName("Daulet"); // Not found
    }
}

