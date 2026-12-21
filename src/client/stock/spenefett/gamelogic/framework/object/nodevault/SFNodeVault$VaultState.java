// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.nodevault;

public final class SFNodeVault$VaultState
extends Enum {
    public static final /* enum */ SFNodeVault$VaultState IDLE = new SFNodeVault$VaultState("IDLE", 0);
    public static final /* enum */ SFNodeVault$VaultState OPENING = new SFNodeVault$VaultState("OPENING", 1);
    public static final /* enum */ SFNodeVault$VaultState LOOTABLE = new SFNodeVault$VaultState("LOOTABLE", 2);
    private static final /* synthetic */ SFNodeVault$VaultState[] ccnc;

    public static SFNodeVault$VaultState[] values() {
        return (SFNodeVault$VaultState[])ccnc.clone();
    }

    public static SFNodeVault$VaultState valueOf(String string) {
        return Enum.valueOf(SFNodeVault$VaultState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFNodeVault$VaultState() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFNodeVault$VaultState[] uqc() {
        return new SFNodeVault$VaultState[]{IDLE, OPENING, LOOTABLE};
    }

    static {
        ccnc = SFNodeVault$VaultState.uqc();
    }
}

