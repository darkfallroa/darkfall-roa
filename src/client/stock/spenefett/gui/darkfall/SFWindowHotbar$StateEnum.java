// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class SFWindowHotbar$StateEnum
extends Enum
implements ndw {
    public static final /* enum */ SFWindowHotbar$StateEnum Collapsed = new SFWindowHotbar$StateEnum("Collapsed", 0);
    public static final /* enum */ SFWindowHotbar$StateEnum ExpandedLeft = new SFWindowHotbar$StateEnum("ExpandedLeft", 1);
    public static final /* enum */ SFWindowHotbar$StateEnum ExpandedRight = new SFWindowHotbar$StateEnum("ExpandedRight", 2);
    private static final /* synthetic */ SFWindowHotbar$StateEnum[] aovc;

    public static SFWindowHotbar$StateEnum[] values() {
        return (SFWindowHotbar$StateEnum[])aovc.clone();
    }

    public static SFWindowHotbar$StateEnum valueOf(String string) {
        return Enum.valueOf(SFWindowHotbar$StateEnum.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFWindowHotbar$StateEnum() {
        void var2_-1;
        void var1_-1;
    }

    @Override
    public String utterDisplayName() {
        return "";
    }

    @Override
    public Class getEnumClass() {
        return SFWindowHotbar$StateEnum.class;
    }

    private static /* synthetic */ SFWindowHotbar$StateEnum[] mpz() {
        return new SFWindowHotbar$StateEnum[]{Collapsed, ExpandedLeft, ExpandedRight};
    }

    static {
        aovc = SFWindowHotbar$StateEnum.mpz();
    }
}

