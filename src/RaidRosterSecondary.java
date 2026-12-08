import java.util.Objects;

import components.set.Set;
import components.set.Set2;

/**
 * Layered implementations of secondary methods for {@code RaidRoster}.
 */
public abstract class RaidRosterSecondary implements RaidRoster {

    /*
     * Common methods (from Object)
     */

    @Override
    public final boolean equals(Object obj) {
        boolean result = false;
        if (this == obj) {
            result = true;
        }

        if (!(obj instanceof RaidRoster)) {
            result = false;
        }

        RaidRoster temp = (RaidRoster) obj;

        if (this.raidSize() != temp.raidSize()) {
            result = false;
        }

        Set<Raider> theseRaiders = this.getRaiders();
        Set<Raider> thoseRaiders = temp.getRaiders();

        for (Raider i : theseRaiders) {
            boolean found = false;
            for (Raider j : thoseRaiders) {
                if (i.name().equals(j.name()) && i.role().equals(j.role())
                        && i.spec().equals(j.spec())) {
                    found = true;
                }
            }
            if (!found) {
                result = false;
            }
        }

        return result;
    }

    @Override
    public final int hashCode() {
        Set<Raider> raiders = this.getRaiders();
        int hash = 0;

        for (Raider player : raiders) {
            hash += Objects.hash(player.name(), player.role(), player.spec());
        }

        return hash;
    }

    @Override
    public final String toString() {

        Set<Raider> raiders = this.getRaiders();
        String result = "{";

        while (raiders.size() > 0) {
            Raider raider = raiders.removeAny();

            result += raider.name() + " (" + raider.role() + ", "
                    + raider.spec() + ")";

            if (raiders.size() > 0) {
                result += ", ";
            }
        }

        return result + "}";
    }

    /*
     * Other non-kernel methods
     */

    @Override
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

    @Override
    public Set<Raider> listByClass(Raider.PlayerClass playerClass) {
        Set<Raider> raiders = this.getRaiders();
        Set<Raider> setOfClass = new Set2<>();
        int size = this.raidSize();

        for (int i = 0; i < size; i++) {
            Raider player = raiders.removeAny();

            if (player.playerClass() == playerClass) {
                setOfClass.add(player);
            }
        }
        return setOfClass;
    }

    @Override
    public Set<Raider> listBySpec(Raider.Spec spec) {
        Set<Raider> raiders = this.getRaiders();
        Set<Raider> setOfSpec = new Set2<>();
        int size = this.raidSize();

        for (int i = 0; i < size; i++) {
            Raider player = raiders.removeAny();

            if (player.spec() == spec) {
                setOfSpec.add(player);
            }
        }
        return setOfSpec;
    }

    @Override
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
        String report = "Raid Comp\n" + "Raid Size: " + this.raidSize() + "/"
                + raidSize + "\n" + "Tanks: " + numOfTanks + " - "
                + (tankCheck ? "PASS" : "FAIL") + "\n" + "Healers: "
                + numOfHeals + " - " + (healCheck ? "PASS" : "FAIL") + "\n"
                + "DPS: " + numOfDPS + " - " + (dpsCheck ? "PASS" : "FAIL")
                + "\n";

        return report;
    }

    @Override
    public final void replaceRaider(String name, Raider raider) {

        Raider trash = this.removeRaider(name);
        this.addRaider(raider);

    }

    @Override
    public final Raider readRaider(String playerName) {

        Set<Raider> raidRoster = this.getRaiders();
        int raidSize = raidRoster.size();
        Raider player = null;
        boolean found = false;
        while ((raidSize > 0) && (!found)) {
            player = raidRoster.removeAny();

            if (player.name().equals(playerName)) {

                found = true;
            }
            raidSize--;

        }
        return player;
    }

}