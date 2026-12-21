// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.gui.darkfall.environment;

public enum SFEnvironmentControllerDialog$CycleTime {
    ONE_MINUTE,
    FIVE_MINUTES,
    THIRTY_MINUTES,
    ONE_HOUR,
    FIVE_HOURS;


    public String toString() {
        return this.name().toLowerCase().replace("_", " ");
    }
}

