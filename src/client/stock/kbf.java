// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class kbf {
    private final nfo axic = new nfo();
    public final lgs axid;
    private final ndk axie = new kbg(this);

    public kbf(lgs lgs2) {
        this.axid = lgs2;
        this.bat(true);
    }

    public final void oxy() {
        this.lxh();
    }

    public final void oxz() {
        this.lzv();
    }

    public int oya() {
        return this.axid.getSize();
    }

    public final ndi oyb() {
        return this.axic;
    }

    public abstract int oyc();

    public abstract int dea(int var1);

    public abstract int deb(int var1);

    public abstract int dec(int var1);

    protected void lxh() {
        this.bat(false);
    }

    protected void lzv() {
        this.axic.say();
    }

    private void bat(boolean bl) {
        this.axid.pwk().aaa(bl, this.axie);
    }
}

