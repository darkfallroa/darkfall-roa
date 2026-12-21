// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class nrt
extends now {
    public nrt(nru nru2) {
        super(nru2);
    }

    public final String suf() {
        return this.sug();
    }

    public final boolean buc(String string) {
        if (!this.bue(string)) {
            return false;
        }
        this.srb();
        return true;
    }

    public final boolean aaa(nrt nrt2) {
        return nle.aaj(this.suf(), nrt2.suf());
    }

    @Override
    protected boolean aae(now now2) {
        return this.aab((nrt)now2);
    }

    @Override
    protected boolean aaf(now now2) {
        if (now2 instanceof nrt) {
            return this.aaa((nrt)now2);
        }
        return false;
    }

    @Override
    protected boolean aac(SFPersistence sFPersistence) {
        return this.bue(sFPersistence.persist("Value", this.suf()));
    }

    @Override
    protected String qha() {
        return this.suf();
    }

    protected abstract String sug();

    protected abstract void bud(String var1);

    protected boolean aab(nrt nrt2) {
        return this.bue(nrt2.suf());
    }

    protected boolean bue(String string) {
        if (string == this.suf()) {
            return false;
        }
        this.bud(string);
        return true;
    }
}

