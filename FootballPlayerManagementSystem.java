// Abstract Class banalam 
abstract class FootballPlayer {
    protected String name;
    protected int goals;
    private double monthlySalary; // Confidential

    // Constructor 
    public FootballPlayer(String name, int goals, double monthlySalary) {
        this.name = name;
        this.goals = goals;
        this.monthlySalary = monthlySalary;
    }

    // Abstract method to calculate goal rate
    public abstract double calculateGoalRate(int matchesPlayed);

    // Method to display player info 
    public void displayInfo(String league, int matchesPlayed) {
        System.out.println("Player Name: " + name);
        System.out.println("League: " + league);
        System.out.println("Goals Scored: " + goals);
        System.out.printf("Goal Rate: %.2f\n", calculateGoalRate(matchesPlayed));
        System.out.println("-----------------------------------");
    }
}

// Subclass for La Liga
class LaLigaPlayer extends FootballPlayer {

    public LaLigaPlayer(String name, int goals, double monthlySalary) {
        super(name, goals, monthlySalary);
    }

    @Override
    public double calculateGoalRate(int matchesPlayed) {
        return (double) goals / matchesPlayed;
    }
}

// Subclass for Premier League
class PremierLeaguePlayer extends FootballPlayer {

    public PremierLeaguePlayer(String name, int goals, double monthlySalary) {
        super(name, goals, monthlySalary);
    }

    @Override
    public double calculateGoalRate(int matchesPlayed) {
        return (double) goals / matchesPlayed;
    }
}

// Main Class
public class FootballPlayerManagementSystem {

    public static void main(String[] args) {

        // Creating Messi (LaLiga)
        LaLigaPlayer messi = new LaLigaPlayer("Lionel Messi", 30, 5000000);

        // Creating Ronaldo (Premier League)
        PremierLeaguePlayer ronaldo = new PremierLeaguePlayer("Cristiano Ronaldo", 25, 4500000);

        // Displaying Information
        messi.displayInfo("LaLiga", 35);
        ronaldo.displayInfo("Premier League", 30);
    }
}