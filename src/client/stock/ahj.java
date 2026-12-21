// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class ahj {
    public final SFStateObjectConstants$EventPropertyTypes dhr;
    public final int[] dhs;

    public ahj(SFStateObjectConstants$EventPropertyTypes eventPropertyTypes, int[] nArray) {
        this.dhr = eventPropertyTypes;
        this.dhs = nArray;
    }

    public boolean afm(int n) {
        int n2 = this.dhs.length;
        for (int i = 0; i < n2; ++i) {
            if (this.dhs[i] != n) continue;
            return true;
        }
        return false;
    }

    public boolean equals(Object object) {
        if (object instanceof ahj) {
            ahj ahj2 = (ahj)object;
            if (ahj2.dhr != this.dhr) {
                return false;
            }
            if (ahj2.dhs.length != this.dhs.length) {
                return false;
            }
            int n = this.dhs.length;
            for (int i = 0; i < n; ++i) {
                if (this.dhs[i] == ahj2.dhs[i]) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    public String ass() {
        return this.dhr.name();
    }

    public String afn(int n) {
        switch (this.dhr) {
            case ATTRIBUTE: {
                return SFAttributeTypes.adx(n);
            }
        }
        return "" + n;
    }

    public String toString() {
        assert (this.dhr != null);
        assert (this.dhs != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFEventPropertySet: ");
        stringBuilder.append("EventPropertyType='");
        stringBuilder.append(this.ass());
        stringBuilder.append("' PropertyIDs=[");
        int n = this.dhs.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append("'");
            stringBuilder.append(this.afn(this.dhs[i]));
            stringBuilder.append("'");
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

