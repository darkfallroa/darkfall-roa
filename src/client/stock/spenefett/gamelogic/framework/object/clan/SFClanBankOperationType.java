// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

public final class SFClanBankOperationType
extends Enum {
    public static final /* enum */ SFClanBankOperationType GetBankOperationPolicy = new SFClanBankOperationType("GetBankOperationPolicy", 0);
    public static final /* enum */ SFClanBankOperationType ChangeBankOperationPolicy = new SFClanBankOperationType("ChangeBankOperationPolicy", 1);
    private static SFClanBankOperationType[] lgs;
    private static final /* synthetic */ SFClanBankOperationType[] lgt;

    public static SFClanBankOperationType[] values() {
        return (SFClanBankOperationType[])lgt.clone();
    }

    public static SFClanBankOperationType valueOf(String string) {
        return Enum.valueOf(SFClanBankOperationType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanBankOperationType() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return lgs.length;
    }

    public static final SFClanBankOperationType getValueByOrdinal(int n) {
        return lgs[n];
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFClanBankOperationType.getValueCount();
    }

    public String getOperationName() {
        switch (this.ordinal()) {
            case 0: {
                return "Get_Bank_Policy";
            }
            case 1: {
                return "Change_Bank_Policy";
            }
        }
        return "Unknown_Operation";
    }

    private static /* synthetic */ SFClanBankOperationType[] egc() {
        return new SFClanBankOperationType[]{GetBankOperationPolicy, ChangeBankOperationPolicy};
    }

    static {
        lgt = SFClanBankOperationType.egc();
        lgs = (SFClanBankOperationType[])SFClanBankOperationType.class.getEnumConstants();
    }
}

