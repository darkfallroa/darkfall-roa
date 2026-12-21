// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bhd
extends bhg {
    public static final int jle = 45;
    public static final int jlf = 8;
    public static final int jlg = 512;
    public static final int jlh = 100;
    public static final int jli = 0;
    public static final int jlj = 100;
    private int jlk = 45;
    private int jll = 100;

    @Override
    public void aaa(bhb bhb2) {
        if (bhb2.dqw().sti() != this.drh()) {
            this.atb(bhb2.dqw().sti());
            this.dri();
        }
        if (bhb2.dra().sti() != this.drk()) {
            this.atc(bhb2.dra().sti());
            this.drj();
        }
    }

    @Override
    public void aab(bhb bhb2) {
    }

    public int drh() {
        return this.jlk;
    }

    public int atb(int n) {
        if (n < 8) {
            n = 8;
        }
        if (n > 512) {
            n = 512;
        }
        this.jlk = n;
        return this.jlk;
    }

    private void dri() {
        mgu mgu2 = this.drp();
        mgu2.doz(128);
        mgu2.doy(this.drh());
        this.MessageDelegator.aaa(mgu2);
    }

    private void drj() {
        mgu mgu2 = this.drp();
        mgu2.doz(1024);
        float f = (float)this.drk() / 100.0f;
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        mgu2.awc(f);
        this.MessageDelegator.aaa(mgu2);
    }

    public final int drk() {
        return this.jll;
    }

    public final int atc(int n) {
        if (n > 100) {
            n = 100;
        }
        if (n < 0) {
            n = 0;
        }
        this.jll = n;
        return this.jll;
    }
}

