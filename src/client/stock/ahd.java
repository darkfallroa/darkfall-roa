// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$CompositeStateObjectTypes;

class ahd {
    static final /* synthetic */ int[] dgt;

    static {
        dgt = new int[SFStateObjectConstants$CompositeStateObjectTypes.values().length];
        try {
            ahd.dgt[SFStateObjectConstants$CompositeStateObjectTypes.CONQUEST_RABBIT_INFO.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ahd.dgt[SFStateObjectConstants$CompositeStateObjectTypes.PARTY_LINK_LEADER_INFO.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ahd.dgt[SFStateObjectConstants$CompositeStateObjectTypes.PARTY_MEMBER_INFO.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

