// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.animation.SFAnimationStateManipulator$AnimStateTypes;

public class cjd {
    public static final /* synthetic */ int[] pnw;
    public static final /* synthetic */ int[] pnx;

    static {
        pnx = new int[SFAnimationStateManipulator$AnimStateTypes.values().length];
        try {
            cjd.pnx[SFAnimationStateManipulator$AnimStateTypes.PARTIAL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cjd.pnx[SFAnimationStateManipulator$AnimStateTypes.COPY_PRIMARY_DISCARD_PARTIAL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cjd.pnx[SFAnimationStateManipulator$AnimStateTypes.PRIMARY.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cjd.pnx[SFAnimationStateManipulator$AnimStateTypes.NEW_PRIMARY_DISCARD_PARTIAL.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        pnw = new int[SFMeshObjectConstants$MeshTypes.values().length];
        try {
            cjd.pnw[SFMeshObjectConstants$MeshTypes.MESH_FOR_GROUNDED_MONSTER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cjd.pnw[SFMeshObjectConstants$MeshTypes.MESH_FOR_LOCAL_CREATURE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cjd.pnw[SFMeshObjectConstants$MeshTypes.MESH_FOR_MOUNT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cjd.pnw[SFMeshObjectConstants$MeshTypes.MESH_FOR_PLAYER.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cjd.pnw[SFMeshObjectConstants$MeshTypes.MESH_FOR_WILDLIFE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cjd.pnw[SFMeshObjectConstants$MeshTypes.FIRST_PERSON_HANDS.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cjd.pnw[SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cjd.pnw[SFMeshObjectConstants$MeshTypes.MESH_FOR_AQUATIC_MONSTER.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cjd.pnw[SFMeshObjectConstants$MeshTypes.MESH_FOR_FLYING_MONSTER.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cjd.pnw[SFMeshObjectConstants$MeshTypes.MESH_FOR_VENDOR.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

