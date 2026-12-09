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
            roster.addRaider(this.healer("Healer" + i));
        }
        for (int i = 0; i < dps; i++) {
            roster.addRaider(this.dps("DPS" + i));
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
    /* Secondary methods */

    @Test
    public void testListByRole() {
        RaidRoster roster = this.compCreate(1, 2, 3);
        Set<Raider> result = roster.listByRole(Raider.Role.HEALER);
        assertEquals(2, result.size());
        assertTrue(this.contains(result, this.healer("Healer0")));
        assertTrue(this.contains(result, this.healer("Healer1")));
        assertEquals(6, roster.raidSize());
    }

    @Test
    public void testListByRoleNoMatches() {
        RaidRoster roster = this.compCreate(0, 0, 2);
        assertEquals(0, roster.listByRole(Raider.Role.TANK).size());
    }

    @Test
    public void testListByClass() {
        RaidRoster roster = new RaidRoster1L();
        Raider frost = this.dps("homie");
        Raider fire = new Raider("otherHomie", Raider.Role.DPS,
                Raider.Spec.FIRE_MAGE);
        roster.addRaider(frost);
        roster.addRaider(fire);
        roster.addRaider(this.healer("C"));
        Set<Raider> result = roster.listByClass(Raider.PlayerClass.MAGE);
        assertEquals(2, result.size());
        assertTrue(this.contains(result, frost));
        assertTrue(this.contains(result, fire));
        assertEquals(3, roster.raidSize());
    }

    @Test
    public void testListByClassNoMatches() {
        RaidRoster roster = this.compCreate(1, 1, 1);
        assertEquals(0, roster.listByClass(Raider.PlayerClass.DRUID).size());
    }

    @Test
    public void testListBySpec() {
        RaidRoster roster = new RaidRoster1L();
        Raider frost = this.dps("homie");
        roster.addRaider(frost);
        roster.addRaider(new Raider("otherHomie", Raider.Role.DPS,
                Raider.Spec.FIRE_MAGE));
        Set<Raider> result = roster.listBySpec(Raider.Spec.FROST_MAGE);
        assertEquals(1, result.size());
        assertTrue(this.contains(result, frost));
        assertEquals(2, roster.raidSize());
    }

    @Test
    public void testListBySpecNoMatches() {
        RaidRoster roster = this.compCreate(1, 1, 1);
        assertEquals(0, roster.listBySpec(Raider.Spec.FIRE_MAGE).size());
    }

    @Test
    public void testReadRaider() {
        RaidRoster roster = new RaidRoster1L();
        Raider homie = this.dps("homie");
        Raider otherHomie = this.healer("otherHomie");
        roster.addRaider(homie);
        roster.addRaider(otherHomie);
        this.checkRaider(otherHomie, roster.readRaider("otherHomie"));
        assertEquals(2, roster.raidSize());
        assertTrue(this.contains(roster.getRaiders(), homie));
        assertTrue(this.contains(roster.getRaiders(), otherHomie));
    }

    @Test
    public void testReplaceRaider() {
        RaidRoster roster = new RaidRoster1L();
        Raider original = this.dps("homie");
        Raider replacement = new Raider("homie", Raider.Role.DPS,
                Raider.Spec.FIRE_MAGE);
        Raider other = this.healer("otherHomie");
        roster.addRaider(original);
        roster.addRaider(other);
        roster.replaceRaider("homie", replacement);
        assertEquals(2, roster.raidSize());
        this.checkRaider(replacement, roster.readRaider("homie"));
        assertTrue(this.contains(roster.getRaiders(), other));
        assertFalse(this.contains(roster.getRaiders(), original));
    }

    @Test
    public void testAssessEmpty() {
        RaidRoster roster = new RaidRoster1L();
        RaidAssessment result = roster.assess(10);
        assertEquals(10, result.targetSize());
        assertEquals(0, result.currentSize());
        assertEquals(10, result.missingPlayers());
        assertEquals(0, result.excessPlayers());
        assertFalse(result.isReady());
    }

    @Test
    public void testAssessReadyTen() {
        RaidRoster roster = this.compCreate(2, 2, 6);
        RaidAssessment result = roster.assess(10);
        assertEquals(2, result.tankCount());
        assertEquals(2, result.healsCount());
        assertEquals(6, result.dpsCount());
        assertEquals(10, result.currentSize());
        assertEquals(0, result.missingPlayers());
        assertEquals(0, result.excessPlayers());
        assertTrue(result.tankCheck());
        assertTrue(result.healCheck());
        assertTrue(result.dpsCheck());
        assertTrue(result.isReady());
        assertEquals(10, roster.raidSize());
    }

    @Test
    public void testAssessIncomplete() {
        RaidAssessment result = this.compCreate(2, 2, 5).assess(10);
        assertEquals(1, result.missingPlayers());
        assertTrue(result.tankCheck());
        assertTrue(result.healCheck());
        assertTrue(result.dpsCheck());
        assertFalse(result.isReady());
    }

    @Test
    public void testAssessReadyTwenty() {
        RaidAssessment result = this.compCreate(2, 4, 14).assess(20);
        assertEquals(20, result.currentSize());
        assertTrue(result.isReady());
    }

    @Test
    public void testAssessReadyForty() {
        RaidAssessment result = this.compCreate(2, 8, 30).assess(40);
        assertEquals(40, result.currentSize());
        assertTrue(result.isReady());
    }

    @Test
    public void testAssessWrongComposition() {
        RaidAssessment result = this.compCreate(1, 2, 7).assess(10);
        assertEquals(0, result.missingPlayers());
        assertFalse(result.tankCheck());
        assertTrue(result.healCheck());
        assertFalse(result.dpsCheck());
        assertFalse(result.isReady());
    }

    @Test
    public void testAssessOverfull() {
        RaidAssessment result = this.compCreate(2, 3, 6).assess(10);
        assertEquals(1, result.excessPlayers());
        assertEquals(0, result.missingPlayers());
        assertFalse(result.isReady());
    }

    /* Object methods */

    @Test
    public void testEqualsSelf() {
        RaidRoster roster = this.compCreate(1, 1, 1);
        assertTrue(roster.equals(roster));
    }

    @Test
    public void testEqualsEmpty() {
        assertTrue(new RaidRoster1L().equals(new RaidRoster1L()));
    }

    @Test
    public void testEqualsEquivalentDifferentOrder() {
        RaidRoster homie = new RaidRoster1L();
        RaidRoster otherHomie = new RaidRoster1L();
        homie.addRaider(this.dps("homie"));
        homie.addRaider(this.tank("otherHomie"));
        otherHomie.addRaider(this.tank("otherHomie"));
        otherHomie.addRaider(this.dps("homie"));
        assertTrue(homie.equals(otherHomie));
        assertTrue(otherHomie.equals(homie));
        assertEquals(2, homie.raidSize());
        assertEquals(2, otherHomie.raidSize());
    }

    @Test
    public void testEqualsDifferentSizes() {
        assertFalse(this.compCreate(1, 1, 1).equals(this.compCreate(1, 1, 2)));
    }

    @Test
    public void testEqualsDifferentNames() {
        RaidRoster homie = new RaidRoster1L();
        RaidRoster otherHomie = new RaidRoster1L();
        homie.addRaider(this.dps("homie"));
        otherHomie.addRaider(this.dps("otherHomie"));
        assertFalse(homie.equals(otherHomie));
    }

    @Test
    public void testEqualsDifferentSpec() {
        RaidRoster homie = new RaidRoster1L();
        RaidRoster otherHomie = new RaidRoster1L();
        homie.addRaider(this.dps("homie"));
        otherHomie.addRaider(
                new Raider("homie", Raider.Role.DPS, Raider.Spec.FIRE_MAGE));
        assertFalse(homie.equals(otherHomie));
    }

    @Test
    public void testEqualsNull() {
        assertFalse(new RaidRoster1L().equals(null));
    }

    @Test
    public void testEqualsUnrelatedType() {
        assertFalse(new RaidRoster1L().equals("RaidRoster"));
    }

    @Test
    public void testHashCodeEquivalent() {
        RaidRoster homie = this.compCreate(1, 1, 1);
        RaidRoster otherHomie = this.compCreate(1, 1, 1);
        assertEquals(homie.hashCode(), otherHomie.hashCode());
    }

    @Test
    public void testToStringEmpty() {
        assertEquals("{}", new RaidRoster1L().toString());
    }

    @Test
    public void testToStringPopulated() {
        RaidRoster roster = this.compCreate(1, 0, 1);
        String text = roster.toString();
        assertTrue(text.contains("Tank0 (TANK, PROTECTION_WARRIOR)"));
        assertTrue(text.contains("DPS0 (DPS, FROST_MAGE)"));
        assertEquals(2, roster.raidSize());

    }
}