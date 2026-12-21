// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.rewardgenerator;

public final class SFRewardSourceType
extends Enum {
    public static final /* enum */ SFRewardSourceType Unknown = new SFRewardSourceType("Unknown", 0);
    public static final /* enum */ SFRewardSourceType Village = new SFRewardSourceType("Village", 1);
    private static final /* synthetic */ SFRewardSourceType[] voy;

    public static SFRewardSourceType[] values() {
        return (SFRewardSourceType[])voy.clone();
    }

    public static SFRewardSourceType valueOf(String string) {
        return Enum.valueOf(SFRewardSourceType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFRewardSourceType() {
        void var2_-1;
        void var1_-1;
    }

    public static SFRewardSourceType getValueByOrdinal(int n) {
        if (n > SFRewardSourceType.values().length || n < 0) {
            return Unknown;
        }
        return SFRewardSourceType.values()[n];
    }

    private static /* synthetic */ SFRewardSourceType[] iii() {
        return new SFRewardSourceType[]{Unknown, Village};
    }

    static {
        voy = SFRewardSourceType.iii();
    }
}

