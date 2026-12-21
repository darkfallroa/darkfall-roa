// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dhn {
    private int ggx = -1;
    private int wxh = -1;
    private int wxi = -1;
    private float wxj = 0.0f;
    private float wxk = 0.0f;
    private boolean wxl = false;
    private dhf wxm = null;
    public float wxn = 0.0f;
    public float wxo = 0.0f;
    public float wxp = 0.0f;

    public int getResourceType() {
        return this.ggx;
    }

    public void aai(int n) {
        this.ggx = n;
    }

    public int aod() {
        return this.wxh;
    }

    public void aep(int n) {
        this.wxh = n;
    }

    public int iqk() {
        return this.wxi;
    }

    public void bya(int n) {
        this.wxi = n;
    }

    public float iql() {
        return this.wxj;
    }

    public void alc(float f) {
        this.wxj = f;
    }

    public float fns() {
        return this.wxk;
    }

    public void ald(float f) {
        this.wxk = f;
    }

    public dhf iqm() {
        return this.wxm;
    }

    public void aex(dhf dhf2) {
        this.wxm = dhf2;
    }

    public void ale(float f) {
        this.wxk -= f;
    }

    public boolean isActive() {
        return this.wxl;
    }

    public void setActive(boolean bl) {
        this.wxl = bl;
    }

    public dhn iqn() {
        dhn dhn2 = new dhn();
        dhn2.ggx = this.ggx;
        dhn2.wxh = this.wxh;
        dhn2.wxi = this.wxi;
        dhn2.wxj = this.wxj;
        dhn2.wxk = this.wxk;
        dhn2.wxl = this.wxl;
        return dhn2;
    }
}

