// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

public final class SFObjectSpaceInfo$ConfigTypes
extends Enum {
    public static final /* enum */ SFObjectSpaceInfo$ConfigTypes IGNORE = new SFObjectSpaceInfo$ConfigTypes("IGNORE", 0);
    public static final /* enum */ SFObjectSpaceInfo$ConfigTypes SUBSCRIBE = new SFObjectSpaceInfo$ConfigTypes("SUBSCRIBE", 1);
    private static final /* synthetic */ SFObjectSpaceInfo$ConfigTypes[] dpo;

    public static SFObjectSpaceInfo$ConfigTypes[] values() {
        return (SFObjectSpaceInfo$ConfigTypes[])dpo.clone();
    }

    public static SFObjectSpaceInfo$ConfigTypes valueOf(String string) {
        return Enum.valueOf(SFObjectSpaceInfo$ConfigTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFObjectSpaceInfo$ConfigTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFObjectSpaceInfo$ConfigTypes[] aus() {
        return new SFObjectSpaceInfo$ConfigTypes[]{IGNORE, SUBSCRIBE};
    }

    static {
        dpo = SFObjectSpaceInfo$ConfigTypes.aus();
    }
}

