// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFRectangle;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public final class ljw
extends lju {
    private lki bcjs = null;
    private float bcjt = 1.0f;
    private float ScaleY = 1.0f;
    private boolean UseScaling = false;
    private float Rotation = 0.0f;
    private float bbzq = 0.0f;
    private float bbzr = 0.0f;
    private float bcju = 0.0f;
    private boolean UseRotation = false;
    private static final int bcjv = 65536;
    private static final int bcjw = 131072;
    private static final int bcjx = 262144;
    private static final int bcjy = 524288;
    private static final int bcjz = 0x100000;
    private static final int bcka = 0x200000;

    public final lki qdl() {
        return this.bcjs;
    }

    public final void aaa(lki lki2) {
        if (this.bcjs == lki2) {
            return;
        }
        if (lki2 == null) {
            nhv.aav(5, "SFGUIEngineObjectSprite", "setTexture(): Can't have a null Texture: " + String.valueOf(this));
            assert (false);
            return;
        }
        this.bcjs = lki2;
        this.dju(0x200000);
    }

    @Override
    public void qcs() {
        if (this.bcjs == null) {
            nhv.aav(5, "SFGUIEngineObjectSprite", "create(): Can't create sprite without a texture name: " + String.valueOf(this));
            assert (false);
            return;
        }
        super.qcs();
    }

    public final boolean qdm() {
        return this.UseScaling;
    }

    public final void bht(boolean bl) {
        if (this.UseScaling == bl) {
            return;
        }
        this.UseScaling = bl;
        this.dju(65536);
    }

    public final float qdn() {
        return this.Rotation;
    }

    public final void auh(float f) {
        if (nfu.aav(f, this.Rotation, 0.001f)) {
            return;
        }
        this.Rotation = f;
        this.dju(524288);
    }

    public final boolean qdo() {
        return this.UseRotation;
    }

    public final void bhu(boolean bl) {
        if (this.UseRotation == bl) {
            return;
        }
        this.UseRotation = bl;
        this.dju(262144);
    }

    public final float qdp() {
        return this.bbzq;
    }

    public final float qdq() {
        return this.bbzr;
    }

    public final float qdr() {
        return this.bcju;
    }

    public final void aas(float f, float f2, float f3) {
        if (nfu.aav(f, this.bbzq, 0.001f) && nfu.aav(f2, this.bbzr, 0.001f) && nfu.aav(f3, this.bcju, 0.001f)) {
            return;
        }
        this.bbzq = f;
        this.bbzr = f2;
        this.bcju = f3;
        this.dju(0x100000);
    }

    public final float qds() {
        return this.bcjt;
    }

    public final float qdt() {
        return this.ScaleY;
    }

    public final void abo(float f, float f2) {
        if (nfu.aav(f, this.bcjt, 0.001f) && nfu.aav(f2, this.ScaleY, 0.001f)) {
            return;
        }
        this.bcjt = f;
        this.ScaleY = f2;
        this.dju(131072);
    }

    @Override
    boolean qdi() {
        if (this.bcjs == null) {
            return false;
        }
        return this.bcjs.hcv() != 0;
    }

    void aaa(mlv mlv2) {
        mlv2.bnh(true);
        mlv2.bmeq |= 0x4000;
        if (this.djv(1)) {
            mlv2.setZPos((float)this.qcv() / 1000.0f * 0.5f + 0.1f);
            mlv2.bmeq |= 0x2000;
        }
        if (this.djv(2)) {
            mlv2.setVisible(this.qcw());
            mlv2.bmeq |= 0x200;
        }
        if (this.djv(4)) {
            mlv2.aar(new SFRectangle(this.qcy(), this.qcz(), this.qda(), this.qdb()));
            mlv2.bmeq |= 0x4800;
        }
        if (this.djv(8)) {
            mlv2.bng(this.qcx());
            mlv2.bmeq |= 0x400;
        }
        if (this.djv(16)) {
            mlv2.aao(new SFVector2(this.qdc(), this.qdd()));
            mlv2.bmeq |= 0x80;
        }
        if (this.djv(32)) {
            mlv2.acn(new SFColorRGBA(this.qde(), this.qdf(), this.qdg(), this.qdh()));
            mlv2.bmeq |= 0x1000;
        }
        if (this.djv(65536)) {
            mlv2.bne(this.qdm());
            mlv2.bmeq |= 4;
        }
        if (this.djv(131072)) {
            mlv2.aan(new SFVector2(this.qds(), this.qdt()));
            mlv2.bmeq |= 8;
        }
        if (this.djv(262144)) {
            mlv2.bnf(this.qdo());
            mlv2.bmeq |= 0x10;
        }
        if (this.djv(524288)) {
            mlv2.axa(this.qdn());
            mlv2.bmeq |= 0x20;
        }
        if (this.djv(0x100000)) {
            mlv2.ain(new SFVector3(this.qdp(), this.qdq(), this.qdr()));
            mlv2.bmeq |= 0x40;
        }
        if (this.djv(0x200000)) {
            mlv2.bly(this.bcjs.bclf);
            mlv2.bmeq |= 0x100;
        }
    }
}

