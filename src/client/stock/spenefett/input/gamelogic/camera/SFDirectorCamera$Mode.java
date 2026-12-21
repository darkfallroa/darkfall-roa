// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.gamelogic.camera;

public final class SFDirectorCamera$Mode
extends Enum {
    public static final /* enum */ SFDirectorCamera$Mode FREE = new SFDirectorCamera$Mode("FREE", 0);
    public static final /* enum */ SFDirectorCamera$Mode ORBIT = new SFDirectorCamera$Mode("ORBIT", 1);
    public static final /* enum */ SFDirectorCamera$Mode FOLLOW = new SFDirectorCamera$Mode("FOLLOW", 2);
    public static final /* enum */ SFDirectorCamera$Mode PLAYBACK = new SFDirectorCamera$Mode("PLAYBACK", 3);
    private static final /* synthetic */ SFDirectorCamera$Mode[] ckyx;

    public static SFDirectorCamera$Mode[] values() {
        return (SFDirectorCamera$Mode[])ckyx.clone();
    }

    public static SFDirectorCamera$Mode valueOf(String string) {
        return Enum.valueOf(SFDirectorCamera$Mode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFDirectorCamera$Mode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFDirectorCamera$Mode[] wdw() {
        return new SFDirectorCamera$Mode[]{FREE, ORBIT, FOLLOW, PLAYBACK};
    }

    static {
        ckyx = SFDirectorCamera$Mode.wdw();
    }
}

