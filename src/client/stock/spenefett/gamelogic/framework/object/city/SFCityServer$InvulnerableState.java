// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.city;

public final class SFCityServer$InvulnerableState
extends Enum {
    public static final /* enum */ SFCityServer$InvulnerableState Active = new SFCityServer$InvulnerableState("Active", 0);
    public static final /* enum */ SFCityServer$InvulnerableState Inactive = new SFCityServer$InvulnerableState("Inactive", 1);
    public static final /* enum */ SFCityServer$InvulnerableState Invulnerable = new SFCityServer$InvulnerableState("Invulnerable", 2);
    private static final /* synthetic */ SFCityServer$InvulnerableState[] kzy;

    public static SFCityServer$InvulnerableState[] values() {
        return (SFCityServer$InvulnerableState[])kzy.clone();
    }

    public static SFCityServer$InvulnerableState valueOf(String string) {
        return Enum.valueOf(SFCityServer$InvulnerableState.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCityServer$InvulnerableState() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFCityServer$InvulnerableState[] ech() {
        return new SFCityServer$InvulnerableState[]{Active, Inactive, Invulnerable};
    }

    static {
        kzy = SFCityServer$InvulnerableState.ech();
    }
}

