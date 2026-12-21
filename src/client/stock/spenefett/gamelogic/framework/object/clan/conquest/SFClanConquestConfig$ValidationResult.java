// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan.conquest;

public final class SFClanConquestConfig$ValidationResult
extends Enum {
    public static final /* enum */ SFClanConquestConfig$ValidationResult VALIDATION_FAILED = new SFClanConquestConfig$ValidationResult("VALIDATION_FAILED", 0);
    public static final /* enum */ SFClanConquestConfig$ValidationResult INCORRECT_DATA_TYPE = new SFClanConquestConfig$ValidationResult("INCORRECT_DATA_TYPE", 1);
    public static final /* enum */ SFClanConquestConfig$ValidationResult MUST_BE_POSITIVE_VALUE_INC_ZERO = new SFClanConquestConfig$ValidationResult("MUST_BE_POSITIVE_VALUE_INC_ZERO", 2);
    public static final /* enum */ SFClanConquestConfig$ValidationResult MUST_BE_POSITIVE_VALUE_EXC_ZERO = new SFClanConquestConfig$ValidationResult("MUST_BE_POSITIVE_VALUE_EXC_ZERO", 3);
    public static final /* enum */ SFClanConquestConfig$ValidationResult PERCENTAGE_MUST_BE_BETWEEN_ZERO_AND_ONE_INC = new SFClanConquestConfig$ValidationResult("PERCENTAGE_MUST_BE_BETWEEN_ZERO_AND_ONE_INC", 4);
    public static final /* enum */ SFClanConquestConfig$ValidationResult MINIMUM_GREATER_THAN_MAXIMUM = new SFClanConquestConfig$ValidationResult("MINIMUM_GREATER_THAN_MAXIMUM", 5);
    public static final /* enum */ SFClanConquestConfig$ValidationResult MAXIMUM_LESS_THAN_MINIMUM = new SFClanConquestConfig$ValidationResult("MAXIMUM_LESS_THAN_MINIMUM", 6);
    public static final /* enum */ SFClanConquestConfig$ValidationResult NOT_AN_ENUMERATION_CONSTANT_OF_CORRECT_TYPE = new SFClanConquestConfig$ValidationResult("NOT_AN_ENUMERATION_CONSTANT_OF_CORRECT_TYPE", 7);
    public static final /* enum */ SFClanConquestConfig$ValidationResult TOTAL_OF_ALL_PARTS_MUST_BE_PERCENTAGE_BETWEEN_ZERO_AND_ONE_INC = new SFClanConquestConfig$ValidationResult("TOTAL_OF_ALL_PARTS_MUST_BE_PERCENTAGE_BETWEEN_ZERO_AND_ONE_INC", 8);
    public static final /* enum */ SFClanConquestConfig$ValidationResult NOT_VALID_RESOURCE_NAME_OR_TYPE = new SFClanConquestConfig$ValidationResult("NOT_VALID_RESOURCE_NAME_OR_TYPE", 9);
    public static final /* enum */ SFClanConquestConfig$ValidationResult VALIDATED = new SFClanConquestConfig$ValidationResult("VALIDATED", 10);
    private static final /* synthetic */ SFClanConquestConfig$ValidationResult[] ltr;

    public static SFClanConquestConfig$ValidationResult[] values() {
        return (SFClanConquestConfig$ValidationResult[])ltr.clone();
    }

    public static SFClanConquestConfig$ValidationResult valueOf(String string) {
        return Enum.valueOf(SFClanConquestConfig$ValidationResult.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanConquestConfig$ValidationResult() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFClanConquestConfig$ValidationResult[] eoe() {
        return new SFClanConquestConfig$ValidationResult[]{VALIDATION_FAILED, INCORRECT_DATA_TYPE, MUST_BE_POSITIVE_VALUE_INC_ZERO, MUST_BE_POSITIVE_VALUE_EXC_ZERO, PERCENTAGE_MUST_BE_BETWEEN_ZERO_AND_ONE_INC, MINIMUM_GREATER_THAN_MAXIMUM, MAXIMUM_LESS_THAN_MINIMUM, NOT_AN_ENUMERATION_CONSTANT_OF_CORRECT_TYPE, TOTAL_OF_ALL_PARTS_MUST_BE_PERCENTAGE_BETWEEN_ZERO_AND_ONE_INC, NOT_VALID_RESOURCE_NAME_OR_TYPE, VALIDATED};
    }

    static {
        ltr = SFClanConquestConfig$ValidationResult.eoe();
    }
}

