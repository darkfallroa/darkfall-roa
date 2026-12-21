// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

public final class SFClanTag$Category
extends Enum {
    public static final /* enum */ SFClanTag$Category PLAYSTYLE = new SFClanTag$Category("PLAYSTYLE", 0, (nlg)new nmc("Playstyle"));
    public static final /* enum */ SFClanTag$Category CULTURE = new SFClanTag$Category("CULTURE", 1, (nlg)new nmc("Culture"));
    public static final /* enum */ SFClanTag$Category ACTIVITIES = new SFClanTag$Category("ACTIVITIES", 2, (nlg)new nmc("Activities"));
    private final nlg ayav;
    private static final /* synthetic */ SFClanTag$Category[] azgf;

    public static SFClanTag$Category[] values() {
        return (SFClanTag$Category[])azgf.clone();
    }

    public static SFClanTag$Category valueOf(String string) {
        return Enum.valueOf(SFClanTag$Category.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanTag$Category() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.ayav = var3_1;
    }

    public nlg label() {
        return this.ayav;
    }

    private static /* synthetic */ SFClanTag$Category[] pjj() {
        return new SFClanTag$Category[]{PLAYSTYLE, CULTURE, ACTIVITIES};
    }

    static {
        azgf = SFClanTag$Category.pjj();
    }
}

