// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;

class hni
implements ndk {
    nqs amab;
    SFComponentText alpr;
    nhi alps;

    public hni(hnf hnf2, nqs nqs2, SFComponentText sFComponentText, nhi nhi2) {
        this.amab = nqs2;
        this.alpr = sFComponentText;
        this.alps = nhi2;
        this.amab.sqw().aaa(true, this);
    }

    public void mab() {
        this.amab.sqw().aaa(false, this);
    }

    @Override
    public void observeEvent() {
        this.alpr.bdx(this.alps.aad(new nlp(this.amab.sta())).fjh());
    }
}

