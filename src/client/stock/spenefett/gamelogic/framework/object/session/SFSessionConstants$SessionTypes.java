// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.session;

public final class SFSessionConstants$SessionTypes
extends Enum {
    public static final /* enum */ SFSessionConstants$SessionTypes SESSION_BANK = new SFSessionConstants$SessionTypes("SESSION_BANK", 0);
    public static final /* enum */ SFSessionConstants$SessionTypes SESSION_CONTEXT = new SFSessionConstants$SessionTypes("SESSION_CONTEXT", 1);
    public static final /* enum */ SFSessionConstants$SessionTypes SESSION_CRAFTING = new SFSessionConstants$SessionTypes("SESSION_CRAFTING", 2);
    public static final /* enum */ SFSessionConstants$SessionTypes SESSION_ENCHANTING = new SFSessionConstants$SessionTypes("SESSION_ENCHANTING", 3);
    public static final /* enum */ SFSessionConstants$SessionTypes SESSION_POST = new SFSessionConstants$SessionTypes("SESSION_POST", 4);
    public static final /* enum */ SFSessionConstants$SessionTypes SESSION_STORAGE = new SFSessionConstants$SessionTypes("SESSION_STORAGE", 5);
    public static final /* enum */ SFSessionConstants$SessionTypes SESSION_TRADING = new SFSessionConstants$SessionTypes("SESSION_TRADING", 6);
    public static final /* enum */ SFSessionConstants$SessionTypes SESSION_VENDOR = new SFSessionConstants$SessionTypes("SESSION_VENDOR", 7);
    public static final /* enum */ SFSessionConstants$SessionTypes SESSION_TELEPORTATION_CHAMBER = new SFSessionConstants$SessionTypes("SESSION_TELEPORTATION_CHAMBER", 8);
    public static final /* enum */ SFSessionConstants$SessionTypes SESSION_MARKET = new SFSessionConstants$SessionTypes("SESSION_MARKET", 9);
    private static final /* synthetic */ SFSessionConstants$SessionTypes[] vsb;

    public static SFSessionConstants$SessionTypes[] values() {
        return (SFSessionConstants$SessionTypes[])vsb.clone();
    }

    public static SFSessionConstants$SessionTypes valueOf(String string) {
        return Enum.valueOf(SFSessionConstants$SessionTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSessionConstants$SessionTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFSessionConstants$SessionTypes getSessionType(int n) {
        SFSessionConstants$SessionTypes[] sFSessionConstants$SessionTypesArray = SFSessionConstants$SessionTypes.values();
        if (n < 0 || n >= sFSessionConstants$SessionTypesArray.length) {
            nhv.aav(5, "SessionTypes", "getSessionType() Ordinal is invalid.");
            return null;
        }
        return sFSessionConstants$SessionTypesArray[n];
    }

    private static /* synthetic */ SFSessionConstants$SessionTypes[] ike() {
        return new SFSessionConstants$SessionTypes[]{SESSION_BANK, SESSION_CONTEXT, SESSION_CRAFTING, SESSION_ENCHANTING, SESSION_POST, SESSION_STORAGE, SESSION_TRADING, SESSION_VENDOR, SESSION_TELEPORTATION_CHAMBER, SESSION_MARKET};
    }

    static {
        vsb = SFSessionConstants$SessionTypes.ike();
    }
}

