// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class akb {
    public final SFStateObjectConstants$StateObjectTypes eia;
    public final int eib;

    public akb(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes) {
        this.eia = sFStateObjectConstants$StateObjectTypes;
        this.eib = 0;
    }

    public akb(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes, int n) {
        this.eia = sFStateObjectConstants$StateObjectTypes;
        this.eib = n;
    }

    public boolean equals(Object object) {
        if (object instanceof akb) {
            akb akb2 = (akb)object;
            if (this.eia == akb2.eia && this.eib == akb2.eib) {
                return true;
            }
        }
        return false;
    }

    public String bfz() {
        return this.eia.name();
    }

    public String abn() {
        return bbi.aqq(this.eib);
    }

    public int hashCode() {
        return this.eia.ordinal();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFStateObjectDefinitionKey: StateObjectType='");
        stringBuilder.append(this.bfz());
        if (this.eib > 0) {
            stringBuilder.append("' ObjectType='");
            stringBuilder.append(this.abn());
        }
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

