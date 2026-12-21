// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironment;

public class bhe
extends bhg {
    public static final int jlm = SFEnvironment.mlb;
    public static final int jln = 0;
    public static final int jlo = 100;
    private int jlp = jlm;

    @Override
    public void aaa(bhb bhb2) {
        if (bhb2.dqx().sti() != this.drl()) {
            this.atd(bhb2.dqx().sti());
            this.drm();
        }
    }

    public int drl() {
        return this.jlp;
    }

    public int atd(int n) {
        this.jlp = n;
        if (this.jlp < 0) {
            this.jlp = 0;
        }
        if (this.jlp > 100) {
            this.jlp = 100;
        }
        return this.jlp;
    }

    private void drm() {
        SFEnvironment.mlb = this.drl();
    }
}

