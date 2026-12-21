// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

public class coc {
    private int hdp = 0;
    private int qjs = -1;
    private int qjt = -1;
    private cob[] qjy = null;
    private SFObjectStateConstants$OperationTypes[] qjz = null;
    private SFObjectStateConstants$EventTypes[] qka = null;

    public int cfp() {
        return this.hdp;
    }

    public void anu(int n) {
        this.hdp = n;
    }

    public int gpe() {
        return this.qjs;
    }

    public void bgk(int n) {
        this.qjs = n;
    }

    public int gpf() {
        return this.qjt;
    }

    public void bgl(int n) {
        this.qjt = n;
    }

    public cob[] gpg() {
        return this.qjy;
    }

    public void aaa(cob[] cobArray) {
        this.qjy = cobArray;
    }

    public SFObjectStateConstants$OperationTypes[] gph() {
        return this.qjz;
    }

    public void aaa(SFObjectStateConstants$OperationTypes[] sFObjectStateConstants$OperationTypesArray) {
        this.qjz = sFObjectStateConstants$OperationTypesArray;
    }

    public SFObjectStateConstants$EventTypes[] gpi() {
        return this.qka;
    }

    public void aaa(SFObjectStateConstants$EventTypes[] sFObjectStateConstants$EventTypesArray) {
        this.qka = sFObjectStateConstants$EventTypesArray;
    }

    public coc gpj() {
        int n;
        int n2;
        cob[] cobArray;
        coc coc2 = new coc();
        coc2.anu(this.hdp);
        coc2.bgk(this.qjs);
        coc2.bgl(this.qjt);
        if (this.qjy != null) {
            cobArray = new cob[this.qjy.length];
            n2 = cobArray.length;
            for (n = 0; n < n2; ++n) {
                cobArray[n] = this.qjy[n].gpd();
            }
            coc2.aaa(cobArray);
        }
        cobArray = new SFObjectStateConstants$OperationTypes[this.qjz.length];
        n2 = cobArray.length;
        for (n = 0; n < n2; ++n) {
            cobArray[n] = this.qjz[n];
        }
        coc2.aaa((SFObjectStateConstants$OperationTypes[])cobArray);
        if (this.qka != null) {
            SFObjectStateConstants$EventTypes[] sFObjectStateConstants$EventTypesArray = new SFObjectStateConstants$EventTypes[this.qka.length];
            int n3 = sFObjectStateConstants$EventTypesArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                sFObjectStateConstants$EventTypesArray[n2] = this.qka[n2];
            }
            coc2.aaa(sFObjectStateConstants$EventTypesArray);
        }
        return coc2;
    }

    public boolean equals(Object object) {
        if (object instanceof coc) {
            int n;
            int n2;
            coc coc2 = (coc)object;
            if (this.hdp != coc2.cfp() || this.qjs != coc2.gpe() || this.qjt != coc2.gpf()) {
                return false;
            }
            if (this.qjy != null) {
                n2 = this.qjy.length;
                for (n = 0; n < n2; ++n) {
                    if (this.qjy[n].equals(coc2.gpg()[n])) continue;
                    return false;
                }
            }
            n2 = this.qjz.length;
            for (n = 0; n < n2; ++n) {
                if (this.qjz[n] == coc2.gph()[n]) continue;
                return false;
            }
            if (this.qka != null) {
                n2 = this.qka.length;
                for (n = 0; n < n2; ++n) {
                    if (this.qka[n] == coc2.gpi()[n]) continue;
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static final int aag(int n, int n2, int n3) {
        int n4 = n3;
        n4 |= n2 << 8;
        return n4 |= n << 16;
    }

    public boolean aag(coa coa2) {
        if (this.qjy == null) {
            return true;
        }
        int n = this.qjy.length;
        for (int i = 0; i < n; ++i) {
            if (this.qjy[i].aag(coa2)) continue;
            return false;
        }
        return true;
    }

    public String toString() {
        assert (this.qjz != null);
        int n = 0;
        if (this.qjy != null) {
            n = this.qjy.length;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFOperationRule: Mode='");
        stringBuilder.append(SFObjectStateConstants.bfx(this.hdp));
        stringBuilder.append("' PreviousValue='");
        stringBuilder.append(this.bgm(this.qjs));
        stringBuilder.append("' NewValue='");
        stringBuilder.append(this.bgm(this.qjt));
        stringBuilder.append("' RequirementCount=");
        stringBuilder.append(n);
        stringBuilder.append(" OperationCount=");
        stringBuilder.append(this.qjz.length);
        stringBuilder.append(" EventCount=");
        if (this.qka != null) {
            stringBuilder.append(this.qjz.length);
        } else {
            stringBuilder.append("0");
        }
        return stringBuilder.toString();
    }

    private String bgm(int n) {
        if (n == 0) {
            return "Any Value";
        }
        return SFObjectStateConstants.add(this.hdp, n);
    }
}

