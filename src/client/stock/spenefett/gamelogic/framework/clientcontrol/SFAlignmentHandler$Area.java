// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

public final class SFAlignmentHandler$Area
extends Enum {
    public static final /* enum */ SFAlignmentHandler$Area Capital = new SFAlignmentHandler$Area("Capital", 0);
    public static final /* enum */ SFAlignmentHandler$Area Lawful = new SFAlignmentHandler$Area("Lawful", 1);
    public static final /* enum */ SFAlignmentHandler$Area LawfulPlayerCity = new SFAlignmentHandler$Area("LawfulPlayerCity", 2);
    public static final /* enum */ SFAlignmentHandler$Area LawfulVillage = new SFAlignmentHandler$Area("LawfulVillage", 3);
    public static final /* enum */ SFAlignmentHandler$Area Lesser = new SFAlignmentHandler$Area("Lesser", 4);
    public static final /* enum */ SFAlignmentHandler$Area LawfulDungeon = new SFAlignmentHandler$Area("LawfulDungeon", 5);
    public static final /* enum */ SFAlignmentHandler$Area Lawless = new SFAlignmentHandler$Area("Lawless", 6);
    public static final /* enum */ SFAlignmentHandler$Area LawlessDungeon = new SFAlignmentHandler$Area("LawlessDungeon", 7);
    public static final /* enum */ SFAlignmentHandler$Area LawlessVillage = new SFAlignmentHandler$Area("LawlessVillage", 8);
    public static final /* enum */ SFAlignmentHandler$Area LawlessPlayerCity = new SFAlignmentHandler$Area("LawlessPlayerCity", 9);
    public boolean welcome = true;
    private static final /* synthetic */ SFAlignmentHandler$Area[] dbg;

    public static SFAlignmentHandler$Area[] values() {
        return (SFAlignmentHandler$Area[])dbg.clone();
    }

    public static SFAlignmentHandler$Area valueOf(String string) {
        return Enum.valueOf(SFAlignmentHandler$Area.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAlignmentHandler$Area() {
        void var2_-1;
        void var1_-1;
    }

    public void setWelcome(boolean bl) {
        this.welcome = bl;
    }

    public boolean isWelcome() {
        return this.welcome;
    }

    public boolean isLawless() {
        return this.ordinal() > Lesser.ordinal();
    }

    private static /* synthetic */ SFAlignmentHandler$Area[] arg() {
        return new SFAlignmentHandler$Area[]{Capital, Lawful, LawfulPlayerCity, LawfulVillage, Lesser, LawfulDungeon, Lawless, LawlessDungeon, LawlessVillage, LawlessPlayerCity};
    }

    static {
        dbg = SFAlignmentHandler$Area.arg();
    }
}

