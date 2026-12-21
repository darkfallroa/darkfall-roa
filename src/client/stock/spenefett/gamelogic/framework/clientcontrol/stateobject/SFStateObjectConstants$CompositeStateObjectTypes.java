// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.stateobject;

public final class SFStateObjectConstants$CompositeStateObjectTypes
extends Enum {
    public static final /* enum */ SFStateObjectConstants$CompositeStateObjectTypes CONQUEST_RABBIT_INFO = new SFStateObjectConstants$CompositeStateObjectTypes("CONQUEST_RABBIT_INFO", 0);
    public static final /* enum */ SFStateObjectConstants$CompositeStateObjectTypes PARTY_MEMBER_INFO = new SFStateObjectConstants$CompositeStateObjectTypes("PARTY_MEMBER_INFO", 1);
    public static final /* enum */ SFStateObjectConstants$CompositeStateObjectTypes PARTY_LINK_LEADER_INFO = new SFStateObjectConstants$CompositeStateObjectTypes("PARTY_LINK_LEADER_INFO", 2);
    private static final /* synthetic */ SFStateObjectConstants$CompositeStateObjectTypes[] gzm;

    public static SFStateObjectConstants$CompositeStateObjectTypes[] values() {
        return (SFStateObjectConstants$CompositeStateObjectTypes[])gzm.clone();
    }

    public static SFStateObjectConstants$CompositeStateObjectTypes valueOf(String string) {
        return Enum.valueOf(SFStateObjectConstants$CompositeStateObjectTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStateObjectConstants$CompositeStateObjectTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFStateObjectConstants$CompositeStateObjectTypes getCompositeStateObjectType(int n) {
        SFStateObjectConstants$CompositeStateObjectTypes[] sFStateObjectConstants$CompositeStateObjectTypesArray = SFStateObjectConstants$CompositeStateObjectTypes.values();
        if (n < 0 || n >= sFStateObjectConstants$CompositeStateObjectTypesArray.length) {
            nhv.aav(5, "CompositeStateObjectTypes", "getCompositeStateObjectType() Ordinal is invalid.");
            return null;
        }
        return sFStateObjectConstants$CompositeStateObjectTypesArray[n];
    }

    private static /* synthetic */ SFStateObjectConstants$CompositeStateObjectTypes[] ccu() {
        return new SFStateObjectConstants$CompositeStateObjectTypes[]{CONQUEST_RABBIT_INFO, PARTY_MEMBER_INFO, PARTY_LINK_LEADER_INFO};
    }

    static {
        gzm = SFStateObjectConstants$CompositeStateObjectTypes.ccu();
    }
}

