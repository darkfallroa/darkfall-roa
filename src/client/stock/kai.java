// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kai
implements kpg {
    final kpf axdz;
    final boolean axea;
    final now axeb;
    final now axec;
    private final now axed;
    private final now axee;
    private final ndk axef = new kaj(this);
    private final ndk axeg = new kak(this);
    private final ndk axeh = new kal(this);

    public kai(kpf kpf2, now now2, boolean bl) {
        assert (now2 != null);
        this.axdz = kpf2;
        this.axeb = now2;
        this.axea = bl;
        this.axee = now2.sqv().sqp();
        this.axed = now2.sqx();
        this.axec = now2.sqx();
        this.bal(true);
    }

    public now ouh() {
        return this.axec;
    }

    @Override
    public boolean man() {
        return this.axec.aaj(this.axee);
    }

    @Override
    public boolean mao() {
        if (this.axea) {
            return this.axec.aaj(this.axed);
        }
        return this.axec.aaj(this.axeb);
    }

    @Override
    public boolean isValid() {
        return true;
    }

    @Override
    public void mak() {
        this.axeb.aai(this.axec);
    }

    @Override
    public void mal() {
        this.axec.aai(this.axee);
    }

    @Override
    public void mam() {
        if (this.axea) {
            this.axec.aai(this.axed);
        }
        this.axec.aai(this.axeb);
    }

    void abg() {
        this.bal(false);
    }

    private void bal(boolean bl) {
        this.axec.sqw().aaa(bl, this.axef);
        this.axeb.sqw().aaa(bl, this.axeg);
        this.axdz.oux().aaa(bl, this.axeh);
    }
}

