// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class SFDocumentHotbarEntryOptions$WeaponBarColumnChoice
extends Enum
implements ndw {
    public static final /* enum */ SFDocumentHotbarEntryOptions$WeaponBarColumnChoice One = new SFDocumentHotbarEntryOptions$WeaponBarColumnChoice("One", 0, nfb.brwr);
    public static final /* enum */ SFDocumentHotbarEntryOptions$WeaponBarColumnChoice Two = new SFDocumentHotbarEntryOptions$WeaponBarColumnChoice("Two", 1, nfb.brws);
    public static final /* enum */ SFDocumentHotbarEntryOptions$WeaponBarColumnChoice Three = new SFDocumentHotbarEntryOptions$WeaponBarColumnChoice("Three", 2, nfb.brwt);
    public static final /* enum */ SFDocumentHotbarEntryOptions$WeaponBarColumnChoice Four = new SFDocumentHotbarEntryOptions$WeaponBarColumnChoice("Four", 3, nfb.brwu);
    public static final /* enum */ SFDocumentHotbarEntryOptions$WeaponBarColumnChoice Five = new SFDocumentHotbarEntryOptions$WeaponBarColumnChoice("Five", 4, nfb.brwv);
    public static final /* enum */ SFDocumentHotbarEntryOptions$WeaponBarColumnChoice Six = new SFDocumentHotbarEntryOptions$WeaponBarColumnChoice("Six", 5, nfb.brww);
    private nlg tud;
    private static final /* synthetic */ SFDocumentHotbarEntryOptions$WeaponBarColumnChoice[] ameq;

    public static SFDocumentHotbarEntryOptions$WeaponBarColumnChoice[] values() {
        return (SFDocumentHotbarEntryOptions$WeaponBarColumnChoice[])ameq.clone();
    }

    public static SFDocumentHotbarEntryOptions$WeaponBarColumnChoice valueOf(String string) {
        return Enum.valueOf(SFDocumentHotbarEntryOptions$WeaponBarColumnChoice.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDocumentHotbarEntryOptions$WeaponBarColumnChoice() {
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
        return SFDocumentHotbarEntryOptions$WeaponBarColumnChoice.class;
    }

    private static /* synthetic */ SFDocumentHotbarEntryOptions$WeaponBarColumnChoice[] mcn() {
        return new SFDocumentHotbarEntryOptions$WeaponBarColumnChoice[]{One, Two, Three, Four, Five, Six};
    }

    static {
        ameq = SFDocumentHotbarEntryOptions$WeaponBarColumnChoice.mcn();
    }
}

