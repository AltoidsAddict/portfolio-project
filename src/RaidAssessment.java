public final class RaidAssessment {

    /**
     * Raid Size
     */
    private final int targetSize;

    /**
     * Player Count
     */
    private final int tankCount;
    private final int healsCount;
    private final int dpsCount;

    /**
     * Constructor
     */

    RaidAssessment(int targetSize, int tankCount, int healsCount,
            int dpsCount) {
        this.targetSize = targetSize;
        this.tankCount = tankCount;
        this.healsCount = healsCount;
        this.dpsCount = dpsCount;
    }

    /**
     * Getters
     */
    public int targetSize() {
        return this.targetSize;
    }

    public int tankCount() {
        return this.tankCount;
    }

    public int healsCount() {
        return this.healsCount;
    }

    public int dpsCount() {
        return this.dpsCount;
    }

    /**
     * Other tings
     */
    public int currentSize() {
        return this.dpsCount + this.healsCount + this.tankCount;
    }

    public int missingPlayers() {
        int result = (this.targetSize - this.currentSize());
        if (result < 0) {
            result = 0;
        }
        return result;
    }

    public int excessPlayers() {
        int result = (this.currentSize() - this.targetSize);
        if (result < 0) {
            result = 0;
        }
        return result;
    }

    public boolean tankCheck() {
        boolean result = false;

        switch (this.targetSize) {
            case 10:
                result = this.tankCount == 2;
                break;
            case 20:
                result = (2 <= this.tankCount) && (this.tankCount <= 3);
                break;
            case 40:
                result = (2 <= this.tankCount) && (this.tankCount <= 3);
                break;
            default:
                break;
        }

        return result;
    }

    public boolean healCheck() {
        boolean result = false;

        switch (this.targetSize) {
            case 10:
                result = (2 <= this.healsCount) && (this.healsCount <= 3);
                break;
            case 20:
                result = (4 <= this.healsCount) && (this.healsCount <= 6);
                break;
            case 40:
                result = this.healsCount == 8;
                break;
            default:
                break;
        }

        return result;
    }

    public boolean dpsCheck() {
        boolean result = false;

        switch (this.targetSize) {
            case 10:
                result = (5 <= this.dpsCount) && (this.dpsCount <= 6);
                break;
            case 20:
                result = (11 <= this.dpsCount) && (this.dpsCount <= 14);
                break;
            case 40:
                result = (27 <= this.dpsCount) && (this.dpsCount <= 32);
                break;
            default:
                break;
        }

        return result;
    }

    public boolean isReady() {
        return this.currentSize() == this.targetSize && this.tankCheck()
                && this.healCheck() && this.dpsCheck();
    }
}