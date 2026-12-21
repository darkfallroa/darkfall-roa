// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.message.character.SFCharacterToClientSQLResultMessage$ResultTypes;

class cuw {
    static final /* synthetic */ int[] rqx;
    static final /* synthetic */ int[] rqy;

    static {
        rqy = new int[SFPhysicalObject$Aspects.values().length];
        try {
            cuw.rqy[SFPhysicalObject$Aspects.ASPECT_SELECTED_SKILL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        rqx = new int[SFCharacterToClientSQLResultMessage$ResultTypes.values().length];
        try {
            cuw.rqx[SFCharacterToClientSQLResultMessage$ResultTypes.SKIN_RESULT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

