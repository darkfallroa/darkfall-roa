// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

public final class SFComponentEmotePanel$Tab
extends Enum {
    public static final /* enum */ SFComponentEmotePanel$Tab EMOTES = new SFComponentEmotePanel$Tab("EMOTES", 0);
    public static final /* enum */ SFComponentEmotePanel$Tab DYES = new SFComponentEmotePanel$Tab("DYES", 1);
    public static final /* enum */ SFComponentEmotePanel$Tab SPELL_SKINS = new SFComponentEmotePanel$Tab("SPELL_SKINS", 2);
    public static final /* enum */ SFComponentEmotePanel$Tab SKINS = new SFComponentEmotePanel$Tab("SKINS", 3);
    public static final /* enum */ SFComponentEmotePanel$Tab TITLES = new SFComponentEmotePanel$Tab("TITLES", 4);
    public static final /* enum */ SFComponentEmotePanel$Tab EFFECTS = new SFComponentEmotePanel$Tab("EFFECTS", 5);
    private static final /* synthetic */ SFComponentEmotePanel$Tab[] ctid;

    public static SFComponentEmotePanel$Tab[] values() {
        return (SFComponentEmotePanel$Tab[])ctid.clone();
    }

    public static SFComponentEmotePanel$Tab valueOf(String string) {
        return Enum.valueOf(SFComponentEmotePanel$Tab.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentEmotePanel$Tab() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentEmotePanel$Tab[] ycn() {
        return new SFComponentEmotePanel$Tab[]{EMOTES, DYES, SPELL_SKINS, SKINS, TITLES, EFFECTS};
    }

    static {
        ctid = SFComponentEmotePanel$Tab.ycn();
    }
}

