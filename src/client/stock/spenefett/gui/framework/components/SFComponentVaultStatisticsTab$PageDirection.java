// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

public final class SFComponentVaultStatisticsTab$PageDirection
extends Enum {
    public static final /* enum */ SFComponentVaultStatisticsTab$PageDirection forward = new SFComponentVaultStatisticsTab$PageDirection("forward", 0);
    public static final /* enum */ SFComponentVaultStatisticsTab$PageDirection backward = new SFComponentVaultStatisticsTab$PageDirection("backward", 1);
    private static final /* synthetic */ SFComponentVaultStatisticsTab$PageDirection[] bbak;

    public static SFComponentVaultStatisticsTab$PageDirection[] values() {
        return (SFComponentVaultStatisticsTab$PageDirection[])bbak.clone();
    }

    public static SFComponentVaultStatisticsTab$PageDirection valueOf(String string) {
        return Enum.valueOf(SFComponentVaultStatisticsTab$PageDirection.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentVaultStatisticsTab$PageDirection() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentVaultStatisticsTab$PageDirection[] prw() {
        return new SFComponentVaultStatisticsTab$PageDirection[]{forward, backward};
    }

    static {
        bbak = SFComponentVaultStatisticsTab$PageDirection.prw();
    }
}

