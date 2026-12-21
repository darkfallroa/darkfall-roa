// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jfb {
    private jep atou;
    jep atov;
    jer atow;
    hry atnp;
    private boolean apuf;
    private boolean atox;

    public void bdp(boolean bl) {
        this.apuf = bl;
    }

    public boolean nuj() {
        return this.apuf;
    }

    jfb(jeu jeu2, jep jep2, jep jep3, hry hry2) {
        this.atou = jep2;
        this.atov = jep3;
        this.atnp = hry2;
        this.atow = null;
    }

    jfb(jeu jeu2, jep jep2, jer jer2, hry hry2) {
        this.atou = jep2;
        this.atow = jer2;
        this.atnp = hry2;
        this.atov = null;
    }

    protected jep nuk() {
        return this.atou;
    }

    protected jep num() {
        return this.atov;
    }

    protected jer nun() {
        return this.atow;
    }

    protected boolean isActive() {
        return this.atox;
    }

    protected String getName() {
        return this.atnp != null ? this.atnp.miq().fjh() : "null";
    }

    protected String mip() {
        return this.atnp != null ? this.atnp.mip() : "null";
    }

    protected void bdq(boolean bl) {
        this.atox = bl;
    }
}

