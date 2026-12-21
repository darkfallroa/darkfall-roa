// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util.animation;

public final class SFAnimationQueue$QueueTypes
extends Enum {
    public static final /* enum */ SFAnimationQueue$QueueTypes PRIMARY = new SFAnimationQueue$QueueTypes("PRIMARY", 0);
    public static final /* enum */ SFAnimationQueue$QueueTypes PARTIAL = new SFAnimationQueue$QueueTypes("PARTIAL", 1);
    private static final /* synthetic */ SFAnimationQueue$QueueTypes[] bugn;

    public static SFAnimationQueue$QueueTypes[] values() {
        return (SFAnimationQueue$QueueTypes[])bugn.clone();
    }

    public static SFAnimationQueue$QueueTypes valueOf(String string) {
        return Enum.valueOf(SFAnimationQueue$QueueTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAnimationQueue$QueueTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAnimationQueue$QueueTypes[] sny() {
        return new SFAnimationQueue$QueueTypes[]{PRIMARY, PARTIAL};
    }

    static {
        bugn = SFAnimationQueue$QueueTypes.sny();
    }
}

