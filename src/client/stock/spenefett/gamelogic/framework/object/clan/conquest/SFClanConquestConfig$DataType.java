// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.conquest;

public final class SFClanConquestConfig$DataType
extends Enum {
    public static final /* enum */ SFClanConquestConfig$DataType TIMER = new SFClanConquestConfig$DataType("TIMER", 0);
    public static final /* enum */ SFClanConquestConfig$DataType INTEGER = new SFClanConquestConfig$DataType("INTEGER", 1);
    public static final /* enum */ SFClanConquestConfig$DataType FLOAT = new SFClanConquestConfig$DataType("FLOAT", 2);
    public static final /* enum */ SFClanConquestConfig$DataType BOOLEAN = new SFClanConquestConfig$DataType("BOOLEAN", 3);
    public static final /* enum */ SFClanConquestConfig$DataType STRING = new SFClanConquestConfig$DataType("STRING", 4);
    public static final /* enum */ SFClanConquestConfig$DataType INTEGER_ARRAY = new SFClanConquestConfig$DataType("INTEGER_ARRAY", 5);
    public static final /* enum */ SFClanConquestConfig$DataType ENUMERATION = new SFClanConquestConfig$DataType("ENUMERATION", 6);
    private static final /* synthetic */ SFClanConquestConfig$DataType[] ltk;

    public static SFClanConquestConfig$DataType[] values() {
        return (SFClanConquestConfig$DataType[])ltk.clone();
    }

    public static SFClanConquestConfig$DataType valueOf(String string) {
        return Enum.valueOf(SFClanConquestConfig$DataType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanConquestConfig$DataType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFClanConquestConfig$DataType[] enz() {
        return new SFClanConquestConfig$DataType[]{TIMER, INTEGER, FLOAT, BOOLEAN, STRING, INTEGER_ARRAY, ENUMERATION};
    }

    static {
        ltk = SFClanConquestConfig$DataType.enz();
    }
}

