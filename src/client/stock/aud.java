// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class aud
extends auw {
    public int ID = 0;
    public String gnq = null;
    public int ResourceType = 0;
    public int aigi = 0;
    public SFVector3 Position = null;
    public boolean gnr = false;

    public aud() {
        super(SFStateObjectConstants$EventPropertyTypes.ANNOTATION);
        this.grj = new auy[3];
        this.grj[0] = new auy(this, 1);
        this.grj[1] = new auy(this, 2);
        this.grj[2] = new auy(this, 4);
    }

    @Override
    public atj alf(int n) {
        asx asx2 = new asx();
        asx2.dhv = this.caz();
        if (this.alz(1) > n && !this.gri) {
            asx2.goz = 1;
            asx2.ID = this.ID;
            asx2.gnq = this.gnq;
            asx2.ResourceType = this.ResourceType;
            asx2.Position = this.Position;
            asx2.gnr = this.gnr;
            asx2.aigi = this.aigi;
            return asx2;
        }
        if (this.alz(2) > n && !this.gri) {
            asx2.goz = 2;
            asx2.ID = this.ID;
            asx2.gnq = this.gnq;
            asx2.ResourceType = this.ResourceType;
            asx2.Position = this.Position;
            asx2.gnr = this.gnr;
            asx2.aigi = this.aigi;
        }
        if (this.alz(4) > n && this.gri) {
            if (this.amd(n)) {
                return null;
            }
            asx2.goz = 4;
            asx2.ID = this.ID;
        }
        if (asx2.ID == 0) {
            return null;
        }
        return asx2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAnnotationEventProperty: ID=");
        stringBuilder.append(this.ID);
        stringBuilder.append(" Text='");
        stringBuilder.append(this.gnq);
        stringBuilder.append("' ResourceType='");
        stringBuilder.append(SFGamelogicInfo.sby().dww(this.ResourceType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

