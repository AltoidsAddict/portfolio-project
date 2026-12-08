import components.set.Set;

/**
 * {@code RaidRoster} enhanced with secondary methods.
 */
public interface RaidRoster extends RaidRosterKernel {

    /**
     * Lists each raider associated with a specific role.
     *
     * @param role
     *            the role of the raiders to be listed
     *
     * @return a Set containing each Raider on the roster with the specified
     *         role
     *
     * @ensures listByRole = Set of all Raiders in this that have the same role
     *          as {@code role}
     */
    Set<Raider> listByRole(Raider.Role role);

    /**
     * Lists each raider associated with a specific class.
     *
     * @param playerClass
     *            the class of the raiders to be listed
     *
     * @return a Set containing each Raider on the roster with the specified
     *         class
     *
     * @ensures listByClass = Set of all Raiders in this that have the same
     *          class as {@code playerClass}
     */
    Set<Raider> listByClass(Raider.PlayerClass playerClass);

    /**
     * Lists each raider associated with a specific spec.
     *
     * @param spec
     *            the spec of the raiders to be listed
     *
     * @return a Set containing each Raider on the roster with the specified
     *         spec
     *
     * @ensures listBySpec = Set of all Raiders in this that have the same spec
     *          as {@code spec}
     */
    Set<Raider> listBySpec(Raider.Spec spec);

    /**
     * Assesses the current composition of the raid.
     *
     * @param raidSize
     *            the intended size of the raid
     *
     * @return a String containing data related to the composition of the raid
     *
     * @ensures assess returns the current roster size, intended raid size,
     *          number of raiders in each role, and whether each role meets the
     *          composition requirements for {@code raidSize}. If raidSize is
     *          not 10, 20, or 40, assess says invalid raid size.
     */
    String assess(int raidSize);

    /**
     * Replaces a raider on the roster.
     *
     * @param name
     *            the name of the raider to be removed
     * @param raider
     *            the raider to be placed on the roster
     *
     * @updates this
     *
     * @requires this contains a Raider with the same name as {@code raider}
     *
     * @ensures the Raider in #this with the same name as {@code raider} is
     *          replaced by {@code raider} in this, and all other Raiders remain
     *          unchanged. |this| = |#this|
     */
    void replaceRaider(String name, Raider raider);

    /**
     * Reads a raider associated with a specific player name.
     *
     * @param playerName
     *            the name of the raider to be read
     *
     * @return the Raider associated with {@code playerName}
     *
     * @requires this contains a Raider with the name {@code playerName}
     *
     * @ensures readRaider = the Raider in this with the name {@code playerName}
     */
    Raider readRaider(String playerName);

}