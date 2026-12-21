// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.nodevault.SFNodeVault$VaultState;

class qaa {
    static final /* synthetic */ int[] ccon;

    static {
        ccon = new int[SFNodeVault$VaultState.values().length];
        try {
            qaa.ccon[SFNodeVault$VaultState.OPENING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qaa.ccon[SFNodeVault$VaultState.LOOTABLE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

