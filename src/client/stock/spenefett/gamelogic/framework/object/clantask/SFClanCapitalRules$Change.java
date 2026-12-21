// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clantask;

public final class SFClanCapitalRules$Change
extends Enum {
    public static final /* enum */ SFClanCapitalRules$Change OK = new SFClanCapitalRules$Change("OK", 0);
    public static final /* enum */ SFClanCapitalRules$Change DISABLED = new SFClanCapitalRules$Change("DISABLED", 1);
    public static final /* enum */ SFClanCapitalRules$Change UNAVAILABLE = new SFClanCapitalRules$Change("UNAVAILABLE", 2);
    public static final /* enum */ SFClanCapitalRules$Change NO_RIGHT = new SFClanCapitalRules$Change("NO_RIGHT", 3);
    public static final /* enum */ SFClanCapitalRules$Change NOT_OWNED = new SFClanCapitalRules$Change("NOT_OWNED", 4);
    public static final /* enum */ SFClanCapitalRules$Change UNCHANGED = new SFClanCapitalRules$Change("UNCHANGED", 5);
    public static final /* enum */ SFClanCapitalRules$Change COOLDOWN = new SFClanCapitalRules$Change("COOLDOWN", 6);
    private static final /* synthetic */ SFClanCapitalRules$Change[] cmxo;

    public static SFClanCapitalRules$Change[] values() {
        return (SFClanCapitalRules$Change[])cmxo.clone();
    }

    public static SFClanCapitalRules$Change valueOf(String string) {
        return Enum.valueOf(SFClanCapitalRules$Change.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanCapitalRules$Change() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFClanCapitalRules$Change[] wsv() {
        return new SFClanCapitalRules$Change[]{OK, DISABLED, UNAVAILABLE, NO_RIGHT, NOT_OWNED, UNCHANGED, COOLDOWN};
    }

    static {
        cmxo = SFClanCapitalRules$Change.wsv();
    }
}

