import static org.junit.Assert.assertEquals;

public class RaidRosterTest {

    private Raider mage(String name) {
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

    @Test
    public void testConstructor() {
        RaidRoster roster = new RaidRoster1L();
        assertEquals(0, roster.raidSize());
        assertEquals(0, roster.getRaiders().size());
    }

    @Test
    public void testNewInstance() {
        RaidRoster roster = new RaidRoster1L();
        roster.addRaider(this.mage("A"));
    }

}