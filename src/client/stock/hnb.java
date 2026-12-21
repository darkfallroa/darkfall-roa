// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;

class hnb
implements ndk {
    nqc alzc;
    SFComponentText alpr;
    nhi alps;

    public hnb(hmw hmw2, nqc nqc2, SFComponentText sFComponentText, nhi nhi2) {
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
        if (this.alzc != null) {
            float f = (float)this.alzc.ssl() * 1000.0f;
            String string = String.format("%.2f", Float.valueOf(f));
            this.alpr.bdx(string);
        }
    }
}

