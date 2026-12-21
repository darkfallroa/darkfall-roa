// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components.NewWindowComponents;

public final class SFComponentClanCreationForm$alignmentIcons
extends Enum {
    public static final /* enum */ SFComponentClanCreationForm$alignmentIcons Lawful = new SFComponentClanCreationForm$alignmentIcons("Lawful", 0);
    public static final /* enum */ SFComponentClanCreationForm$alignmentIcons Lawless = new SFComponentClanCreationForm$alignmentIcons("Lawless", 1);
    public static final /* enum */ SFComponentClanCreationForm$alignmentIcons Unknown = new SFComponentClanCreationForm$alignmentIcons("Unknown", 2);
    private static final /* synthetic */ SFComponentClanCreationForm$alignmentIcons[] axye;

    public static SFComponentClanCreationForm$alignmentIcons[] values() {
        return (SFComponentClanCreationForm$alignmentIcons[])axye.clone();
    }

    public static SFComponentClanCreationForm$alignmentIcons valueOf(String string) {
        return Enum.valueOf(SFComponentClanCreationForm$alignmentIcons.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentClanCreationForm$alignmentIcons() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentClanCreationForm$alignmentIcons[] peb() {
        return new SFComponentClanCreationForm$alignmentIcons[]{Lawful, Lawless, Unknown};
    }

    static {
        axye = SFComponentClanCreationForm$alignmentIcons.peb();
    }
}

