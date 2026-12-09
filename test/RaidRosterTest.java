import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import components.set.Set;

public class RaidRosterTest {

    private Raider dps(String name) {
        return new Raider(name, Raider.Role.DPS, Raider.Spec.FROST_MAGE);
    }

    private Raider healer(String name) {
        return new Raider(name, Raider.Role.HEALER, Raider.Spec.HOLY_PRIEST);
    }

    private Raider tank(String name) {
        return new Raider(name, Raider.Role.TANK,
                Raider.Spec.PROTECTION_WARRIOR);
    }

    private void checkRaider(Raider expected, Raider actual) {
        assertEquals(expected.name(), actual.name());
        assertEquals(expected.role(), actual.role());
        assertEquals(expected.spec(), actual.spec());
    }

    private boolean contains(Set<Raider> raiders, Raider expected) {
        boolean result = false;
        for (Raider player : raiders) {
            if (player.name().equals(expected.name())
                    && player.role() == expected.role()
                    && player.spec() == expected.spec()) {
                result = true;
            }
        }
        return result;
    }

    private RaidRoster compCreate(int tanks, int heals, int dps) {
        RaidRoster roster = new RaidRoster1L();
        for (int i = 0; i < tanks; i++) {
            roster.addRaider(this.tank("Tank" + i));
        }
        for (int i = 0; i < heals; i++) {
            roster.addRaider(this.tank("Healer" + i));
        }
        for (int i = 0; i < dps; i++) {
            roster.addRaider(this.tank("DPS" + i));
        }
        return roster;
    }

    /**
     * Standard Tests
     */
    @Test
    public void testConstructor() {
        RaidRoster roster = new RaidRoster1L();
        assertEquals(0, roster.raidSize());
        assertEquals(0, roster.getRaiders().size());
    }

    @Test
    public void testNewInstance() {
        RaidRoster roster = new RaidRoster1L();
        roster.addRaider(this.dps("bro"));
        RaidRoster instance = roster.newInstance();
        assertTrue(roster != instance);
        assertEquals(roster.getClass(), instance.getClass());
        assertEquals(0, instance.raidSize());
        assertEquals(1, roster.raidSize());
        instance.addRaider(this.tank("truck"));
        assertFalse(this.contains(roster.getRaiders(), this.tank("truck")));
    }

    @Test
    public void testClearEmpty() {
        RaidRoster roster = new RaidRoster1L();
        roster.clear();
        assertEquals(0, roster.raidSize());
    }

    @Test
    public void testClearWithRaiders() {
        RaidRoster roster = this.compCreate(1, 1, 1);
        roster.clear();
        assertEquals(0, roster.raidSize());
        assertEquals(0, roster.getRaiders().size());

    }

    @Test
    public void testTransferFromEmpty() {
        RaidRoster source = new RaidRoster1L();
        RaidRoster goal = this.compCreate(1, 1, 1);
        goal.transferFrom(source);
        assertEquals(0, source.raidSize());
        assertEquals(0, goal.raidSize());
    }

    @Test
    public void testTransferFromWithRaiders() {
        RaidRoster source = new RaidRoster1L();
        RaidRoster goal = new RaidRoster1L();
        Raider bro = this.dps("bro");
        Raider homieperson = this.healer("homieperson");
        source.addRaider(bro);
        source.addRaider(homieperson);
        goal.addRaider(this.tank("OldGuy"));
        goal.transferFrom(source);

        assertEquals(0, source.raidSize());
        assertEquals(2, goal.raidSize());
        assertTrue(this.contains(goal.getRaiders(), bro));
        assertTrue(this.contains(goal.getRaiders(), homieperson));
        assertFalse(this.contains(goal.getRaiders(), this.tank("OldGuy")));

        source.addRaider(this.tank("NewGuy"));
        assertEquals(2, goal.raidSize());
        assertFalse(this.contains(goal.getRaiders(), this.tank("NewGuy")));
    }
    /* Kernel methods */

    @Test
    public void testAddRaiderToEmpty() {
        RaidRoster roster = new RaidRoster1L();
        Raider player = this.dps("homie");
        roster.addRaider(player);
        assertEquals(1, roster.raidSize());
        assertTrue(this.contains(roster.getRaiders(), player));
    }

    @Test
    public void testAddMultipleRaiders() {
        RaidRoster roster = new RaidRoster1L();
        Raider homie = this.dps("homie");
        Raider otherHomie = this.dps("otherHomie");
        roster.addRaider(homie);
        roster.addRaider(otherHomie);
        assertEquals(2, roster.raidSize());
        assertTrue(this.contains(roster.getRaiders(), homie));
        assertTrue(this.contains(roster.getRaiders(), otherHomie));
    }

    @Test
    public void testRemoveOnlyRaider() {
        RaidRoster roster = new RaidRoster1L();
        Raider player = this.tank("homie");
        roster.addRaider(player);
        this.checkRaider(player, roster.removeRaider("homie"));
        assertEquals(0, roster.raidSize());
    }

    @Test
    public void testRemoveOneOfSeveral() {
        RaidRoster roster = new RaidRoster1L();
        Raider homie = this.dps("homie");
        Raider otherHomie = this.healer("otherHomie");
        roster.addRaider(homie);
        roster.addRaider(otherHomie);
        this.checkRaider(homie, roster.removeRaider("homie"));
        assertEquals(1, roster.raidSize());
        assertTrue(this.contains(roster.getRaiders(), otherHomie));
        assertFalse(this.contains(roster.getRaiders(), homie));
    }

    @Test
    public void testRaidSize() {
        RaidRoster roster = new RaidRoster1L();
        assertEquals(0, roster.raidSize());
        roster.addRaider(this.tank("homie"));
        assertEquals(1, roster.raidSize());
        roster.addRaider(this.healer("otherHomie"));
        assertEquals(2, roster.raidSize());
        roster.removeRaider("homie");
        assertEquals(1, roster.raidSize());
    }

    @Test
    public void testGetRaidersEmpty() {
        RaidRoster roster = new RaidRoster1L();
        assertEquals(0, roster.getRaiders().size());
    }

    @Test
    public void testGetRaidersPopulated() {
        RaidRoster roster = new RaidRoster1L();
        Raider homie = this.dps("homie");
        Raider otherHomie = this.tank("otherHomie");
        roster.addRaider(homie);
        roster.addRaider(otherHomie);
        Set<Raider> players = roster.getRaiders();
        assertEquals(2, players.size());
        assertTrue(this.contains(players, homie));
        assertTrue(this.contains(players, otherHomie));
        assertEquals(2, roster.raidSize());
    }

    @Test
    public void testGetRaidersIndependentSet() {
        RaidRoster roster = this.compCreate(1, 1, 1);
        Set<Raider> players = roster.getRaiders();
        players.clear();
        assertEquals(3, roster.raidSize());
        assertEquals(3, roster.getRaiders().size());
        players.add(this.dps("other"));
        assertFalse(this.contains(roster.getRaiders(), this.dps("other")));
    }

}