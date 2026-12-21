// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

public class nfl
extends ngx {
    private int bsyp = 0;
    private neh[] bsyq = null;
    private String bsyr = null;
    private nkh Texture = null;

    public int sat() {
        return this.bsyp;
    }

    public void dwu(int n) {
        this.bsyp = n;
    }

    public neh[] sau() {
        return this.bsyq;
    }

    public void aaa(neh[] nehArray) {
        this.bsyq = nehArray;
    }

    public String sav() {
        return this.bsyr;
    }

    public void bqy(String string) {
        this.bsyr = string;
    }

    public nkh fja() {
        return this.Texture;
    }

    public void aaa(nkh nkh2) {
        this.Texture = nkh2;
    }

    public boolean saw() {
        return this.bsyq != null;
    }

    public String sax() {
        return SFAttributeTypes.adx(this.bsyp);
    }

    public neh dwv(int n) {
        if (this.bsyq == null) {
            return null;
        }
        int n2 = this.bsyq.length;
        for (int i = 0; i < n2; ++i) {
            if (this.bsyq[i].AttributeType != n) continue;
            return this.bsyq[i];
        }
        return null;
    }
}

