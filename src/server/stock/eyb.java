// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class eyb
implements Comparable {
    private float StartTime;
    private int fHH;
    private SFVector3 Offset = new SFVector3();
    private String fHI;

    public eyb() {
    }

    public eyb(eyb eyb2) {
        this.StartTime = eyb2.getStartTime();
        this.fHH = eyb2.aKq();
        this.Offset = new SFVector3(eyb2.getOffset());
        this.fHI = eyb2.fHI;
    }

    public int aKq() {
        return this.fHH;
    }

    public void rV(int n2) {
        this.fHH = n2;
    }

    public float getStartTime() {
        return this.StartTime;
    }

    public void setStartTime(float f2) {
        this.StartTime = f2;
    }

    public String toString() {
        return "StartTime = " + this.StartTime + ", EffectID = " + this.fHH;
    }

    public int d(eyb eyb2) {
        eyb eyb3 = eyb2;
        float f2 = eyb3.getStartTime();
        float f3 = this.getStartTime();
        if (f3 < f2) {
            return -1;
        }
        if (f3 > f2) {
            return 1;
        }
        if (this.fHH < eyb3.aKq()) {
            return -1;
        }
        if (this.fHH > eyb3.aKq()) {
            return 1;
        }
        dkh.c(5, this.getClass().getName(), "compareTo() : Cannot have two SFAnimationSpecialEffect that start at the same time, changing the same property!");
        dkh.c(5, this.getClass().getName(), "compareTo() : This effect = " + this);
        dkh.c(5, this.getClass().getName(), "compareTo() : Other effect = " + eyb3);
        assert (false);
        return 0;
    }

    public SFVector3 getOffset() {
        return this.Offset;
    }

    public void setOffset(SFVector3 sFVector3) {
        this.Offset = sFVector3;
    }

    public String aKr() {
        return this.fHI;
    }

    public void iB(String string) {
        this.fHI = string;
    }
}

