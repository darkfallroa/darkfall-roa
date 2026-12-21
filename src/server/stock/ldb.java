// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient$RandomAnimationTypes;
import spenefett.util.animation.SFAnimationStateManipulator$AnimStateTypes;

class ldb {
    static final /* synthetic */ int[] sj;
    static final /* synthetic */ int[] kVg;
    static final /* synthetic */ int[] kVh;

    static {
        kVh = new int[SFAnimatedMeshObjectClient$RandomAnimationTypes.values().length];
        try {
            ldb.kVh[SFAnimatedMeshObjectClient$RandomAnimationTypes.RANDOM_IDLES.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.kVh[SFAnimatedMeshObjectClient$RandomAnimationTypes.RANDOM_ACTION.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.kVh[SFAnimatedMeshObjectClient$RandomAnimationTypes.RANDOM_ATTACK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.kVh[SFAnimatedMeshObjectClient$RandomAnimationTypes.RANDOM_RIDER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.kVh[SFAnimatedMeshObjectClient$RandomAnimationTypes.RANDOM_DEATH.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.kVh[SFAnimatedMeshObjectClient$RandomAnimationTypes.RANDOM_MOUNT.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        kVg = new int[SFAnimationStateManipulator$AnimStateTypes.values().length];
        try {
            ldb.kVg[SFAnimationStateManipulator$AnimStateTypes.PARTIAL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.kVg[SFAnimationStateManipulator$AnimStateTypes.COPY_PRIMARY_DISCARD_PARTIAL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.kVg[SFAnimationStateManipulator$AnimStateTypes.PRIMARY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.kVg[SFAnimationStateManipulator$AnimStateTypes.NEW_PRIMARY_DISCARD_PARTIAL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        sj = new int[SFMeshObjectConstants$MeshTypes.values().length];
        try {
            ldb.sj[SFMeshObjectConstants$MeshTypes.MESH_FOR_GROUNDED_MONSTER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.sj[SFMeshObjectConstants$MeshTypes.MESH_FOR_LOCAL_CREATURE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.sj[SFMeshObjectConstants$MeshTypes.MESH_FOR_MOUNT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.sj[SFMeshObjectConstants$MeshTypes.MESH_FOR_PLAYER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.sj[SFMeshObjectConstants$MeshTypes.MESH_FOR_WILDLIFE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.sj[SFMeshObjectConstants$MeshTypes.FIRST_PERSON_HANDS.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.sj[SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.sj[SFMeshObjectConstants$MeshTypes.MESH_FOR_AQUATIC_MONSTER.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.sj[SFMeshObjectConstants$MeshTypes.MESH_FOR_FLYING_MONSTER.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ldb.sj[SFMeshObjectConstants$MeshTypes.MESH_FOR_VENDOR.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

