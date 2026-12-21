// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class SFStore$Expected
extends Enum {
    public static final /* enum */ SFStore$Expected Success = new SFStore$Expected("Success", 0);
    public static final /* enum */ SFStore$Expected Failure = new SFStore$Expected("Failure", 1);
    public static final /* enum */ SFStore$Expected Neither = new SFStore$Expected("Neither", 2);
    private static final /* synthetic */ SFStore$Expected[] aopr;

    public static SFStore$Expected[] values() {
        return (SFStore$Expected[])aopr.clone();
    }

    public static SFStore$Expected valueOf(String string) {
        return Enum.valueOf(SFStore$Expected.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStore$Expected() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFStore$Expected[] mov() {
        return new SFStore$Expected[]{Success, Failure, Neither};
    }

    static {
        aopr = SFStore$Expected.mov();
    }
}

