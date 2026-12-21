// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class lgj
implements lgr {
    protected final nfo bbwh = new nfo();
    public final nky bbwi;

    public lgj(nky nky2) {
        this.bbwi = nky2;
    }

    @Override
    public final ndi mih() {
        return this.bbwh;
    }

    public final void pwj() {
        this.bbwh.say();
    }

    @Override
    public int aae(Object object, Object object2) {
        return this.bbwi.aah(object, object2);
    }

    @Override
    public Object abj(Object object) {
        return this.bbwi.aby(object);
    }

    @Override
    public boolean abk(Object object) {
        return this.bbwi.abz(object);
    }

    @Override
    public Object abl(Object object) {
        return this.bbwi.abw(object);
    }

    @Override
    public Object abm(Object object) {
        return this.bbwi.abx(object);
    }

    @Override
    public abstract int nqw();

    @Override
    public abstract Object aaa(Object var1, int var2);
}

