// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components.charactereffects;

public final class SFComponentClanOverview$alignmentIcons
extends Enum {
    public static final /* enum */ SFComponentClanOverview$alignmentIcons Lawful = new SFComponentClanOverview$alignmentIcons("Lawful", 0);
    public static final /* enum */ SFComponentClanOverview$alignmentIcons Lawless = new SFComponentClanOverview$alignmentIcons("Lawless", 1);
    public static final /* enum */ SFComponentClanOverview$alignmentIcons Unknown = new SFComponentClanOverview$alignmentIcons("Unknown", 2);
    private static final /* synthetic */ SFComponentClanOverview$alignmentIcons[] bbgx;

    public static SFComponentClanOverview$alignmentIcons[] values() {
        return (SFComponentClanOverview$alignmentIcons[])bbgx.clone();
    }

    public static SFComponentClanOverview$alignmentIcons valueOf(String string) {
        return Enum.valueOf(SFComponentClanOverview$alignmentIcons.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentClanOverview$alignmentIcons() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentClanOverview$alignmentIcons[] pte() {
        return new SFComponentClanOverview$alignmentIcons[]{Lawful, Lawless, Unknown};
    }

    static {
        bbgx = SFComponentClanOverview$alignmentIcons.pte();
    }
}

