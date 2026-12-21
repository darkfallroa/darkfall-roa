// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.worldevent;

public final class SFWorldEventTier
extends Enum {
    public static final /* enum */ SFWorldEventTier LESSER = new SFWorldEventTier("LESSER", 0, "lesser");
    public static final /* enum */ SFWorldEventTier STANDARD = new SFWorldEventTier("STANDARD", 1, "standard");
    public static final /* enum */ SFWorldEventTier COLOSSAL = new SFWorldEventTier("COLOSSAL", 2, "colossal");
    private final String zlp;
    private static final /* synthetic */ SFWorldEventTier[] zlq;

    public static SFWorldEventTier[] values() {
        return (SFWorldEventTier[])zlq.clone();
    }

    public static SFWorldEventTier valueOf(String string) {
        return Enum.valueOf(SFWorldEventTier.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFWorldEventTier() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.zlp = var3_1;
    }

    public String getDisplayName() {
        return this.zlp;
    }

    public static SFWorldEventTier fromString(String string) {
        for (SFWorldEventTier sFWorldEventTier : SFWorldEventTier.values()) {
            if (!sFWorldEventTier.name().equalsIgnoreCase(string)) continue;
            return sFWorldEventTier;
        }
        return null;
    }

    private static /* synthetic */ SFWorldEventTier[] jqy() {
        return new SFWorldEventTier[]{LESSER, STANDARD, COLOSSAL};
    }

    static {
        zlq = SFWorldEventTier.jqy();
    }
}

