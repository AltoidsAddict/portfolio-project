import components.map.Map;
import components.map.Map2;
import components.set.Set;
import components.set.Set2;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * {@code RaidRoster} is represented with a Map where different attributes of a
 * player are represented as keys and their respective values as the values.
 *
 * @convention [$this.name is an IDENTIFIER] and []
 *
 * @correspondence this = <$this.name, Raider>
 *
 * @author Tyler J. reed
 *
 *         RaidRoster
 */

public class RaidRosterPOC {

    /*
     * Private
     */

    /**
     * Main Representation
     */
    private Map<String, Raider> roster;

    /**
     * Creator of Initial Representation.
     */
    private void createNewRep() {

        this.roster = new Map2<String, Raider>();
    }

    /**
     * Constructor
     */
    public RaidRosterPOC() {
        this.createNewRep();
    }

    /**
     * Adds a raider to the roster.
     */
    public final void addRaider(Raider raider) {
        String name = raider.name();
        this.roster.add(name, raider);
    }

    /**
     * Removes a raider from the roster.
     */
    public final Raider removeRaider(String name) {
        Raider raider = this.roster.value(name);
        return raider;
    }

    /**
     * Returns the size of the current roster.
     */
    public final int raidSize() {
        return this.roster.size();
    }

    /**
     * Returns a Set containing every Raider on the roster.
     */
    public final Set<Raider> getRaiders() {
        Set<Raider> x = new Set2<>();
        int size = this.roster.size();
        Map<String, Raider> tempMap = this.roster.newInstance();
        tempMap.transferFrom(this.roster);

        for (int i = 0; i < size; i++) {
            Map.Pair<String, Raider> pair = tempMap.removeAny();
            x.add(pair.value());
            this.roster.add(pair.key(), pair.value());
        }

        return x;
    }

    public Set<Raider> listByRole(Raider.Role role) {
        Set<Raider> raiders = this.getRaiders();
        Set<Raider> setOfRole = new Set2<>();
        int size = this.raidSize();

        for (int i = 0; i < size; i++) {
            Raider player = raiders.removeAny();

            if (player.role() == role) {
                setOfRole.add(player);
            }
        }
        return setOfRole;
    }

    public String assess(int raidSize) {
        Set<Raider> healers = this.listByRole(Raider.Role.HEALER);
        Set<Raider> dps = this.listByRole(Raider.Role.DPS);
        Set<Raider> tanks = this.listByRole(Raider.Role.TANK);
        int numOfHeals = healers.size();
        int numOfDPS = dps.size();
        int numOfTanks = tanks.size();
        boolean healCheck = false;
        boolean dpsCheck = false;
        boolean tankCheck = false;

        switch (raidSize) {
            case 10:
                healCheck = (2 <= numOfHeals) && (numOfHeals <= 3);
                dpsCheck = (5 <= numOfDPS) && (numOfDPS <= 6);
                tankCheck = (numOfTanks == 2);
                break;
            case 20:
                healCheck = (4 <= numOfHeals) && (numOfHeals <= 6);
                dpsCheck = (11 <= numOfDPS) && (numOfDPS <= 14);
                tankCheck = (2 <= numOfTanks) && (numOfTanks <= 3);
                break;
            case 40:
                healCheck = numOfHeals == 8;
                dpsCheck = (27 <= numOfDPS) && (numOfDPS <= 32);
                tankCheck = (2 <= numOfTanks) && (numOfTanks <= 3);
                break;
            default:
                String errorMessage = "Invalid RaidSize";
                return errorMessage;

        }

        int missingPlayers = raidSize - this.raidSize();
        boolean raidReady = missingPlayers == 0 && healCheck && dpsCheck
                && tankCheck;

        String report = "Raid Comp\n" + "Raid Size: " + this.raidSize() + "/"
                + raidSize + "\n" + "Tanks: " + numOfTanks + " - "
                + (tankCheck ? "PASS" : "FAIL") + "\n" + "Healers: "
                + numOfHeals + " - " + (healCheck ? "PASS" : "FAIL") + "\n"
                + "DPS: " + numOfDPS + " - " + (dpsCheck ? "PASS" : "FAIL")
                + "\n";

        return report;
    }

    public static void main(String[] args) {
        RaidRosterPOC roster = new RaidRosterPOC();
        SimpleWriter out = new SimpleWriter1L();

        // Healers
        Raider healer1 = new Raider("healer1", Raider.Role.HEALER,
                Raider.Spec.HOLY_PRIEST);
        Raider healer2 = new Raider("healer2", Raider.Role.HEALER,
                Raider.Spec.HOLY_PRIEST);

        // Tanks
        Raider tank1 = new Raider("tank1", Raider.Role.TANK,
                Raider.Spec.PROTECTION_WARRIOR);
        Raider tank2 = new Raider("tank2", Raider.Role.TANK,
                Raider.Spec.PROTECTION_WARRIOR);

        // DPS
        Raider dps1 = new Raider("dps1", Raider.Role.DPS,
                Raider.Spec.FROST_MAGE);
        Raider dps2 = new Raider("dps2", Raider.Role.DPS,
                Raider.Spec.FIRE_MAGE);
        Raider dps3 = new Raider("dps3", Raider.Role.DPS,
                Raider.Spec.ARCANE_MAGE);
        Raider dps4 = new Raider("dps4", Raider.Role.DPS,
                Raider.Spec.BEAST_MASTERY_HUNTER);
        Raider dps5 = new Raider("dps5", Raider.Role.DPS,
                Raider.Spec.MARKSMANSHIP_HUNTER);
        Raider dps6 = new Raider("dps6", Raider.Role.DPS,
                Raider.Spec.SURVIVAL_HUNTER);

        // Populate roster
        roster.addRaider(healer1);
        roster.addRaider(healer2);
        roster.addRaider(tank1);
        roster.addRaider(tank2);
        roster.addRaider(dps1);
        roster.addRaider(dps2);
        roster.addRaider(dps3);
        roster.addRaider(dps4);
        roster.addRaider(dps5);
        roster.addRaider(dps6);

        String assessment = roster.assess(10);

        out.print("Assessment 1");
        out.print(assessment);

        Raider removed = roster.removeRaider(dps2.name());
        Raider removed2 = roster.removeRaider(healer1.name());

        assessment = roster.assess(10);

        out.print("Assessment 2");
        out.print(assessment);
    }
}
