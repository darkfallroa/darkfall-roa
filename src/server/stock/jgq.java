// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jgq
extends dox {
    private int[] fmT = null;
    private int fmS = -1;
    private long ger = -1L;
    private long jzw = 0L;

    public jgq() {
        this.ObjectType = 6;
        this.setVersion(1);
    }

    public void e(jis jis2) {
        if (!jis2.bRg().aPX().isEmpty()) {
            this.fmT = new int[jis2.bRg().aPX().size()];
            for (int i2 = 0; i2 < jis2.bRg().aPX().size(); ++i2) {
                this.fmT[i2] = (Integer)jis2.bRg().aPX().get(i2);
            }
            this.fmS = jis2.bRg().aPY();
            this.ger = jis2.bRg().aQd();
        }
        this.jzw = jis2.bPS();
    }

    public void f(jis jis2) {
        if (this.fmT != null && this.fmT.length > 0) {
            for (int i2 = 0; i2 < this.fmT.length; ++i2) {
                jis2.bRg().ts(this.fmT[i2]);
            }
            jis2.bRg().n(this.ger);
            jis2.bRg().tt(this.fmS);
        }
        jis2.x(this.jzw);
    }

    public int[] bKx() {
        return this.fmT;
    }

    public int aPY() {
        return this.fmS;
    }

    public long aQd() {
        return this.ger;
    }

    public long bPS() {
        return this.jzw;
    }

    public void X(int[] nArray) {
        this.fmT = nArray;
    }

    public void DU(int n2) {
        this.fmS = n2;
    }

    public void n(long l2) {
        this.ger = l2;
    }

    public void x(long l2) {
        this.jzw = l2;
    }
}

