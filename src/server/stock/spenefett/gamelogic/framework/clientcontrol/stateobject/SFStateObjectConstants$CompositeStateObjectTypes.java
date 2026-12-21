// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.stateobject;

public enum SFStateObjectConstants$CompositeStateObjectTypes {
    CONQUEST_RABBIT_INFO,
    PARTY_MEMBER_INFO;


    public static SFStateObjectConstants$CompositeStateObjectTypes getCompositeStateObjectType(int n2) {
        SFStateObjectConstants$CompositeStateObjectTypes[] sFStateObjectConstants$CompositeStateObjectTypesArray = SFStateObjectConstants$CompositeStateObjectTypes.values();
        if (n2 < 0 || n2 >= sFStateObjectConstants$CompositeStateObjectTypesArray.length) {
            dkh.c(5, "CompositeStateObjectTypes", "getCompositeStateObjectType() Ordinal is invalid.");
            return null;
        }
        return sFStateObjectConstants$CompositeStateObjectTypesArray[n2];
    }
}

