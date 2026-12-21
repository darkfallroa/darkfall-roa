// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;

public class coo {
    private SFObjectStateConstants$EventTypes qln = null;
    private col[] qlo = null;
    private com[] qlp = null;

    public SFObjectStateConstants$EventTypes gqb() {
        return this.qln;
    }

    public void aac(SFObjectStateConstants$EventTypes sFObjectStateConstants$EventTypes) {
        this.qln = sFObjectStateConstants$EventTypes;
    }

    public col[] gqc() {
        return this.qlo;
    }

    public void aaa(col[] colArray) {
        this.qlo = colArray;
    }

    public com[] gqd() {
        return this.qlp;
    }

    public void aaa(com[] comArray) {
        this.qlp = comArray;
    }

    public coo gqe() {
        assert (this.qln != null);
        assert (this.qlo != null);
        assert (this.qlp != null);
        coo coo2 = new coo();
        coo2.aac(this.qln);
        col[] colArray = new col[this.qlo.length];
        int n = colArray.length;
        for (int i = 0; i < n; ++i) {
            colArray[i] = this.qlo[i].gpz();
        }
        coo2.aaa(colArray);
        com[] comArray = new com[this.qlp.length];
        int n2 = comArray.length;
        for (n = 0; n < n2; ++n) {
            comArray[n] = this.qlp[n].gqa();
        }
        coo2.aaa(comArray);
        return coo2;
    }

    public boolean equals(Object object) {
        assert (this.qlo != null);
        assert (this.qlp != null);
        if (object instanceof coo) {
            int n;
            coo coo2 = (coo)object;
            if (this.qln != coo2.gqb()) {
                return false;
            }
            int n2 = this.qlo.length;
            for (n = 0; n < n2; ++n) {
                if (this.qlo[n].equals(coo2.gqc()[n])) continue;
                return false;
            }
            n2 = this.qlp.length;
            for (n = 0; n < n2; ++n) {
                if (this.qlp[n].equals(coo2.gqd()[n])) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    public boolean aaa(cnx cnx2) {
        if (this.qlo == null) {
            return true;
        }
        int n = this.qlo.length;
        for (int i = 0; i < n; ++i) {
            if (this.qlo[i].aaa(cnx2)) continue;
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFStateChangeRule: Event='");
        stringBuilder.append((Object)this.qln);
        stringBuilder.append("' RequirementCount=");
        stringBuilder.append(this.qlo.length);
        stringBuilder.append(" StateChangeCount=");
        stringBuilder.append(this.qlp.length);
        return stringBuilder.toString();
    }
}

