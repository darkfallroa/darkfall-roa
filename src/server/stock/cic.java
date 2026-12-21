// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$CompositeStateObjectTypes;

class cic {
    static final /* synthetic */ int[] dFC;

    static {
        dFC = new int[SFStateObjectConstants$CompositeStateObjectTypes.values().length];
        try {
            cic.dFC[SFStateObjectConstants$CompositeStateObjectTypes.CONQUEST_RABBIT_INFO.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cic.dFC[SFStateObjectConstants$CompositeStateObjectTypes.PARTY_MEMBER_INFO.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

