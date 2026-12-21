// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.character;

public final class SFCharacterToClientSQLResultMessage$ResultTypes
extends Enum {
    public static final /* enum */ SFCharacterToClientSQLResultMessage$ResultTypes SKIN_RESULT = new SFCharacterToClientSQLResultMessage$ResultTypes("SKIN_RESULT", 0);
    public static final /* enum */ SFCharacterToClientSQLResultMessage$ResultTypes CLAN_RELATION = new SFCharacterToClientSQLResultMessage$ResultTypes("CLAN_RELATION", 1);
    private static SFCharacterToClientSQLResultMessage$ResultTypes[] afzg;
    private static final /* synthetic */ SFCharacterToClientSQLResultMessage$ResultTypes[] afzh;

    public static SFCharacterToClientSQLResultMessage$ResultTypes[] values() {
        return (SFCharacterToClientSQLResultMessage$ResultTypes[])afzh.clone();
    }

    public static SFCharacterToClientSQLResultMessage$ResultTypes valueOf(String string) {
        return Enum.valueOf(SFCharacterToClientSQLResultMessage$ResultTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCharacterToClientSQLResultMessage$ResultTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFCharacterToClientSQLResultMessage$ResultTypes fromInt(int n) {
        if (afzg == null) {
            afzg = SFCharacterToClientSQLResultMessage$ResultTypes.values();
        }
        return afzg[n];
    }

    private static /* synthetic */ SFCharacterToClientSQLResultMessage$ResultTypes[] krx() {
        return new SFCharacterToClientSQLResultMessage$ResultTypes[]{SKIN_RESULT, CLAN_RELATION};
    }

    static {
        afzh = SFCharacterToClientSQLResultMessage$ResultTypes.krx();
        afzg = null;
    }
}

