// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;

public abstract class brs
implements Comparable {
    protected int dhv;
    protected SFEnvironmentObjectTypes mlu;
    protected int mou = -1;
    protected int mlv;
    protected int mov;
    protected boolean mlx = true;

    public void exf() {
        assert (this.mlu != null) : "EnvironmentObjecType == null  for class =" + this.getClass().getSimpleName();
        this.mou = this.mlu.ordinal();
    }

    public void exg() {
        assert (this.mou != -1);
        this.mlu = SFEnvironmentObjectTypes.values()[this.mou];
    }

    public int ewu() {
        return this.mlu.ordinal() << 16 | this.dhv;
    }

    public int compareTo(Object object) {
        if (!(object instanceof brs)) {
            assert (false) : "Wrong type = " + String.valueOf(object);
            return -1;
        }
        brs brs2 = (brs)object;
        int n = brs2.ewr();
        int n2 = this.ewr();
        if (n > 86400) {
            assert (false) : "Time is too big!";
            n -= 86400;
        }
        if (n2 > 86400) {
            assert (false) : "Time is too big!";
            n2 -= 86400;
        }
        if (n2 < n) {
            return -1;
        }
        if (n2 > n) {
            return 1;
        }
        if (this.dhv < brs2.exi()) {
            return -1;
        }
        if (this.dhv > brs2.exi()) {
            return 1;
        }
        if (this.mlu == brs2.mlu) {
            nhv.aav(5, this.getClass().getName(), "compareTo() : Cannot have two SFEnvironmentTimelineRecords that start at the same time, changing the same property!");
            nhv.aav(5, this.getClass().getName(), "compareTo() : This record = " + String.valueOf(this));
            nhv.aav(5, this.getClass().getName(), "compareTo() : Other record = " + String.valueOf(brs2));
            return String.valueOf(this.anl()).compareTo(String.valueOf(brs2.anl()));
        }
        if (this.mlu.ordinal() > brs2.mlu.ordinal()) {
            return 1;
        }
        return -1;
    }

    public int ewr() {
        return this.mlv;
    }

    public final void axw(int n) {
        if (n < 0 || n > 86400) {
            nhv.aav(0, this.getClass().getName(), "setStartTime() : Cannot set StartTime outside of boundaries!");
            assert (false);
            return;
        }
        this.mlv = n;
    }

    public final int exh() {
        return this.mov;
    }

    public final void axx(int n) {
        this.mov = n;
    }

    public final int exi() {
        return this.dhv;
    }

    public final void axy(int n) {
        this.dhv = n;
    }

    public Object anl() {
        assert (false);
        return null;
    }

    public SFEnvironmentObjectTypes ewt() {
        return this.mlu;
    }

    public void aab(SFEnvironmentObjectTypes sFEnvironmentObjectTypes) {
        this.mlu = sFEnvironmentObjectTypes;
    }

    public boolean ewv() {
        return this.mlx;
    }

    public void aji(boolean bl) {
        this.mlx = bl;
    }

    public String toString() {
        return "Type = " + String.valueOf((Object)this.mlu) + ", Property = " + this.dhv + ", StartTime = " + this.mlv;
    }
}

