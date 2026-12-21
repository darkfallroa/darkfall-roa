// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;

public class evq {
    private SFObjectStateConstants$EventTypes fDv = null;
    private ezg[] fDw = null;
    private oh[] fDx = null;

    public SFObjectStateConstants$EventTypes aIT() {
        return this.fDv;
    }

    public void c(SFObjectStateConstants$EventTypes sFObjectStateConstants$EventTypes) {
        this.fDv = sFObjectStateConstants$EventTypes;
    }

    public ezg[] aIU() {
        return this.fDw;
    }

    public void a(ezg[] ezgArray) {
        this.fDw = ezgArray;
    }

    public oh[] aIV() {
        return this.fDx;
    }

    public void a(oh[] ohArray) {
        this.fDx = ohArray;
    }

    public evq aIW() {
        assert (this.fDv != null);
        assert (this.fDw != null);
        assert (this.fDx != null);
        evq evq2 = new evq();
        evq2.c(this.fDv);
        ezg[] ezgArray = new ezg[this.fDw.length];
        int n2 = ezgArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            ezgArray[i2] = this.fDw[i2].aKW();
        }
        evq2.a(ezgArray);
        oh[] ohArray = new oh[this.fDx.length];
        int n3 = ohArray.length;
        for (n2 = 0; n2 < n3; ++n2) {
            ohArray[n2] = this.fDx[n2].ln();
        }
        evq2.a(ohArray);
        return evq2;
    }

    public boolean equals(Object object) {
        assert (this.fDw != null);
        assert (this.fDx != null);
        if (object instanceof evq) {
            int n2;
            evq evq2 = (evq)object;
            if (this.fDv != evq2.aIT()) {
                return false;
            }
            int n3 = this.fDw.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (this.fDw[n2].equals(evq2.aIU()[n2])) continue;
                return false;
            }
            n3 = this.fDx.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (this.fDx[n2].equals(evq2.aIV()[n2])) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    public boolean a(bga bga2) {
        if (this.fDw == null) {
            return true;
        }
        int n2 = this.fDw.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.fDw[i2].a(bga2)) continue;
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFStateChangeRule: Event='");
        stringBuilder.append((Object)this.fDv);
        stringBuilder.append("' RequirementCount=");
        stringBuilder.append(this.fDw.length);
        stringBuilder.append(" StateChangeCount=");
        stringBuilder.append(this.fDx.length);
        return stringBuilder.toString();
    }
}

