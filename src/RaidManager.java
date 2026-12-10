import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

public final class RaidManager {

    private RaidManager() {
    }

    private static void outputMainMenu(SimpleWriter out) {
        out.println("===Rain Manager===");
        out.println("1. Add Player");
        out.println("2. Remove Player");
        out.println("3. Display Roster");
        out.println("4. Filter by Role");
        out.println("5. Replace Raider");
        out.println("6. Assess Raid");
        out.println("7. Exit");
        out.print("Selection: ");
    }

    /**
     * me when i last minmute
     * 
     * @param roster
     * @param in
     * @param out
     */
    private static void addPlayer(RaidRoster roster, SimpleReader in,
            SimpleWriter out) {
        out.println("Enter the Name of Raider");
        String name = in.nextLine();

        out.println("Pick their Role");
        out.println("===============");
        out.println("1.) DPS");
        out.println("2.) HEALS");
        out.println("3.) TANK");

    }

    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        RaidRoster roster = new RaidRoster1L();

        // Program implementation goes here.

        in.close();
        out.close();
    }
}