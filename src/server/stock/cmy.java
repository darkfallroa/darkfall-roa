// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class cmy
implements Cloneable {
    dkh Ua = dkh.aqz();
    private List dNv = kvs.cgy();
    private List dNw = kvs.cgy();
    private List dNx = kvs.cgy();
    private boolean dNy = true;
    private int aGM;
    private int aGN;
    private int dNz;
    private float dNA = 0.0f;

    public List ahE() {
        return this.dNv;
    }

    public List ahF() {
        return this.dNw;
    }

    public void a(fyc fyc2) {
        if (this.dNv.size() < this.aGM) {
            this.dNv.add(fyc2);
            if (hip.iep) {
                this.dNx.add(fyc2);
            }
        } else {
            dkh.c(5, "spenefett.util.animation.SFAnimationTrackContainer", "addHighPriorityTrack() : MaxTracks [" + this.aGM + "] reached. Not adding new track");
        }
    }

    public void b(fyc fyc2) {
        if (this.dNw.size() < this.aGM) {
            this.dNw.add(fyc2);
            if (hip.iep) {
                this.dNx.add(fyc2);
            }
        } else {
            dkh.c(5, "spenefett.util.animation.SFAnimationTrackContainer", "addLowPriorityTrack() : MaxTracks [" + this.aGM + "] reached. Not adding new track");
        }
    }

    public List ahG() {
        if (this.dNy) {
            return this.dNv;
        }
        return this.dNw;
    }

    public List ahH() {
        if (!this.dNy) {
            return this.dNv;
        }
        return this.dNw;
    }

    public boolean ahI() {
        return this.dNy;
    }

    public void eC(boolean bl2) {
        this.dNy = bl2;
    }

    public int zc() {
        return this.aGM;
    }

    public void el(int n2) {
        this.aGM = n2;
    }

    public int zd() {
        return this.aGN;
    }

    public void em(int n2) {
        this.aGN = n2;
    }

    public int ahJ() {
        return this.dNz;
    }

    public void lQ(int n2) {
        this.dNz = n2;
    }

    public float ahK() {
        return this.dNA;
    }

    public void dF(float f2) {
        this.dNA = f2;
    }

    public List ahL() {
        return this.dNx;
    }

    public final Object clone() {
        cmy cmy2 = (cmy)super.clone();
        cmy2.dNv = this.n(this.dNv);
        cmy2.dNw = this.n(this.dNw);
        if (hip.iep) {
            cmy2.dNx = this.n(this.dNx);
        }
        return cmy2;
    }

    private List n(List list) {
        ArrayList arrayList = kvs.cgy();
        fyc fyc2 = null;
        for (fyc fyc3 : list) {
            try {
                fyc2 = (fyc)fyc3.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                dkh.c(5, this.getClass().getName(), "CloneArrayList() : Clone Not supported for Object [" + fyc3 + "]");
            }
            arrayList.add(fyc2);
        }
        return arrayList;
    }
}

