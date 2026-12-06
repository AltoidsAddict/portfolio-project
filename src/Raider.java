public class Raider {

    /**
     * The players name.
     */
    private String name;
    private Role playerRole;
    private Spec playerSpec;

    public enum Role {
        TANK, HEALER, DPS;

    }

    public enum PlayerClass {
        MAGE, HUNTER, WARLOCK, PRIEST, SHAMAN, PALADIN, ROGUE, WARRIOR, DRUID
    }

    /**
     * The Spec and Class of the player
     */
    public enum Spec {
        /**
         * Mage Specs.
         */
        FROST_MAGE(PlayerClass.MAGE), FIRE_MAGE(PlayerClass.MAGE), ARCANE_MAGE(
                PlayerClass.MAGE),
        /**
         * Priest Specs.
         */
        DISCIPLICE_PRIEST(PlayerClass.PRIEST), HOLY_PRIEST(
                PlayerClass.PRIEST), SHADOW_PRIEST(PlayerClass.PRIEST),

        /**
         * Hunter Specs.
         */
        BEAST_MASTERY_HUNTER(PlayerClass.HUNTER), MARKSMANSHIP_HUNTER(
                PlayerClass.HUNTER), SURVIVAL_HUNTER(PlayerClass.HUNTER),

        /**
         * Warrior Specs.
         */
        ARMS_WARRIOR(PlayerClass.WARRIOR), FURY_WARRIOR(
                PlayerClass.WARRIOR), PROTECTION_WARRIOR(PlayerClass.WARRIOR);

        /**
         * Classof the Player.
         */
        private final PlayerClass playerClass;

        /**
         * Constructor.
         *
         * @param playerClass
         *            the class of the player
         */
        Spec(PlayerClass playerClass) {
            this.playerClass = playerClass;
        }

        /**
         * Returns the class of the player.
         *
         * @return the class of the player.
         */
        public PlayerClass readClass() {
            return this.playerClass;
        }

    }

    /**
     * Constructor.
     *
     * @param name
     *            the name of the raider
     *
     * @param role
     *            the role of the raider in the raid
     *
     * @param spec
     *            the spec of the raider
     */
    Raider(String name, Role role, Spec spec) {
        this.name = name;
        this.playerRole = role;
        this.playerSpec = spec;
    }

    /**
     * Returns the raiders name.
     *
     * @return the raiders aame.
     */
    public String name() {
        return this.name;
    }

    /**
     * Returns the raiders role.
     *
     * @return the raiders role.
     */
    public Role role() {
        return this.playerRole;
    }

    /**
     * Returns the raiders spec.
     *
     * @return the raiders spec.
     */
    public Spec spec() {
        return this.playerSpec;
    }

    /**
     * Returns the raiders class.
     *
     * @return the raiders class.
     */
    public PlayerClass playerClass() {
        return this.playerSpec.readClass();
    }
}
