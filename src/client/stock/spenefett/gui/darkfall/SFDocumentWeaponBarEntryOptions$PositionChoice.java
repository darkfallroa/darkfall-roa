// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class SFDocumentWeaponBarEntryOptions$PositionChoice
extends Enum
implements ndw {
    public static final /* enum */ SFDocumentWeaponBarEntryOptions$PositionChoice None = new SFDocumentWeaponBarEntryOptions$PositionChoice("None", 0, nfb.brwq);
    public static final /* enum */ SFDocumentWeaponBarEntryOptions$PositionChoice One = new SFDocumentWeaponBarEntryOptions$PositionChoice("One", 1, nfb.brwr);
    public static final /* enum */ SFDocumentWeaponBarEntryOptions$PositionChoice Two = new SFDocumentWeaponBarEntryOptions$PositionChoice("Two", 2, nfb.brws);
    public static final /* enum */ SFDocumentWeaponBarEntryOptions$PositionChoice Three = new SFDocumentWeaponBarEntryOptions$PositionChoice("Three", 3, nfb.brwt);
    public static final /* enum */ SFDocumentWeaponBarEntryOptions$PositionChoice Four = new SFDocumentWeaponBarEntryOptions$PositionChoice("Four", 4, nfb.brwu);
    public static final /* enum */ SFDocumentWeaponBarEntryOptions$PositionChoice Five = new SFDocumentWeaponBarEntryOptions$PositionChoice("Five", 5, nfb.brwv);
    public static final /* enum */ SFDocumentWeaponBarEntryOptions$PositionChoice Six = new SFDocumentWeaponBarEntryOptions$PositionChoice("Six", 6, nfb.brww);
    public static final /* enum */ SFDocumentWeaponBarEntryOptions$PositionChoice Seven = new SFDocumentWeaponBarEntryOptions$PositionChoice("Seven", 7, nfb.brwx);
    public static final /* enum */ SFDocumentWeaponBarEntryOptions$PositionChoice Eight = new SFDocumentWeaponBarEntryOptions$PositionChoice("Eight", 8, nfb.brwy);
    public static final /* enum */ SFDocumentWeaponBarEntryOptions$PositionChoice Nine = new SFDocumentWeaponBarEntryOptions$PositionChoice("Nine", 9, nfb.brwz);
    public static final /* enum */ SFDocumentWeaponBarEntryOptions$PositionChoice Ten = new SFDocumentWeaponBarEntryOptions$PositionChoice("Ten", 10, nfb.brxa);
    private nlg tud;
    private static final /* synthetic */ SFDocumentWeaponBarEntryOptions$PositionChoice[] amjx;

    public static SFDocumentWeaponBarEntryOptions$PositionChoice[] values() {
        return (SFDocumentWeaponBarEntryOptions$PositionChoice[])amjx.clone();
    }

    public static SFDocumentWeaponBarEntryOptions$PositionChoice valueOf(String string) {
        return Enum.valueOf(SFDocumentWeaponBarEntryOptions$PositionChoice.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDocumentWeaponBarEntryOptions$PositionChoice() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.tud = var3_1;
    }

    @Override
    public String utterDisplayName() {
        return this.tud.fjh();
    }

    @Override
    public Class getEnumClass() {
        return SFDocumentWeaponBarEntryOptions$PositionChoice.class;
    }

    private static /* synthetic */ SFDocumentWeaponBarEntryOptions$PositionChoice[] mez() {
        return new SFDocumentWeaponBarEntryOptions$PositionChoice[]{None, One, Two, Three, Four, Five, Six, Seven, Eight, Nine, Ten};
    }

    static {
        amjx = SFDocumentWeaponBarEntryOptions$PositionChoice.mez();
    }
}

