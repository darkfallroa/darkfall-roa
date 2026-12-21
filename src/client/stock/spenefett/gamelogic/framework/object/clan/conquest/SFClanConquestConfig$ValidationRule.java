// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.conquest;

public final class SFClanConquestConfig$ValidationRule
extends Enum {
    public static final /* enum */ SFClanConquestConfig$ValidationRule ANY_VALUE = new SFClanConquestConfig$ValidationRule("ANY_VALUE", 0);
    public static final /* enum */ SFClanConquestConfig$ValidationRule POSITIVE_VALUE = new SFClanConquestConfig$ValidationRule("POSITIVE_VALUE", 1);
    public static final /* enum */ SFClanConquestConfig$ValidationRule NON_ZERO_POSITIVE_VALUE = new SFClanConquestConfig$ValidationRule("NON_ZERO_POSITIVE_VALUE", 2);
    public static final /* enum */ SFClanConquestConfig$ValidationRule POSITIVE_VALUE_ZERO_IS_UNLIMITED = new SFClanConquestConfig$ValidationRule("POSITIVE_VALUE_ZERO_IS_UNLIMITED", 3);
    public static final /* enum */ SFClanConquestConfig$ValidationRule PERCENTAGE_VALUE = new SFClanConquestConfig$ValidationRule("PERCENTAGE_VALUE", 4);
    public static final /* enum */ SFClanConquestConfig$ValidationRule PERCENTAGE_VALUE_NO_UPPER_LIMIT = new SFClanConquestConfig$ValidationRule("PERCENTAGE_VALUE_NO_UPPER_LIMIT", 5);
    public static final /* enum */ SFClanConquestConfig$ValidationRule MIN_MAX_RELATION = new SFClanConquestConfig$ValidationRule("MIN_MAX_RELATION", 6);
    public static final /* enum */ SFClanConquestConfig$ValidationRule MAX_MIN_RELATION = new SFClanConquestConfig$ValidationRule("MAX_MIN_RELATION", 7);
    public static final /* enum */ SFClanConquestConfig$ValidationRule ENUMERATION_CONSTANT = new SFClanConquestConfig$ValidationRule("ENUMERATION_CONSTANT", 8);
    public static final /* enum */ SFClanConquestConfig$ValidationRule COMBINATIONAL_PERCENTAGE = new SFClanConquestConfig$ValidationRule("COMBINATIONAL_PERCENTAGE", 9);
    public static final /* enum */ SFClanConquestConfig$ValidationRule RESOURCE_LIST = new SFClanConquestConfig$ValidationRule("RESOURCE_LIST", 10);
    private static final /* synthetic */ SFClanConquestConfig$ValidationRule[] lts;

    public static SFClanConquestConfig$ValidationRule[] values() {
        return (SFClanConquestConfig$ValidationRule[])lts.clone();
    }

    public static SFClanConquestConfig$ValidationRule valueOf(String string) {
        return Enum.valueOf(SFClanConquestConfig$ValidationRule.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanConquestConfig$ValidationRule() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFClanConquestConfig$ValidationRule[] eof() {
        return new SFClanConquestConfig$ValidationRule[]{ANY_VALUE, POSITIVE_VALUE, NON_ZERO_POSITIVE_VALUE, POSITIVE_VALUE_ZERO_IS_UNLIMITED, PERCENTAGE_VALUE, PERCENTAGE_VALUE_NO_UPPER_LIMIT, MIN_MAX_RELATION, MAX_MIN_RELATION, ENUMERATION_CONSTANT, COMBINATIONAL_PERCENTAGE, RESOURCE_LIST};
    }

    static {
        lts = SFClanConquestConfig$ValidationRule.eof();
    }
}

