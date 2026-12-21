// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.gui.darkfall.environment;

final class SFEnvironmentControllerDialog$CycleTime
extends Enum {
    public static final /* enum */ SFEnvironmentControllerDialog$CycleTime ONE_MINUTE = new SFEnvironmentControllerDialog$CycleTime("ONE_MINUTE", 0);
    public static final /* enum */ SFEnvironmentControllerDialog$CycleTime FIVE_MINUTES = new SFEnvironmentControllerDialog$CycleTime("FIVE_MINUTES", 1);
    public static final /* enum */ SFEnvironmentControllerDialog$CycleTime THIRTY_MINUTES = new SFEnvironmentControllerDialog$CycleTime("THIRTY_MINUTES", 2);
    public static final /* enum */ SFEnvironmentControllerDialog$CycleTime ONE_HOUR = new SFEnvironmentControllerDialog$CycleTime("ONE_HOUR", 3);
    public static final /* enum */ SFEnvironmentControllerDialog$CycleTime FIVE_HOURS = new SFEnvironmentControllerDialog$CycleTime("FIVE_HOURS", 4);
    private static final /* synthetic */ SFEnvironmentControllerDialog$CycleTime[] bzka;

    public static SFEnvironmentControllerDialog$CycleTime[] values() {
        return (SFEnvironmentControllerDialog$CycleTime[])bzka.clone();
    }

    public static SFEnvironmentControllerDialog$CycleTime valueOf(String string) {
        return Enum.valueOf(SFEnvironmentControllerDialog$CycleTime.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFEnvironmentControllerDialog$CycleTime() {
        void var2_-1;
        void var1_-1;
    }

    public String toString() {
        return this.name().toLowerCase().replace("_", " ");
    }

    private static /* synthetic */ SFEnvironmentControllerDialog$CycleTime[] twf() {
        return new SFEnvironmentControllerDialog$CycleTime[]{ONE_MINUTE, FIVE_MINUTES, THIRTY_MINUTES, ONE_HOUR, FIVE_HOURS};
    }

    static {
        bzka = SFEnvironmentControllerDialog$CycleTime.twf();
    }
}

