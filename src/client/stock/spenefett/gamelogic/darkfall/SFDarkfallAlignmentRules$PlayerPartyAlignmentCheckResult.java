// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall;

public final class SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult
extends Enum {
    public static final /* enum */ SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult OK = new SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult("OK", 0);
    public static final /* enum */ SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult LAWFUL_PLAYER_IN_LAWLESS_PARTY = new SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult("LAWFUL_PLAYER_IN_LAWLESS_PARTY", 1);
    public static final /* enum */ SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult LAWLESS_PLAYER_IN_LAWFUL_PARTY = new SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult("LAWLESS_PLAYER_IN_LAWFUL_PARTY", 2);
    private static final /* synthetic */ SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult[] aju;

    public static SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult[] values() {
        return (SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult[])aju.clone();
    }

    public static SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult valueOf(String string) {
        return Enum.valueOf(SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult[] acq() {
        return new SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult[]{OK, LAWFUL_PLAYER_IN_LAWLESS_PARTY, LAWLESS_PLAYER_IN_LAWFUL_PARTY};
    }

    static {
        aju = SFDarkfallAlignmentRules$PlayerPartyAlignmentCheckResult.acq();
    }
}

