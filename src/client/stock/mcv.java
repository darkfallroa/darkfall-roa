// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mcv
extends mbb {
    private int[] acef = null;
    private int fyz = -1;
    private long fzb = -1L;
    private long duy = 0L;

    public mcv() {
        this.ObjectType = 6;
        this.dmk(1);
    }

    public void aal(aiq aiq2) {
        if (!aiq2.ayo().bun().isEmpty()) {
            this.acef = new int[aiq2.ayo().bun().size()];
            for (int i = 0; i < aiq2.ayo().bun().size(); ++i) {
                this.acef[i] = (Integer)aiq2.ayo().bun().get(i);
            }
            this.fyz = aiq2.ayo().buo();
            this.fzb = aiq2.ayo().but();
        }
        this.duy = aiq2.bad();
    }

    public void aam(aiq aiq2) {
        if (this.acef != null && this.acef.length > 0) {
            for (int i = 0; i < this.acef.length; ++i) {
                aiq2.ayo().ajs(this.acef[i]);
            }
            aiq2.ayo().aap(this.fzb);
            aiq2.ayo().ajt(this.fyz);
        }
        aiq2.aah(this.duy);
    }

    public int[] ljw() {
        return this.acef;
    }

    public int buo() {
        return this.fyz;
    }

    public long but() {
        return this.fzb;
    }

    public long bad() {
        return this.duy;
    }

    public void aby(int[] nArray) {
        this.acef = nArray;
    }

    public void crt(int n) {
        this.fyz = n;
    }

    public void aap(long l) {
        this.fzb = l;
    }

    public void aah(long l) {
        this.duy = l;
    }
}

