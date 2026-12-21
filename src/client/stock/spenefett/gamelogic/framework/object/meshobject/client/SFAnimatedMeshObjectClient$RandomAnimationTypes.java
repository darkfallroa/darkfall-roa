// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.meshobject.client;

public final class SFAnimatedMeshObjectClient$RandomAnimationTypes
extends Enum {
    public static final /* enum */ SFAnimatedMeshObjectClient$RandomAnimationTypes RANDOM_IDLES = new SFAnimatedMeshObjectClient$RandomAnimationTypes("RANDOM_IDLES", 0);
    public static final /* enum */ SFAnimatedMeshObjectClient$RandomAnimationTypes RANDOM_ACTION = new SFAnimatedMeshObjectClient$RandomAnimationTypes("RANDOM_ACTION", 1);
    public static final /* enum */ SFAnimatedMeshObjectClient$RandomAnimationTypes RANDOM_ATTACK = new SFAnimatedMeshObjectClient$RandomAnimationTypes("RANDOM_ATTACK", 2);
    public static final /* enum */ SFAnimatedMeshObjectClient$RandomAnimationTypes RANDOM_RIDER = new SFAnimatedMeshObjectClient$RandomAnimationTypes("RANDOM_RIDER", 3);
    public static final /* enum */ SFAnimatedMeshObjectClient$RandomAnimationTypes RANDOM_DEATH = new SFAnimatedMeshObjectClient$RandomAnimationTypes("RANDOM_DEATH", 4);
    public static final /* enum */ SFAnimatedMeshObjectClient$RandomAnimationTypes RANDOM_MOUNT = new SFAnimatedMeshObjectClient$RandomAnimationTypes("RANDOM_MOUNT", 5);
    private static final /* synthetic */ SFAnimatedMeshObjectClient$RandomAnimationTypes[] pny;

    public static SFAnimatedMeshObjectClient$RandomAnimationTypes[] values() {
        return (SFAnimatedMeshObjectClient$RandomAnimationTypes[])pny.clone();
    }

    public static SFAnimatedMeshObjectClient$RandomAnimationTypes valueOf(String string) {
        return Enum.valueOf(SFAnimatedMeshObjectClient$RandomAnimationTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAnimatedMeshObjectClient$RandomAnimationTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAnimatedMeshObjectClient$RandomAnimationTypes[] gcx() {
        return new SFAnimatedMeshObjectClient$RandomAnimationTypes[]{RANDOM_IDLES, RANDOM_ACTION, RANDOM_ATTACK, RANDOM_RIDER, RANDOM_DEATH, RANDOM_MOUNT};
    }

    static {
        pny = SFAnimatedMeshObjectClient$RandomAnimationTypes.gcx();
    }
}

