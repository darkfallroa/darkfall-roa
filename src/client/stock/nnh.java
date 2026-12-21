// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class nnh
implements Cloneable {
    public static final int buhb = 0;
    public static final int buhc = 1;
    private int buhd;
    private int buhe;
    private boolean Looping = true;
    private float buhf = 0.0f;
    private boolean buhg;
    private boolean buhh = false;
    private String SetName;
    private int buhi = 0;
    private float afra = 1.0f;
    private List buhj;
    private int[] buhk;
    private boolean buhl = false;
    private float buhm = 0.0f;
    private boolean buhn = false;
    private boolean buho = false;
    private List buhp;

    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        assert (object instanceof nnh) : "Error Other object is " + object.getClass().getSimpleName();
        nnh nnh2 = (nnh)object;
        if (this.Looping != nnh2.Looping) {
            return false;
        }
        if (this.buhd != nnh2.buhd) {
            return false;
        }
        if (this.buhe != nnh2.buhe) {
            return false;
        }
        if (this.buhf != nnh2.buhf) {
            return false;
        }
        if (this.buhg != nnh2.buhg) {
            return false;
        }
        if (this.buhh != nnh2.buhh) {
            return false;
        }
        if (!this.SetName.equals(nnh2.SetName)) {
            return false;
        }
        if (this.buhi != nnh2.buhi) {
            return false;
        }
        if (this.afra != nnh2.afra) {
            return false;
        }
        if (this.buhl != nnh2.buhl) {
            return false;
        }
        return this.buhn == nnh2.buhn;
    }

    public int soi() {
        return this.buhd;
    }

    public void dyy(int n) {
        this.buhd = n;
    }

    public String toString() {
        String string = nnk.dzk(this.buhd);
        if (string == null) {
            string = "none";
        }
        string = string.trim();
        int n = 50;
        try {
            string = String.format("%1$-" + n + "s", string);
        }
        catch (Exception exception) {
            nhv.aav(0, this.getClass().getSimpleName(), "toString() " + exception.getMessage());
        }
        String string2 = string + ", ID = " + this.buhd + ", PurePartial [" + this.buhh + "]";
        return string2;
    }

    public boolean isLooping() {
        return this.Looping;
    }

    public void setLooping(boolean bl) {
        this.Looping = bl;
    }

    public boolean soj() {
        return this.buhh;
    }

    public void bps(boolean bl) {
        this.buhh = bl;
    }

    public float sok() {
        return this.buhf;
    }

    public void ayo(float f) {
        this.buhf = f;
    }

    public final Object clone() {
        nnh nnh2 = (nnh)super.clone();
        return nnh2;
    }

    public int sol() {
        return this.buhe;
    }

    public void dyz(int n) {
        this.buhe = n;
    }

    public boolean som() {
        return this.buhg;
    }

    public void bpt(boolean bl) {
        this.buhg = bl;
    }

    public List son() {
        return this.buhj;
    }

    public void afl(List list) {
        this.buhj = list;
    }

    public String getSetName() {
        return this.SetName;
    }

    public void setSetName(String string) {
        this.SetName = string;
    }

    public int soo() {
        return this.buhi;
    }

    public void dza(int n) {
        this.buhi = n;
    }

    public float kps() {
        return this.afra;
    }

    public void ari(float f) {
        this.afra = f;
    }

    public int[] sop() {
        return this.buhk;
    }

    public void adg(int[] nArray) {
        this.buhk = nArray;
    }

    public float soq() {
        return this.buhm;
    }

    public void ayp(float f) {
        this.buhm = f;
    }

    public boolean sor() {
        return this.buhl;
    }

    public void bpu(boolean bl) {
        this.buhl = bl;
    }

    public List sos() {
        return this.buhp;
    }

    public void aac(nnf nnf2) {
        if (this.buhp == null) {
            this.buhp = ner.dwb(2);
        }
        this.buhp.add(nnf2);
    }

    public void afm(List list) {
        this.buhp = list;
    }

    public boolean sot() {
        return this.buhn;
    }

    public void bpv(boolean bl) {
        this.buhn = bl;
    }

    public boolean sou() {
        return this.buho;
    }

    public void bpw(boolean bl) {
        this.buho = bl;
    }
}

