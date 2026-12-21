// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.util.SFGUID;

class csc {
    dae qzu;
    Set qzv = ner.rzl();
    SFGUID jik;
    float qzw;
    float hlv = 0.1f;
    final /* synthetic */ csb qzx;

    csc(csb csb2, SFGUID sFGUID, dae dae2) {
        this.qzx = csb2;
        this.jik = sFGUID;
        this.qzu = dae2;
    }

    int gyl() {
        return this.qzv.size();
    }

    void awn(SFGUID sFGUID) {
        this.qzv.add(sFGUID);
    }

    void awo(SFGUID sFGUID) {
        this.qzu.azq(sFGUID);
        this.qzv.remove(sFGUID);
    }

    boolean evk() {
        return this.gyl() > 0;
    }

    float gym() {
        if (this.gyl() > 0) {
            this.qzw += 1.0f;
        }
        if (this.gyl() > 1) {
            int n = this.gyl() - 1;
            this.qzw += (float)n * this.hlv;
        }
        float f = this.qzx.qzq == null ? this.qzx.qzk : this.qzx.qzl;
        float f2 = this.qzw / f * 100.0f;
        this.qzu.aaa(this.qzv, f2, this.qzx.qzt.hvm());
        return this.qzw;
    }
}

