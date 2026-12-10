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

    private static boolean playerExists(RaidRoster roster, String name) {
        boolean found = false;

        for (Raider player : roster.getRaiders()) {
            if (player.name().equals(name)) {
                found = true;
            }
        }

        return found;
    }

    private static Raider.Role selectRole(SimpleReader in, SimpleWriter out) {

        out.println("Pick their Role");
        out.println("===============");
        out.println("1.) DPS");
        out.println("2.) HEALS");
        out.println("3.) TANK");

        int x = in.nextInteger();
        Raider.Role result = Raider.Role.DPS;

        switch (x) {
            case 1:
                result = Raider.Role.DPS;
                break;
            case 2:
                result = Raider.Role.HEALER;
                break;
            case 3:
                result = Raider.Role.TANK;
                break;
            default:
                break;
        }

        return result;
    }

    private static Raider.PlayerClass selectClass(SimpleReader in,
            SimpleWriter out) {

        Raider.PlayerClass[] classes = Raider.PlayerClass.values();

        out.println("Pick their Class");
        out.println("===============");

        for (int i = 0; i < classes.length; i++) {
            out.println((i + 1) + ".) " + classes[i]);
        }

        int x = in.nextInteger();

        return classes[x - 1];
    }

    private static Raider.Spec selectSpec(Raider.PlayerClass playerClass,
            SimpleReader in, SimpleWriter out) {

        Raider.Spec[] available = new Raider.Spec[3];
        int count = 0;

        out.println("Pick their Specialization");
        out.println("========================");

        for (Raider.Spec spec : Raider.Spec.values()) {
            if (spec.readClass() == playerClass) {
                available[count] = spec;
                out.println((count + 1) + ".) " + spec);
                count++;
            }
        }

        int x = in.nextInteger();

        return available[x - 1];
    }

    private static void addPlayer(RaidRoster roster, SimpleReader in,
            SimpleWriter out) {

        out.println("Enter the Name of Raider");
        String name = in.nextLine();

        Raider.Role role = selectRole(in, out);
        Raider.PlayerClass playerClass = selectClass(in, out);
        Raider.Spec spec = selectSpec(playerClass, in, out);

        Raider player = new Raider(name, role, spec);

        roster.addRaider(player);

        out.println(name + " has been added to the roster.");
    }

    private static void removePlayer(RaidRoster roster, SimpleReader in,
            SimpleWriter out) {

        out.println("Enter the name of the player to remove:");
        String name = in.nextLine();

        if (playerExists(roster, name)) {
            roster.removeRaider(name);
            out.println(name + " has been removed.");
        } else {
            out.println("Player does not exist.");
        }
    }

    private static void displayRoster(RaidRoster roster, SimpleWriter out) {

        out.println("=== Current Roster ===");

        for (Raider player : roster.getRaiders()) {
            out.println(player.name() + " | " + player.role() + " | "
                    + player.spec());
        }

        out.println("Total Players: " + roster.raidSize());
    }

    private static void filterByRole(RaidRoster roster, SimpleReader in,
            SimpleWriter out) {

        Raider.Role role = selectRole(in, out);

        out.println("=== " + role + " ===");

        for (Raider player : roster.listByRole(role)) {
            out.println(player.name() + " | " + player.spec());
        }
    }

    private static void replacePlayer(RaidRoster roster, SimpleReader in,
            SimpleWriter out) {

        out.println("Enter the name of the player to replace:");
        String name = in.nextLine();

        if (playerExists(roster, name)) {
            Raider.Role role = selectRole(in, out);
            Raider.PlayerClass playerClass = selectClass(in, out);
            Raider.Spec spec = selectSpec(playerClass, in, out);

            Raider replacement = new Raider(name, role, spec);

            roster.replaceRaider(name, replacement);

            out.println(name + " has been updated.");
        } else {
            out.println("Player does not exist.");
        }
    }

    private static void assessRaid(RaidRoster roster, SimpleReader in,
            SimpleWriter out) {

        out.println("Enter target raid size (10, 20, or 40):");
        int size = in.nextInteger();

        if (size == 10 || size == 20 || size == 40) {
            RaidAssessment result = roster.assess(size);

            out.println("=== Raid Assessment ===");
            out.println("Raid Size: " + result.currentSize() + "/"
                    + result.targetSize());

            out.println("Tanks: " + result.tankCount() + " | "
                    + (result.tankCheck() ? "PASS" : "FAIL"));

            out.println("Healers: " + result.healsCount() + " | "
                    + (result.healCheck() ? "PASS" : "FAIL"));

            out.println("DPS: " + result.dpsCount() + " | "
                    + (result.dpsCheck() ? "PASS" : "FAIL"));

            out.println("Missing Players: " + result.missingPlayers());
            out.println("Excess Players: " + result.excessPlayers());
            out.println("Raid Ready: " + result.isReady());

        } else {
            out.println("Invalid raid size.");
        }
    }

    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();

        RaidRoster roster = new RaidRoster1L();
        boolean running = true;

        while (running) {
            outputMainMenu(out);
            int selection = in.nextInteger();

            switch (selection) {
                case 1:
                    addPlayer(roster, in, out);
                    break;
                case 2:
                    removePlayer(roster, in, out);
                    break;
                case 3:
                    displayRoster(roster, out);
                    break;
                case 4:
                    filterByRole(roster, in, out);
                    break;
                case 5:
                    replacePlayer(roster, in, out);
                    break;
                case 6:
                    assessRaid(roster, in, out);
                    break;
                case 7:
                    running = false;
                    break;
                default:
                    out.println("Invalid selection.");
                    break;
            }

            out.println();
        }

        out.println("Exiting Raid Manager.");

        in.close();
        out.close();
    }

}