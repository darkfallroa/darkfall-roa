// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;

class hnh
implements ndk {
    nqc alzc;
    SFComponentText alpr;
    nhi alps;

    public hnh(hnf hnf2, nqc nqc2, SFComponentText sFComponentText, nhi nhi2) {
        this.alzc = nqc2;
        this.alpr = sFComponentText;
        this.alps = nhi2;
        this.alzc.sqw().aaa(true, this);
    }

    public void mab() {
        this.alzc.sqw().aaa(false, this);
    }

    @Override
    public void observeEvent() {
        this.alpr.bdx(this.alps.aad(new nlp((float)this.alzc.ssl())).fjh());
    }
}

