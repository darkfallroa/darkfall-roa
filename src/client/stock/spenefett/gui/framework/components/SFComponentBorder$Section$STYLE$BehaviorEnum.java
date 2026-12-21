// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

public final class SFComponentBorder$Section$STYLE$BehaviorEnum
extends Enum {
    public static final /* enum */ SFComponentBorder$Section$STYLE$BehaviorEnum None = new SFComponentBorder$Section$STYLE$BehaviorEnum("None", 0);
    public static final /* enum */ SFComponentBorder$Section$STYLE$BehaviorEnum Move = new SFComponentBorder$Section$STYLE$BehaviorEnum("Move", 1);
    public static final /* enum */ SFComponentBorder$Section$STYLE$BehaviorEnum Size = new SFComponentBorder$Section$STYLE$BehaviorEnum("Size", 2);
    private static final /* synthetic */ SFComponentBorder$Section$STYLE$BehaviorEnum[] ayyo;

    public static SFComponentBorder$Section$STYLE$BehaviorEnum[] values() {
        return (SFComponentBorder$Section$STYLE$BehaviorEnum[])ayyo.clone();
    }

    public static SFComponentBorder$Section$STYLE$BehaviorEnum valueOf(String string) {
        return Enum.valueOf(SFComponentBorder$Section$STYLE$BehaviorEnum.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentBorder$Section$STYLE$BehaviorEnum() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFComponentBorder$Section$STYLE$BehaviorEnum[] pix() {
        return new SFComponentBorder$Section$STYLE$BehaviorEnum[]{None, Move, Size};
    }

    static {
        ayyo = SFComponentBorder$Section$STYLE$BehaviorEnum.pix();
    }
}

