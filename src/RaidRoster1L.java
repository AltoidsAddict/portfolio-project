import components.map.Map;
import components.map.Map2;
import components.set.Set;
import components.set.Set2;

/**
 * {@code RaidRoster} is represented with a Map where different attributes of a
 * player are represented as keys and their respective values as the values.
 *
 * @convention this isn't null, all keys and values aren't null and each key
 *             represents the name of a player. Raiders are the value and they
 *             have respective names, roles and specializations.
 *
 * @correspondence this is the unordered collection of all Raider objects stored
 *                 as values in $this.roster
 *
 * @author Tyler J. reed
 *
 *         RaidRoster
 */

public class RaidRoster1L extends RaidRosterSecondary {

    /*
     * Private
     */

    /**
     * Main Representation.
     */
    private Map<String, Raider> rep;

    /**
     * Creator of Initial Representation.
     */
    private void createNewRep() {

        this.rep = new Map2<String, Raider>();
    }

    /**
     * Constructor.
     */
    public RaidRoster1L() {
        this.createNewRep();
    }

    /**
     * Standard methods.
     */

    @Override
    public final RaidRoster newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public final void clear() {
        this.createNewRep();
    }

    @Override
    public final void transferFrom(RaidRoster source) {
        assert source != null : "Violation of : source is not null";
        assert source != this : "Violation of : source is not this";
        assert source instanceof RaidRoster1L : "Violation of: source is of dynamic type RaidRoster1L";

        RaidRoster1L localSource = (RaidRoster1L) source;
        this.rep = localSource.rep;
        localSource.createNewRep();
    }

    /**
     * Adds a raider to the roster.
     */
    @Override
    public final void addRaider(Raider raider) {
        assert raider != null : "Raider is null";
        assert !this.rep
                .hasKey(raider.name()) : "Raider is already in the roster";

        String name = raider.name();
        this.rep.add(name, raider);
    }

    /**
     * Removes a raider from the roster.
     */
    @Override
    public final Raider removeRaider(String name) {
        assert name != null : "name null";
        assert this.rep.hasKey(name) : "player isn't in the roster";

        Raider raider = this.rep.value(name);
        this.rep.remove(name);
        return raider;
    }

    /**
     * Returns the size of the current roster.
     */
    @Override
    public final int raidSize() {
        return this.rep.size();
    }

    /**
     * Returns a Set containing every Raider on the roster.
     */
    @Override
    public final Set<Raider> getRaiders() {
        Set<Raider> x = new Set2<>();
        int size = this.rep.size();
        Map<String, Raider> tempMap = this.rep.newInstance();
        tempMap.transferFrom(this.rep);

        for (int i = 0; i < size; i++) {
            Map.Pair<String, Raider> pair = tempMap.removeAny();
            x.add(pair.value());
            this.rep.add(pair.key(), pair.value());
        }

        return x;
    }
}