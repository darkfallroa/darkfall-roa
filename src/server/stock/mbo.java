// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanBankOperationType;

public class mbo {
    public static final /* synthetic */ int[] lGr;

    static {
        lGr = new int[SFClanBankOperationType.values().length];
        try {
            mbo.lGr[SFClanBankOperationType.GetBankOperationPolicy.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mbo.lGr[SFClanBankOperationType.ChangeBankOperationPolicy.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

