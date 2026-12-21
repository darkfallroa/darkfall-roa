// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.worldobject.representation;

public final class SFSphereShapeRepresentationObject$RepresentationTypes
extends Enum {
    public static final /* enum */ SFSphereShapeRepresentationObject$RepresentationTypes NORMAL = new SFSphereShapeRepresentationObject$RepresentationTypes("NORMAL", 0);
    public static final /* enum */ SFSphereShapeRepresentationObject$RepresentationTypes CITY_SPHERE = new SFSphereShapeRepresentationObject$RepresentationTypes("CITY_SPHERE", 1);
    private static final /* synthetic */ SFSphereShapeRepresentationObject$RepresentationTypes[] aacl;

    public static SFSphereShapeRepresentationObject$RepresentationTypes[] values() {
        return (SFSphereShapeRepresentationObject$RepresentationTypes[])aacl.clone();
    }

    public static SFSphereShapeRepresentationObject$RepresentationTypes valueOf(String string) {
        return Enum.valueOf(SFSphereShapeRepresentationObject$RepresentationTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFSphereShapeRepresentationObject$RepresentationTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFSphereShapeRepresentationObject$RepresentationTypes[] jzu() {
        return new SFSphereShapeRepresentationObject$RepresentationTypes[]{NORMAL, CITY_SPHERE};
    }

    static {
        aacl = SFSphereShapeRepresentationObject$RepresentationTypes.jzu();
    }
}

