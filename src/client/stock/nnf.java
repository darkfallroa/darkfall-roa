// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class nnf
implements Comparable {
    private float StartTime;
    private int bugx;
    private SFVector3 Offset = new SFVector3();
    private String boow;

    public nnf() {
    }

    public nnf(nnf nnf2) {
        this.StartTime = nnf2.getStartTime();
        this.bugx = nnf2.soh();
        this.Offset = new SFVector3(nnf2.getOffset());
        this.boow = nnf2.boow;
    }

    public int soh() {
        return this.bugx;
    }

    public void dyx(int n) {
        this.bugx = n;
    }

    public float getStartTime() {
        return this.StartTime;
    }

    public void setStartTime(float f) {
        this.StartTime = f;
    }

    public String toString() {
        return "StartTime = " + this.StartTime + ", EffectID = " + this.bugx;
    }

    public int aab(nnf nnf2) {
        nnf nnf3 = nnf2;
        float f = nnf3.getStartTime();
        float f2 = this.getStartTime();
        if (f2 < f) {
            return -1;
        }
        if (f2 > f) {
            return 1;
        }
        if (this.bugx < nnf3.soh()) {
            return -1;
        }
        if (this.bugx > nnf3.soh()) {
            return 1;
        }
        assert (false);
        return 0;
    }

    public SFVector3 getOffset() {
        return this.Offset;
    }

    public void setOffset(SFVector3 sFVector3) {
        this.Offset = sFVector3;
    }

    public String rzg() {
        return this.boow;
    }

    public void bqi(String string) {
        this.boow = string;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aab((nnf)object);
    }
}

