// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

public final class SFClanBankOperationResultType
extends Enum {
    public static final /* enum */ SFClanBankOperationResultType UNKNOWN_RESULT = new SFClanBankOperationResultType("UNKNOWN_RESULT", 0);
    public static final /* enum */ SFClanBankOperationResultType ERROR_IN_PROCESSING = new SFClanBankOperationResultType("ERROR_IN_PROCESSING", 1);
    public static final /* enum */ SFClanBankOperationResultType REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK = new SFClanBankOperationResultType("REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK", 2);
    public static final /* enum */ SFClanBankOperationResultType REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN = new SFClanBankOperationResultType("REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN", 3);
    public static final /* enum */ SFClanBankOperationResultType VALUE_ALREADY_SET = new SFClanBankOperationResultType("VALUE_ALREADY_SET", 4);
    public static final /* enum */ SFClanBankOperationResultType OPERATION_SUCCESSFULL = new SFClanBankOperationResultType("OPERATION_SUCCESSFULL", 5);
    private static SFClanBankOperationResultType[] lgp;
    private static final /* synthetic */ SFClanBankOperationResultType[] lgq;

    public static SFClanBankOperationResultType[] values() {
        return (SFClanBankOperationResultType[])lgq.clone();
    }

    public static SFClanBankOperationResultType valueOf(String string) {
        return Enum.valueOf(SFClanBankOperationResultType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanBankOperationResultType() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return lgp.length;
    }

    public static final SFClanBankOperationResultType getValueByOrdinal(int n) {
        if (n < 0 || n >= SFClanBankOperationResultType.getValueCount()) {
            assert (false);
            return UNKNOWN_RESULT;
        }
        return lgp[n];
    }

    private static /* synthetic */ SFClanBankOperationResultType[] egb() {
        return new SFClanBankOperationResultType[]{UNKNOWN_RESULT, ERROR_IN_PROCESSING, REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK, REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN, VALUE_ALREADY_SET, OPERATION_SUCCESSFULL};
    }

    static {
        lgq = SFClanBankOperationResultType.egb();
        lgp = (SFClanBankOperationResultType[])SFClanBankOperationResultType.class.getEnumConstants();
    }
}

