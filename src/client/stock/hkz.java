// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;

class hkz
implements ndk {
    nra alpq;
    SFComponentText alpr;
    nhi alps;

    public hkz(hkw hkw2, nra nra2, SFComponentText sFComponentText, nhi nhi2) {
        this.alpq = nra2;
        this.alpr = sFComponentText;
        this.alps = nhi2;
        this.alpq.sqw().aaa(true, this);
    }

    public void mab() {
        this.alpq.sqw().aaa(false, this);
    }

    @Override
    public void observeEvent() {
        this.alpr.bdx(this.alps.aad(new nls(this.alpq.sti())).fjh());
    }
}

