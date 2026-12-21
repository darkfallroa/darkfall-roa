// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.windowfactories;

public final class SFFactoryOfWindowForCharacterPane$Kind
extends Enum {
    public static final /* enum */ SFFactoryOfWindowForCharacterPane$Kind RESEARCH = new SFFactoryOfWindowForCharacterPane$Kind("RESEARCH", 0);
    public static final /* enum */ SFFactoryOfWindowForCharacterPane$Kind SKINS = new SFFactoryOfWindowForCharacterPane$Kind("SKINS", 1);
    public static final /* enum */ SFFactoryOfWindowForCharacterPane$Kind TITLES = new SFFactoryOfWindowForCharacterPane$Kind("TITLES", 2);
    public static final /* enum */ SFFactoryOfWindowForCharacterPane$Kind EFFECTS = new SFFactoryOfWindowForCharacterPane$Kind("EFFECTS", 3);
    private static final /* synthetic */ SFFactoryOfWindowForCharacterPane$Kind[] avua;

    public static SFFactoryOfWindowForCharacterPane$Kind[] values() {
        return (SFFactoryOfWindowForCharacterPane$Kind[])avua.clone();
    }

    public static SFFactoryOfWindowForCharacterPane$Kind valueOf(String string) {
        return Enum.valueOf(SFFactoryOfWindowForCharacterPane$Kind.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFFactoryOfWindowForCharacterPane$Kind() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFFactoryOfWindowForCharacterPane$Kind[] orf() {
        return new SFFactoryOfWindowForCharacterPane$Kind[]{RESEARCH, SKINS, TITLES, EFFECTS};
    }

    static {
        avua = SFFactoryOfWindowForCharacterPane$Kind.orf();
    }
}

