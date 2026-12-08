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

        // TODO

        return false;
    }

    @Override
    public final int hashCode() {

        // TODO

        return 0;
    }

    @Override
    public final String toString() {

        // TODO

        return "";
    }

    /*
     * Other non-kernel methods
     */

    @Override
    public final Set<Raider> listByRole(Raider.Role role) {

        // TODO

        return new Set2<>();
    }

    @Override
    public final Set<Raider> listByClass(Raider.PlayerClass playerClass) {

        // TODO

        return new Set2<>();
    }

    @Override
    public final Set<Raider> listBySpec(Raider.Spec spec) {

        // TODO

        return new Set2<>();
    }

    @Override
    public final String assess(int raidSize) {

        // TODO

        return "";
    }

    @Override
    public final void replaceRaider(Raider raider) {

        // TODO

    }

    @Override
    public final Raider readRaider(String playerName) {

        // TODO

        throw new UnsupportedOperationException("Not implemented");
    }

}