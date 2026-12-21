// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dml {
    public boolean[] qjl = null;
    public boolean xoi = false;
    public boolean xoj = false;
    public SFGUID TargetObjectGUID = null;
    public SFGUID xok = null;
    public SFGUID[] xol = null;
    public SFGUID[] xom = null;
    public boolean[] xon = null;
    public SFGUID njt = null;
    public int TargetResourceType = 0;
    public SFVector3 TargetPosition = null;
    public int xep = 0;
    public int xeq = 0;
    public int cory = 0;
    public int[] corj = null;
    public boolean xoo = false;
    public boolean xop = false;
    public SFVector3 nev = null;
    public nir nex = null;
    public double dbh = 0.0;
    public nfj[] mfo = null;

    public boolean aag(boolean[] blArray) {
        assert (this.qjl != null);
        assert (blArray != null);
        assert (this.qjl.length == blArray.length);
        int n = this.qjl.length;
        for (int i = 0; i < n; ++i) {
            if (this.qjl[i] == blArray[i]) continue;
            return true;
        }
        return false;
    }

    public String izf() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.qjl[0]) {
            stringBuilder.append(" Forward");
        }
        if (this.qjl[1]) {
            stringBuilder.append(" Backward");
        }
        if (this.qjl[2]) {
            stringBuilder.append(" Left");
        }
        if (this.qjl[3]) {
            stringBuilder.append(" Right");
        }
        return stringBuilder.toString();
    }

    public void reset() {
        this.qjl = null;
        this.xoj = false;
        this.TargetObjectGUID = null;
        this.njt = null;
        this.TargetResourceType = 0;
        this.TargetPosition = null;
        this.xep = 0;
        this.xeq = 0;
        this.cory = 0;
        this.corj = null;
        this.xoo = false;
        this.nev = null;
        this.nex = null;
        this.dbh = 0.0;
        this.mfo = null;
        this.xol = null;
        this.xom = null;
        this.xon = null;
    }
}

