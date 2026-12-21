// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.session;

public enum SFSessionConstants$SessionTypes {
    SESSION_BANK,
    SESSION_CONTEXT,
    SESSION_CRAFTING,
    SESSION_ENCHANTING,
    SESSION_POST,
    SESSION_STORAGE,
    SESSION_TRADING,
    SESSION_VENDOR,
    SESSION_TELEPORTATION_CHAMBER;


    public static SFSessionConstants$SessionTypes getSessionType(int n2) {
        SFSessionConstants$SessionTypes[] sFSessionConstants$SessionTypesArray = SFSessionConstants$SessionTypes.values();
        if (n2 < 0 || n2 >= sFSessionConstants$SessionTypesArray.length) {
            dkh.c(5, "SessionTypes", "getSessionType() Ordinal is invalid.");
            return null;
        }
        return sFSessionConstants$SessionTypesArray[n2];
    }
}

