// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class SFDocumentHotbarEntryOptions$PositionChoice
extends Enum
implements ndw {
    public static final /* enum */ SFDocumentHotbarEntryOptions$PositionChoice None = new SFDocumentHotbarEntryOptions$PositionChoice("None", 0, nfb.brwq);
    public static final /* enum */ SFDocumentHotbarEntryOptions$PositionChoice One = new SFDocumentHotbarEntryOptions$PositionChoice("One", 1, nfb.brwr);
    public static final /* enum */ SFDocumentHotbarEntryOptions$PositionChoice Two = new SFDocumentHotbarEntryOptions$PositionChoice("Two", 2, nfb.brws);
    public static final /* enum */ SFDocumentHotbarEntryOptions$PositionChoice Three = new SFDocumentHotbarEntryOptions$PositionChoice("Three", 3, nfb.brwt);
    public static final /* enum */ SFDocumentHotbarEntryOptions$PositionChoice Four = new SFDocumentHotbarEntryOptions$PositionChoice("Four", 4, nfb.brwu);
    public static final /* enum */ SFDocumentHotbarEntryOptions$PositionChoice Five = new SFDocumentHotbarEntryOptions$PositionChoice("Five", 5, nfb.brwv);
    public static final /* enum */ SFDocumentHotbarEntryOptions$PositionChoice Six = new SFDocumentHotbarEntryOptions$PositionChoice("Six", 6, nfb.brww);
    public static final /* enum */ SFDocumentHotbarEntryOptions$PositionChoice Seven = new SFDocumentHotbarEntryOptions$PositionChoice("Seven", 7, nfb.brwx);
    public static final /* enum */ SFDocumentHotbarEntryOptions$PositionChoice Eight = new SFDocumentHotbarEntryOptions$PositionChoice("Eight", 8, nfb.brwy);
    public static final /* enum */ SFDocumentHotbarEntryOptions$PositionChoice Nine = new SFDocumentHotbarEntryOptions$PositionChoice("Nine", 9, nfb.brwz);
    public static final /* enum */ SFDocumentHotbarEntryOptions$PositionChoice Ten = new SFDocumentHotbarEntryOptions$PositionChoice("Ten", 10, nfb.brxa);
    private nlg tud;
    private static final /* synthetic */ SFDocumentHotbarEntryOptions$PositionChoice[] amep;

    public static SFDocumentHotbarEntryOptions$PositionChoice[] values() {
        return (SFDocumentHotbarEntryOptions$PositionChoice[])amep.clone();
    }

    public static SFDocumentHotbarEntryOptions$PositionChoice valueOf(String string) {
        return Enum.valueOf(SFDocumentHotbarEntryOptions$PositionChoice.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDocumentHotbarEntryOptions$PositionChoice() {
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
        return SFDocumentHotbarEntryOptions$PositionChoice.class;
    }

    private static /* synthetic */ SFDocumentHotbarEntryOptions$PositionChoice[] mcm() {
        return new SFDocumentHotbarEntryOptions$PositionChoice[]{None, One, Two, Three, Four, Five, Six, Seven, Eight, Nine, Ten};
    }

    static {
        amep = SFDocumentHotbarEntryOptions$PositionChoice.mcm();
    }
}

