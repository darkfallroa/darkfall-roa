// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class aka {
    public SFStateObjectConstants$StateObjectTypes ehu = null;
    public int ehv = 0;
    public int ObjectType = 0;
    public ajk[] ehw = null;
    public ajl[] ehx = null;
    private akb ehy = null;

    public boolean bfw() {
        if (this.ehw != null && this.ehw.length > 0) {
            return true;
        }
        return this.ehx != null && this.ehx.length > 0;
    }

    public String bfx() {
        return ahw.afr(this.ehv);
    }

    public String abn() {
        return bbi.aqq(this.ObjectType);
    }

    public ajk aaa(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes) {
        assert (sFStateObjectConstants$EventPropertyTypes != null);
        if (this.ehw != null) {
            int n = this.ehw.length;
            for (int i = 0; i < n; ++i) {
                if (this.ehw[i].dhr != sFStateObjectConstants$EventPropertyTypes) continue;
                return this.ehw[i];
            }
        }
        return null;
    }

    public ajl aaa(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes, int n) {
        assert (sFStateObjectConstants$EventPropertyTypes != null);
        assert (n > 0);
        if (this.ehx != null) {
            ahj[] ahjArray = null;
            int n2 = this.ehx.length;
            for (int i = 0; i < n2; ++i) {
                ahjArray = this.ehx[i].eea;
                int n3 = ahjArray.length;
                for (int j = 0; j < n3; ++j) {
                    if (ahjArray[j].dhr != sFStateObjectConstants$EventPropertyTypes || !ahjArray[j].afm(n)) continue;
                    return this.ehx[i];
                }
            }
        }
        return null;
    }

    public akb bfy() {
        if (this.ehy == null) {
            this.ehy = new akb(this.ehu, this.ObjectType);
        }
        return this.ehy;
    }

    public String bfz() {
        return this.ehu.name();
    }

    public String toString() {
        int n;
        int n2;
        assert (this.ehu != null);
        assert (this.ehv > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFStateObjectDefinition: StateObjectType='");
        stringBuilder.append(this.bfz());
        if (this.ObjectType > 0) {
            stringBuilder.append("' ObjectType='");
            stringBuilder.append(this.abn());
        }
        stringBuilder.append("' KeyType='");
        stringBuilder.append(this.bfx());
        stringBuilder.append("' GeneralPropertyDefinitions=[");
        if (this.ehw != null) {
            n2 = this.ehw.length;
            for (n = 0; n < n2; ++n) {
                if (n > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append(this.ehw[n]);
            }
        }
        stringBuilder.append("] SpecificPropertyDefinitions=[");
        if (this.ehx != null) {
            n2 = this.ehx.length;
            for (n = 0; n < n2; ++n) {
                if (n > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append(this.ehx[n]);
            }
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    protected void aaa(aka aka2) {
        aka2.ehu = this.ehu;
        aka2.ehv = this.ehv;
        aka2.ObjectType = this.ObjectType;
        aka2.ehw = this.ehw;
        aka2.ehx = this.ehx;
    }
}

