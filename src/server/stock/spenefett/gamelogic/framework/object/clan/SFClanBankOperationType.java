// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

public enum SFClanBankOperationType {
    GetBankOperationPolicy,
    ChangeBankOperationPolicy;

    private static SFClanBankOperationType[] lGE;

    public static final int getValueCount() {
        return lGE.length;
    }

    public static final SFClanBankOperationType getValueByOrdinal(int n2) {
        return lGE[n2];
    }

    public static boolean isValidOrdinal(int n2) {
        return n2 >= 0 && n2 < SFClanBankOperationType.getValueCount();
    }

    public String getOperationName() {
        switch (this) {
            case GetBankOperationPolicy: {
                return "Get_Bank_Policy";
            }
            case ChangeBankOperationPolicy: {
                return "Change_Bank_Policy";
            }
        }
        return "Unknown_Operation";
    }

    static {
        lGE = (SFClanBankOperationType[])SFClanBankOperationType.class.getEnumConstants();
    }
}

