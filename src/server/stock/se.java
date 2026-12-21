// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$EventPropertyTypes;

public class se {
    public final SFStateObjectConstants$EventPropertyTypes NM;
    public final int[] NN;

    public se(SFStateObjectConstants$EventPropertyTypes sFStateObjectConstants$EventPropertyTypes, int[] nArray) {
        this.NM = sFStateObjectConstants$EventPropertyTypes;
        this.NN = nArray;
    }

    public boolean bP(int n2) {
        int n3 = this.NN.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (this.NN[i2] != n2) continue;
            return true;
        }
        return false;
    }

    public boolean equals(Object object) {
        if (object instanceof se) {
            se se2 = (se)object;
            if (se2.NM != this.NM) {
                return false;
            }
            if (se2.NN.length != this.NN.length) {
                return false;
            }
            int n2 = this.NN.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (this.NN[i2] == se2.NN[i2]) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    public String getEventPropertyName() {
        return this.NM.name();
    }

    public String bQ(int n2) {
        switch (this.NM) {
            case ATTRIBUTE: {
                return nc.bg(n2);
            }
        }
        return "" + n2;
    }

    public String toString() {
        assert (this.NM != null);
        assert (this.NN != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFEventPropertySet: ");
        stringBuilder.append("EventPropertyType='");
        stringBuilder.append(this.getEventPropertyName());
        stringBuilder.append("' PropertyIDs=[");
        int n2 = this.NN.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append("'");
            stringBuilder.append(this.bQ(this.NN[i2]));
            stringBuilder.append("'");
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

