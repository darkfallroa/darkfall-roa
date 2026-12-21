// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.pet;

public final class SFPetMessenger$CreateRoute
extends Enum {
    public static final /* enum */ SFPetMessenger$CreateRoute LOCAL = new SFPetMessenger$CreateRoute("LOCAL", 0);
    public static final /* enum */ SFPetMessenger$CreateRoute RELAY = new SFPetMessenger$CreateRoute("RELAY", 1);
    public static final /* enum */ SFPetMessenger$CreateRoute FALLBACK = new SFPetMessenger$CreateRoute("FALLBACK", 2);
    private static final /* synthetic */ SFPetMessenger$CreateRoute[] clcf;

    public static SFPetMessenger$CreateRoute[] values() {
        return (SFPetMessenger$CreateRoute[])clcf.clone();
    }

    public static SFPetMessenger$CreateRoute valueOf(String string) {
        return Enum.valueOf(SFPetMessenger$CreateRoute.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFPetMessenger$CreateRoute() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFPetMessenger$CreateRoute[] wgk() {
        return new SFPetMessenger$CreateRoute[]{LOCAL, RELAY, FALLBACK};
    }

    static {
        clcf = SFPetMessenger$CreateRoute.wgk();
    }
}

