// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.worldobject.representation.SFSphereShapeRepresentationObject$RepresentationTypes;

class ml {
    static final /* synthetic */ int[] uS;

    static {
        uS = new int[SFSphereShapeRepresentationObject$RepresentationTypes.values().length];
        try {
            ml.uS[SFSphereShapeRepresentationObject$RepresentationTypes.NORMAL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ml.uS[SFSphereShapeRepresentationObject$RepresentationTypes.CITY_SPHERE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

