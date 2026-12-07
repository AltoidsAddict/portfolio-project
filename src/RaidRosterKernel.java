import components.set.Set;
import components.standard.Standard;

public interface RaidRosterKernel extends Standard<RaidRoster> {

    /**
     * Adds a raider to the roster.
     *
     * @param raider
     *            the raider to be added to the roster
     *
     * @updates this
     * @requires all raiders in this have unique raider.name
     * @ensures this = #this * raider
     */
    void addRaider(Raider raider);

    /**
     * Removes and returns a raider from the roster.
     *
     * @param name
     *            the name of the raider to be removed from the roster.
     *
     * @updates this
     * @requires @this.size > 0 && @this contains the raider.
     * @ensures this = #this / {@raider}
     */
    Raider removeRaider(String name);

    /**
     * Reports the size of {@code this}
     *
     * @return the number of raiders in {@code this}
     * @ensures size = |this|
     */
    int raidSize();

    /**
     * Returns a Set containing every Raider on the roster.
     *
     * @return
     * @ensures
     */
    Set<Raider> getRaiders();

}
