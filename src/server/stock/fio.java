// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;

public abstract class fio
implements Comparable {
    protected int tj;
    protected SFEnvironmentObjectTypes aOr;
    protected int gdE = -1;
    protected int aOs;
    protected int gdF;
    protected boolean aOu = true;

    public void aPg() {
        assert (this.aOr != null) : "EnvironmentObjecType == null  for class =" + this.getClass().getSimpleName();
        this.gdE = this.aOr.ordinal();
    }

    public void aPh() {
        assert (this.gdE != -1);
        this.aOr = SFEnvironmentObjectTypes.values()[this.gdE];
    }

    public int Bv() {
        return this.aOr.ordinal() << 16 | this.tj;
    }

    public int compareTo(Object object) {
        if (!(object instanceof fio)) {
            assert (false) : "Wrong type = " + object;
            return -1;
        }
        fio fio2 = (fio)object;
        int n2 = fio2.Bs();
        int n3 = this.Bs();
        if (n2 > 86400) {
            assert (false) : "Time is too big!";
            n2 -= 86400;
        }
        if (n3 > 86400) {
            assert (false) : "Time is too big!";
            n3 -= 86400;
        }
        if (n3 < n2) {
            return -1;
        }
        if (n3 > n2) {
            return 1;
        }
        if (this.tj < fio2.aPj()) {
            return -1;
        }
        if (this.tj > fio2.aPj()) {
            return 1;
        }
        if (this.aOr == fio2.aOr) {
            dkh.c(5, this.getClass().getName(), "compareTo() : Cannot have two SFEnvironmentTimelineRecords that start at the same time, changing the same property!");
            dkh.c(5, this.getClass().getName(), "compareTo() : This record = " + this);
            dkh.c(5, this.getClass().getName(), "compareTo() : Other record = " + fio2);
            return 0;
        }
        if (this.aOr.ordinal() > fio2.aOr.ordinal()) {
            return 1;
        }
        return -1;
    }

    public int Bs() {
        return this.aOs;
    }

    public final void eR(int n2) {
        if (n2 < 0 || n2 > 86400) {
            dkh.c(0, this.getClass().getName(), "setStartTime() : Cannot set StartTime outside of boundaries!");
            assert (false);
            return;
        }
        this.aOs = n2;
    }

    public final int aPi() {
        return this.gdF;
    }

    public final void tg(int n2) {
        this.gdF = n2;
    }

    public final int aPj() {
        return this.tj;
    }

    public final void th(int n2) {
        this.tj = n2;
    }

    public Object getValue() {
        assert (false);
        return null;
    }

    public SFEnvironmentObjectTypes Bu() {
        return this.aOr;
    }

    public void a(SFEnvironmentObjectTypes sFEnvironmentObjectTypes) {
        this.aOr = sFEnvironmentObjectTypes;
    }

    public boolean Bw() {
        return this.aOu;
    }

    public void bs(boolean bl2) {
        this.aOu = bl2;
    }

    public String toString() {
        return "Type = " + (Object)((Object)this.aOr) + ", Property = " + this.tj + ", StartTime = " + this.aOs;
    }
}

