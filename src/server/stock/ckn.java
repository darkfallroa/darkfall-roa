// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class ckn {
    public final SFStateObjectConstants$StateObjectTypes dHG;
    public final int ObjectType;

    public ckn(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes) {
        this.dHG = sFStateObjectConstants$StateObjectTypes;
        this.ObjectType = 0;
    }

    public ckn(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes, int n2) {
        this.dHG = sFStateObjectConstants$StateObjectTypes;
        this.ObjectType = n2;
    }

    public boolean equals(Object object) {
        if (object instanceof ckn) {
            ckn ckn2 = (ckn)object;
            if (this.dHG == ckn2.dHG && this.ObjectType == ckn2.ObjectType) {
                return true;
            }
        }
        return false;
    }

    public String afP() {
        return this.dHG.name();
    }

    public String getObjectName() {
        return kiv.hC(this.ObjectType);
    }

    public int hashCode() {
        return this.dHG.ordinal();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFStateObjectDefinitionKey: StateObjectType='");
        stringBuilder.append(this.afP());
        if (this.ObjectType > 0) {
            stringBuilder.append("' ObjectType='");
            stringBuilder.append(this.getObjectName());
        }
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

