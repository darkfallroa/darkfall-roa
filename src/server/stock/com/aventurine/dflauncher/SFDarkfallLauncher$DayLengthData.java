// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package com.aventurine.dflauncher;

public enum SFDarkfallLauncher$DayLengthData {
    FIFTEEN_FUCKING_SECONDS(5760),
    ONE_MINUTE(1440),
    TWO_MINUTES(720),
    FOUR_MINUTES(360),
    TEN_MINUTES(144),
    ONE_HOUR(24),
    FOUR_HOURS(6);

    private final int fHD;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDarkfallLauncher$DayLengthData() {
        void var3_1;
        this.fHD = var3_1;
    }

    public int getGameTimeSecs() {
        return this.fHD;
    }

    public String toString() {
        return this.name().toLowerCase();
    }
}

