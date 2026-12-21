// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

public class aqf {
    private int JK = 0;
    private int aOE = -1;
    private int JL = -1;
    private cdr[] aOF = null;
    private SFObjectStateConstants$OperationTypes[] aOG = null;
    private SFObjectStateConstants$EventTypes[] aOH = null;

    public int ll() {
        return this.JK;
    }

    public void bC(int n2) {
        this.JK = n2;
    }

    public int By() {
        return this.aOE;
    }

    public void eS(int n2) {
        this.aOE = n2;
    }

    public int lm() {
        return this.JL;
    }

    public void bD(int n2) {
        this.JL = n2;
    }

    public cdr[] Bz() {
        return this.aOF;
    }

    public void a(cdr[] cdrArray) {
        this.aOF = cdrArray;
    }

    public SFObjectStateConstants$OperationTypes[] BA() {
        return this.aOG;
    }

    public void a(SFObjectStateConstants$OperationTypes[] sFObjectStateConstants$OperationTypesArray) {
        this.aOG = sFObjectStateConstants$OperationTypesArray;
    }

    public SFObjectStateConstants$EventTypes[] BB() {
        return this.aOH;
    }

    public void a(SFObjectStateConstants$EventTypes[] sFObjectStateConstants$EventTypesArray) {
        this.aOH = sFObjectStateConstants$EventTypesArray;
    }

    public aqf BC() {
        int n2;
        int n3;
        cdr[] cdrArray;
        aqf aqf2 = new aqf();
        aqf2.bC(this.JK);
        aqf2.eS(this.aOE);
        aqf2.bD(this.JL);
        if (this.aOF != null) {
            cdrArray = new cdr[this.aOF.length];
            n3 = cdrArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                cdrArray[n2] = this.aOF[n2].acd();
            }
            aqf2.a(cdrArray);
        }
        cdrArray = new SFObjectStateConstants$OperationTypes[this.aOG.length];
        n3 = cdrArray.length;
        for (n2 = 0; n2 < n3; ++n2) {
            cdrArray[n2] = this.aOG[n2];
        }
        aqf2.a((SFObjectStateConstants$OperationTypes[])cdrArray);
        if (this.aOH != null) {
            SFObjectStateConstants$EventTypes[] sFObjectStateConstants$EventTypesArray = new SFObjectStateConstants$EventTypes[this.aOH.length];
            int n4 = sFObjectStateConstants$EventTypesArray.length;
            for (n3 = 0; n3 < n4; ++n3) {
                sFObjectStateConstants$EventTypesArray[n3] = this.aOH[n3];
            }
            aqf2.a(sFObjectStateConstants$EventTypesArray);
        }
        return aqf2;
    }

    public boolean equals(Object object) {
        if (object instanceof aqf) {
            int n2;
            int n3;
            aqf aqf2 = (aqf)object;
            if (this.JK != aqf2.ll() || this.aOE != aqf2.By() || this.JL != aqf2.lm()) {
                return false;
            }
            if (this.aOF != null) {
                n3 = this.aOF.length;
                for (n2 = 0; n2 < n3; ++n2) {
                    if (this.aOF[n2].equals(aqf2.Bz()[n2])) continue;
                    return false;
                }
            }
            n3 = this.aOG.length;
            for (n2 = 0; n2 < n3; ++n2) {
                if (this.aOG[n2] == aqf2.BA()[n2]) continue;
                return false;
            }
            if (this.aOH != null) {
                n3 = this.aOH.length;
                for (n2 = 0; n2 < n3; ++n2) {
                    if (this.aOH[n2] == aqf2.BB()[n2]) continue;
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static final int g(int n2, int n3, int n4) {
        int n5 = n4;
        n5 |= n3 << 8;
        return n5 |= n2 << 16;
    }

    public boolean g(ikp ikp2) {
        if (this.aOF == null) {
            return true;
        }
        int n2 = this.aOF.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (this.aOF[i2].g(ikp2)) continue;
            return false;
        }
        return true;
    }

    public String toString() {
        assert (this.aOG != null);
        int n2 = 0;
        if (this.aOF != null) {
            n2 = this.aOF.length;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFOperationRule: Mode='");
        stringBuilder.append(bwm.jL(this.JK));
        stringBuilder.append("' PreviousValue='");
        stringBuilder.append(this.eT(this.aOE));
        stringBuilder.append("' NewValue='");
        stringBuilder.append(this.eT(this.JL));
        stringBuilder.append("' RequirementCount=");
        stringBuilder.append(n2);
        stringBuilder.append(" OperationCount=");
        stringBuilder.append(this.aOG.length);
        stringBuilder.append(" EventCount=");
        if (this.aOH != null) {
            stringBuilder.append(this.aOG.length);
        } else {
            stringBuilder.append("0");
        }
        return stringBuilder.toString();
    }

    private String eT(int n2) {
        if (n2 == 0) {
            return "Any Value";
        }
        return bwm.N(this.JK, n2);
    }
}

