// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

public final class SFOutSocket$OutSocketTypes
extends Enum {
    public static final /* enum */ SFOutSocket$OutSocketTypes CLIENT = new SFOutSocket$OutSocketTypes("CLIENT", 0);
    public static final /* enum */ SFOutSocket$OutSocketTypes ATTRIBUTEINFOHARVESTER = new SFOutSocket$OutSocketTypes("ATTRIBUTEINFOHARVESTER", 1);
    public static final /* enum */ SFOutSocket$OutSocketTypes FUNCTIONGENERATOR = new SFOutSocket$OutSocketTypes("FUNCTIONGENERATOR", 2);
    public static final /* enum */ SFOutSocket$OutSocketTypes SPENETESTER = new SFOutSocket$OutSocketTypes("SPENETESTER", 3);
    public static final /* enum */ SFOutSocket$OutSocketTypes STANDALONE = new SFOutSocket$OutSocketTypes("STANDALONE", 4);
    public static final /* enum */ SFOutSocket$OutSocketTypes XMLEDITOR = new SFOutSocket$OutSocketTypes("XMLEDITOR", 5);
    public static final /* enum */ SFOutSocket$OutSocketTypes DEV_SERVER_1 = new SFOutSocket$OutSocketTypes("DEV_SERVER_1", 6);
    public static final /* enum */ SFOutSocket$OutSocketTypes DEV_SERVER_2 = new SFOutSocket$OutSocketTypes("DEV_SERVER_2", 7);
    public static final /* enum */ SFOutSocket$OutSocketTypes DEV_SERVER_3 = new SFOutSocket$OutSocketTypes("DEV_SERVER_3", 8);
    private static final /* synthetic */ SFOutSocket$OutSocketTypes[] btjj;

    public static SFOutSocket$OutSocketTypes[] values() {
        return (SFOutSocket$OutSocketTypes[])btjj.clone();
    }

    public static SFOutSocket$OutSocketTypes valueOf(String string) {
        return Enum.valueOf(SFOutSocket$OutSocketTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFOutSocket$OutSocketTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFOutSocket$OutSocketTypes[] sha() {
        return new SFOutSocket$OutSocketTypes[]{CLIENT, ATTRIBUTEINFOHARVESTER, FUNCTIONGENERATOR, SPENETESTER, STANDALONE, XMLEDITOR, DEV_SERVER_1, DEV_SERVER_2, DEV_SERVER_3};
    }

    static {
        btjj = SFOutSocket$OutSocketTypes.sha();
    }
}

