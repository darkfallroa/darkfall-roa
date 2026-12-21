// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util.animation;

public final class SFAnimationStateManipulator$AnimStateTypes
extends Enum {
    public static final /* enum */ SFAnimationStateManipulator$AnimStateTypes PRIMARY = new SFAnimationStateManipulator$AnimStateTypes("PRIMARY", 0);
    public static final /* enum */ SFAnimationStateManipulator$AnimStateTypes PARTIAL = new SFAnimationStateManipulator$AnimStateTypes("PARTIAL", 1);
    public static final /* enum */ SFAnimationStateManipulator$AnimStateTypes NEW_PRIMARY_DISCARD_PARTIAL = new SFAnimationStateManipulator$AnimStateTypes("NEW_PRIMARY_DISCARD_PARTIAL", 2);
    public static final /* enum */ SFAnimationStateManipulator$AnimStateTypes COPY_PRIMARY_DISCARD_PARTIAL = new SFAnimationStateManipulator$AnimStateTypes("COPY_PRIMARY_DISCARD_PARTIAL", 3);
    private static final /* synthetic */ SFAnimationStateManipulator$AnimStateTypes[] buhy;

    public static SFAnimationStateManipulator$AnimStateTypes[] values() {
        return (SFAnimationStateManipulator$AnimStateTypes[])buhy.clone();
    }

    public static SFAnimationStateManipulator$AnimStateTypes valueOf(String string) {
        return Enum.valueOf(SFAnimationStateManipulator$AnimStateTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAnimationStateManipulator$AnimStateTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAnimationStateManipulator$AnimStateTypes[] sox() {
        return new SFAnimationStateManipulator$AnimStateTypes[]{PRIMARY, PARTIAL, NEW_PRIMARY_DISCARD_PARTIAL, COPY_PRIMARY_DISCARD_PARTIAL};
    }

    static {
        buhy = SFAnimationStateManipulator$AnimStateTypes.sox();
    }
}

