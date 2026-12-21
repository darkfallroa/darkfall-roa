// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFDarkfallConfig;

public class nnm
implements Cloneable {
    nhv ajf = nhv.sgx();
    private List bvbr = ner.rzj();
    private List bvbs = ner.rzj();
    private List bvbt = ner.rzj();
    private boolean bvbu = true;
    private int plq;
    private int plr;
    private int bjdc;
    private float bvbv = 0.0f;

    public List spc() {
        return this.bvbr;
    }

    public List spd() {
        return this.bvbs;
    }

    public void aaa(nnl nnl2) {
        if (this.bvbr.size() < this.plq) {
            this.bvbr.add(nnl2);
            if (SFDarkfallConfig.bpli) {
                this.bvbt.add(nnl2);
            }
        } else {
            nhv.aav(5, "spenefett.util.animation.SFAnimationTrackContainer", "addHighPriorityTrack() : MaxTracks [" + this.plq + "] reached. Not adding new track");
        }
    }

    public void aab(nnl nnl2) {
        if (this.bvbs.size() < this.plq) {
            this.bvbs.add(nnl2);
            if (SFDarkfallConfig.bpli) {
                this.bvbt.add(nnl2);
            }
        } else {
            nhv.aav(5, "spenefett.util.animation.SFAnimationTrackContainer", "addLowPriorityTrack() : MaxTracks [" + this.plq + "] reached. Not adding new track");
        }
    }

    public List spe() {
        if (this.bvbu) {
            return this.bvbr;
        }
        return this.bvbs;
    }

    public List spf() {
        if (!this.bvbu) {
            return this.bvbr;
        }
        return this.bvbs;
    }

    public boolean spg() {
        return this.bvbu;
    }

    public void bpx(boolean bl) {
        this.bvbu = bl;
    }

    public int gce() {
        return this.plq;
    }

    public void cif(int n) {
        this.plq = n;
    }

    public int gcf() {
        return this.plr;
    }

    public void cig(int n) {
        this.plr = n;
    }

    public int sph() {
        return this.bjdc;
    }

    public void dzn(int n) {
        this.bjdc = n;
    }

    public float spi() {
        return this.bvbv;
    }

    public void ayq(float f) {
        this.bvbv = f;
    }

    public List spj() {
        return this.bvbt;
    }

    public final Object clone() {
        nnm nnm2 = (nnm)super.clone();
        nnm2.bvbr = this.afk(this.bvbr);
        nnm2.bvbs = this.afk(this.bvbs);
        if (SFDarkfallConfig.bpli) {
            nnm2.bvbt = this.afk(this.bvbt);
        }
        return nnm2;
    }

    private List afk(List list) {
        ArrayList arrayList = ner.rzj();
        nnl nnl2 = null;
        for (nnl nnl3 : list) {
            try {
                nnl2 = (nnl)nnl3.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                nhv.aav(5, this.getClass().getName(), "CloneArrayList() : Clone Not supported for Object [" + String.valueOf(nnl3) + "]");
            }
            arrayList.add(nnl2);
        }
        return arrayList;
    }
}

