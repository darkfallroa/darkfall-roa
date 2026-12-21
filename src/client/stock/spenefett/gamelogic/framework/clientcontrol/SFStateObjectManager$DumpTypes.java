// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

final class SFStateObjectManager$DumpTypes
extends Enum {
    public static final /* enum */ SFStateObjectManager$DumpTypes SUPPRESSED_UPDATE_PROPERTY_IDS = new SFStateObjectManager$DumpTypes("SUPPRESSED_UPDATE_PROPERTY_IDS", 0);
    private static final /* synthetic */ SFStateObjectManager$DumpTypes[] eij;

    public static SFStateObjectManager$DumpTypes[] values() {
        return (SFStateObjectManager$DumpTypes[])eij.clone();
    }

    public static SFStateObjectManager$DumpTypes valueOf(String string) {
        return Enum.valueOf(SFStateObjectManager$DumpTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStateObjectManager$DumpTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFStateObjectManager$DumpTypes[] bgd() {
        return new SFStateObjectManager$DumpTypes[]{SUPPRESSED_UPDATE_PROPERTY_IDS};
    }

    static {
        eij = SFStateObjectManager$DumpTypes.bgd();
    }
}

