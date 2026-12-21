// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;

public class jqd {
    public static final nhw avlz = hhq.akxy;
    private final njj avma;
    final nfo avmb = new nfo();
    private final nfo avmc = new nfo();
    private List avmd = ner.rzj();
    private final int avme = 10;
    private Map aawa = ner.rzk();
    List aawb = ner.rzj();
    Map aawc = ner.rzt();
    Set avmf = ner.rzu();
    private final ndf avmg = new jqe(this);
    private final ndf avmh = new jqf(this);

    public jqd(njj njj2) {
        this.avma = njj2;
        this.bal(true);
        this.initialize();
    }

    public Map ons() {
        return this.aawc;
    }

    public int wbm() {
        return 10;
    }

    public Set ont() {
        return this.avmf;
    }

    public boolean dcx(int n) {
        cce cce2 = (cce)this.aawc.get(n);
        if (cce2 == null) {
            return false;
        }
        if (this.avmf.contains(cce2)) {
            return true;
        }
        if (this.avmf.size() >= 10) {
            return false;
        }
        boolean bl = this.avmf.add(cce2);
        this.avmc.say();
        this.onz();
        return bl;
    }

    public void dcy(int n) {
        cce cce2 = (cce)this.aawc.get(n);
        if (cce2 == null) {
            return;
        }
        if (this.avmf.isEmpty()) {
            return;
        }
        if (!this.avmf.contains(cce2)) {
            return;
        }
        this.avmf.remove(cce2);
        this.avmc.say();
        this.onz();
    }

    public List onu() {
        return this.avmd;
    }

    public List onv() {
        return this.aawb;
    }

    public Map onw() {
        return this.aawa;
    }

    public void dispose() {
        this.bal(false);
    }

    public final ndi onx() {
        return this.avmb;
    }

    public final ndi ony() {
        return this.avmc;
    }

    private void onz() {
        int[] nArray = new int[this.avmf.size()];
        int n = 0;
        for (cce cce2 : this.avmf) {
            nArray[n++] = cce2.ID;
        }
        this.avma.btqb.aah(hau.aab(this.avma.btqa, net.dgh, nArray));
    }

    void acl(int[] nArray) {
        if (nArray == null) {
            for (int i = 0; i < 4; ++i) {
                cce cce2 = (cce)this.aawc.get(i);
                if (cce2 != null && (!cce2.fft || cce2.Repeatable)) {
                    this.avmf.add((cce)this.aawc.get(i));
                }
                this.onz();
            }
        } else {
            this.avmf.clear();
            int[] nArray2 = nArray;
            int n = nArray2.length;
            for (int i = 0; i < n; ++i) {
                Integer n2 = nArray2[i];
                cce cce3 = (cce)this.aawc.get(n2);
                if (cce3 == null) {
                    return;
                }
                if (cce3.fft && !cce3.Repeatable) continue;
                this.avmf.add((cce)this.aawc.get(n2));
            }
        }
        this.avmc.say();
    }

    private void initialize() {
        this.avma.btqb.aah(hap.aau(this.avma.btqa, net.dgh));
        this.avma.btqb.aah(har.aav(this.avma.btqa, net.bpez));
    }

    private void bal(boolean bl) {
        this.avma.btpz.aab(bl, haq.class, this.avmh);
        this.avma.btpz.aab(bl, has.class, this.avmg);
    }
}

