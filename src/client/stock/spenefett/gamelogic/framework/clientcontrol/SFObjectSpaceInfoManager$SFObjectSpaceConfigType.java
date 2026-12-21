// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

public final class SFObjectSpaceInfoManager$SFObjectSpaceConfigType
extends Enum {
    public static final /* enum */ SFObjectSpaceInfoManager$SFObjectSpaceConfigType IGNORE = new SFObjectSpaceInfoManager$SFObjectSpaceConfigType("IGNORE", 0);
    public static final /* enum */ SFObjectSpaceInfoManager$SFObjectSpaceConfigType SUBSCRIBE = new SFObjectSpaceInfoManager$SFObjectSpaceConfigType("SUBSCRIBE", 1);
    private static final /* synthetic */ SFObjectSpaceInfoManager$SFObjectSpaceConfigType[] dps;

    public static SFObjectSpaceInfoManager$SFObjectSpaceConfigType[] values() {
        return (SFObjectSpaceInfoManager$SFObjectSpaceConfigType[])dps.clone();
    }

    public static SFObjectSpaceInfoManager$SFObjectSpaceConfigType valueOf(String string) {
        return Enum.valueOf(SFObjectSpaceInfoManager$SFObjectSpaceConfigType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFObjectSpaceInfoManager$SFObjectSpaceConfigType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFObjectSpaceInfoManager$SFObjectSpaceConfigType[] aut() {
        return new SFObjectSpaceInfoManager$SFObjectSpaceConfigType[]{IGNORE, SUBSCRIBE};
    }

    static {
        dps = SFObjectSpaceInfoManager$SFObjectSpaceConfigType.aut();
    }
}

