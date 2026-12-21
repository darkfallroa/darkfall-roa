// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.tactics;

final class SFAICitizenStrollTactic$StrollState
extends Enum {
    public static final /* enum */ SFAICitizenStrollTactic$StrollState FLEEING = new SFAICitizenStrollTactic$StrollState("FLEEING", 0);
    public static final /* enum */ SFAICitizenStrollTactic$StrollState PAUSING = new SFAICitizenStrollTactic$StrollState("PAUSING", 1);
    public static final /* enum */ SFAICitizenStrollTactic$StrollState REQUESTING_PATH = new SFAICitizenStrollTactic$StrollState("REQUESTING_PATH", 2);
    public static final /* enum */ SFAICitizenStrollTactic$StrollState WALKING = new SFAICitizenStrollTactic$StrollState("WALKING", 3);
    private static final /* synthetic */ SFAICitizenStrollTactic$StrollState[] ccjt;

    public static SFAICitizenStrollTactic$StrollState[] values() {
        return (SFAICitizenStrollTactic$StrollState[])ccjt.clone();
    }

    public static SFAICitizenStrollTactic$StrollState valueOf(String string) {
        return Enum.valueOf(SFAICitizenStrollTactic$StrollState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAICitizenStrollTactic$StrollState() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAICitizenStrollTactic$StrollState[] ukv() {
        return new SFAICitizenStrollTactic$StrollState[]{FLEEING, PAUSING, REQUESTING_PATH, WALKING};
    }

    static {
        ccjt = SFAICitizenStrollTactic$StrollState.ukv();
    }
}

