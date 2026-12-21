// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework;

final class SFClutterizerAnimating$INTERSECTION_TYPE
extends Enum {
    public static final /* enum */ SFClutterizerAnimating$INTERSECTION_TYPE INTERSECTION = new SFClutterizerAnimating$INTERSECTION_TYPE("INTERSECTION", 0);
    public static final /* enum */ SFClutterizerAnimating$INTERSECTION_TYPE NO_INTERSECTION = new SFClutterizerAnimating$INTERSECTION_TYPE("NO_INTERSECTION", 1);
    public static final /* enum */ SFClutterizerAnimating$INTERSECTION_TYPE COINCIDENT = new SFClutterizerAnimating$INTERSECTION_TYPE("COINCIDENT", 2);
    public static final /* enum */ SFClutterizerAnimating$INTERSECTION_TYPE PARALLEL = new SFClutterizerAnimating$INTERSECTION_TYPE("PARALLEL", 3);
    private static final /* synthetic */ SFClutterizerAnimating$INTERSECTION_TYPE[] axfg;

    public static SFClutterizerAnimating$INTERSECTION_TYPE[] values() {
        return (SFClutterizerAnimating$INTERSECTION_TYPE[])axfg.clone();
    }

    public static SFClutterizerAnimating$INTERSECTION_TYPE valueOf(String string) {
        return Enum.valueOf(SFClutterizerAnimating$INTERSECTION_TYPE.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClutterizerAnimating$INTERSECTION_TYPE() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFClutterizerAnimating$INTERSECTION_TYPE[] ouo() {
        return new SFClutterizerAnimating$INTERSECTION_TYPE[]{INTERSECTION, NO_INTERSECTION, COINCIDENT, PARALLEL};
    }

    static {
        axfg = SFClutterizerAnimating$INTERSECTION_TYPE.ouo();
    }
}

