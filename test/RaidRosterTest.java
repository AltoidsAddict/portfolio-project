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

    private void checkRaider(Raider expected, Raider actual)
}