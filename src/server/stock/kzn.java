// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class kzn {
    public SFStateObjectConstants$StateObjectTypes dHG = null;
    public int gYN = 0;
    public int ObjectType = 0;
    public kjw[] kRc = null;
    public gfa[] kRd = null;
    private ckn kRe = null;

    public boolean ciP() {
        if (this.kRc != null && this.kRc.length > 0) {
            return true;
        }
        return this.kRd != null && this.kRd.length > 0;
    }

    public String getKeyName() {
        return awq.gk(this.gYN);
    }

    public String getObjectName() {
        return kiv.hC(this.ObjectType);
    }

    public kjw a(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes) {
        assert (sFStateObjectConstants$EventPropertyTypes != null);
        if (this.kRc != null) {
            int n2 = this.kRc.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (this.kRc[i2].NM != sFStateObjectConstants$EventPropertyTypes) continue;
                return this.kRc[i2];
            }
        }
        return null;
    }

    public gfa c(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes, int n2) {
        assert (sFStateObjectConstants$EventPropertyTypes != null);
        assert (n2 > 0);
        if (this.kRd != null) {
            se[] seArray = null;
            int n3 = this.kRd.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                seArray = this.kRd[i2].hhp;
                int n4 = seArray.length;
                for (int i3 = 0; i3 < n4; ++i3) {
                    if (seArray[i3].NM != sFStateObjectConstants$EventPropertyTypes || !seArray[i3].bP(n2)) continue;
                    return this.kRd[i2];
                }
            }
        }
        return null;
    }

    public ckn ciQ() {
        if (this.kRe == null) {
            this.kRe = new ckn(this.dHG, this.ObjectType);
        }
        return this.kRe;
    }

    public String afP() {
        return this.dHG.name();
    }

    public String toString() {
        int n2;
        int n3;
        assert (this.dHG != null);
        assert (this.gYN > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFStateObjectDefinition: StateObjectType='");
        stringBuilder.append(this.afP());
        if (this.ObjectType > 0) {
            stringBuilder.append("' ObjectType='");
            stringBuilder.append(this.getObjectName());
        }
        stringBuilder.append("' KeyType='");
        stringBuilder.append(this.getKeyName());
        stringBuilder.append("' GeneralPropertyDefinitions=[");
        if (this.kRc != null) {
            n3 = this.kRc.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (n2 > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append(this.kRc[n2]);
            }
        }
        stringBuilder.append("] SpecificPropertyDefinitions=[");
        if (this.kRd != null) {
            n3 = this.kRd.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (n2 > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append(this.kRd[n2]);
            }
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    protected void a(kzn kzn2) {
        kzn2.dHG = this.dHG;
        kzn2.gYN = this.gYN;
        kzn2.ObjectType = this.ObjectType;
        kzn2.kRc = this.kRc;
        kzn2.kRd = this.kRd;
    }
}

