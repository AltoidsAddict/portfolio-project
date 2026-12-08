import components.set.Set;
import components.standard.Standard;

/**
 * Raid Roster kernel component with primary methods.
 *
 * @mathsubtypes <pre>
 *
 * RAID_ROSTER_MODEL is (
 * <name: PLAYERNAME,
 * raider: RAIDER is an object that contains indentifiers for a variety
 * of stats in the game.
 * )
 * </pre>
 * @mathmodel type RaidRosterKernel is modeled by RAID_ROSTER_MODEL where every
 *            name is unique. The roster must not contain any duplicate players.
 * @initially {@code <pre>
 * ():
 *  ensures
 *      this = <>
 * </pre>  RaidRosterKernel
 */
public interface RaidRosterKernel extends Standard<RaidRoster> {

    /**
     * Adds a raider to the roster.
     *
     * @param raider
     *            the raider to be added to the roster
     *
     * @updates this
     * @requires this does not contain a raider with the same name as
     *           {@code raider}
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
     * @requires @this.size > 0 && this contains a raider with the name
     *           {@code name}
     * @ensures this = #this / {@raider}
     * @return {@code Raider} with the name {@code name}
     */
    Raider removeRaider(String name);

    /**
     * Reports the size of {@code this}
     *
     * @return the number of raiders in {@code this}
     * @ensures raidSize = |this|
     */
    int raidSize();

    /**
     * Returns a Set containing every Raider on the roster.
     *
     * @return a Set containing each Raider object on the roster.
     * @ensures return a Set containing each Raider.
     */
    Set<Raider> getRaiders();

}
