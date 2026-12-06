import components.map.Map;
import components.map.Map2;
import components.set.Set;
import components.set.Set2;

/**
 * {@code RaidRoster} is represented someway with a Map and varaibles and stuff.
 *
 * @convention [$this.name is an IDENTIFIER] and []
 *
 * @correspondence this = <$this.name, Raider>
 *
 * @author Tyler J. reed
 *
 *         RaidRoster
 */

public class RaidRoster {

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
    public RaidRoster() {
        this.createNewRep();
    }

    /**
     * Adds a raider to the roster.
     */
    public final void addRaider(String name, Raider raider) {
        this.roster.add(name, raider);
    }

    /**
     * Removes a raider from the roster.
     */
    public final Raider removeRaider(String name) {
        Raider raider = this.roster.value(name);
        this.roster.remove(name);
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
}
