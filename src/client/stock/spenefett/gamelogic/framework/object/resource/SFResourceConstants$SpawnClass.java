// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

public final class SFResourceConstants$SpawnClass
extends Enum {
    public static final /* enum */ SFResourceConstants$SpawnClass VERY_EASY = new SFResourceConstants$SpawnClass("VERY_EASY", 0);
    public static final /* enum */ SFResourceConstants$SpawnClass EASY = new SFResourceConstants$SpawnClass("EASY", 1);
    public static final /* enum */ SFResourceConstants$SpawnClass MEDIUM = new SFResourceConstants$SpawnClass("MEDIUM", 2);
    public static final /* enum */ SFResourceConstants$SpawnClass HARD = new SFResourceConstants$SpawnClass("HARD", 3);
    public static final /* enum */ SFResourceConstants$SpawnClass VERY_HARD = new SFResourceConstants$SpawnClass("VERY_HARD", 4);
    private static final /* synthetic */ SFResourceConstants$SpawnClass[] ckll;

    public static SFResourceConstants$SpawnClass[] values() {
        return (SFResourceConstants$SpawnClass[])ckll.clone();
    }

    public static SFResourceConstants$SpawnClass valueOf(String string) {
        return Enum.valueOf(SFResourceConstants$SpawnClass.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFResourceConstants$SpawnClass() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFResourceConstants$SpawnClass[] vzv() {
        return new SFResourceConstants$SpawnClass[]{VERY_EASY, EASY, MEDIUM, HARD, VERY_HARD};
    }

    static {
        ckll = SFResourceConstants$SpawnClass.vzv();
    }
}

