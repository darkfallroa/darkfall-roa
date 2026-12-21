// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.manager;

public final class SFCommandConstants$TeamCommandTypes
extends Enum {
    public static final /* enum */ SFCommandConstants$TeamCommandTypes CREATE = new SFCommandConstants$TeamCommandTypes("CREATE", 0);
    public static final /* enum */ SFCommandConstants$TeamCommandTypes JOIN = new SFCommandConstants$TeamCommandTypes("JOIN", 1);
    public static final /* enum */ SFCommandConstants$TeamCommandTypes LEAVE = new SFCommandConstants$TeamCommandTypes("LEAVE", 2);
    public static final /* enum */ SFCommandConstants$TeamCommandTypes LIST = new SFCommandConstants$TeamCommandTypes("LIST", 3);
    public static final /* enum */ SFCommandConstants$TeamCommandTypes REMOVE = new SFCommandConstants$TeamCommandTypes("REMOVE", 4);
    private static final /* synthetic */ SFCommandConstants$TeamCommandTypes[] ozn;

    public static SFCommandConstants$TeamCommandTypes[] values() {
        return (SFCommandConstants$TeamCommandTypes[])ozn.clone();
    }

    public static SFCommandConstants$TeamCommandTypes valueOf(String string) {
        return Enum.valueOf(SFCommandConstants$TeamCommandTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCommandConstants$TeamCommandTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFCommandConstants$TeamCommandTypes getTeamCommandType(int n) {
        SFCommandConstants$TeamCommandTypes[] sFCommandConstants$TeamCommandTypesArray = SFCommandConstants$TeamCommandTypes.values();
        if (n < 0 || n >= sFCommandConstants$TeamCommandTypesArray.length) {
            return null;
        }
        return sFCommandConstants$TeamCommandTypesArray[n];
    }

    public static SFCommandConstants$TeamCommandTypes getTeamCommandType(String string) {
        if (string == null) {
            return null;
        }
        SFCommandConstants$TeamCommandTypes[] sFCommandConstants$TeamCommandTypesArray = SFCommandConstants$TeamCommandTypes.values();
        int n = sFCommandConstants$TeamCommandTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFCommandConstants$TeamCommandTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFCommandConstants$TeamCommandTypesArray[i];
        }
        return null;
    }

    private static /* synthetic */ SFCommandConstants$TeamCommandTypes[] fvt() {
        return new SFCommandConstants$TeamCommandTypes[]{CREATE, JOIN, LEAVE, LIST, REMOVE};
    }

    static {
        ozn = SFCommandConstants$TeamCommandTypes.fvt();
    }
}

