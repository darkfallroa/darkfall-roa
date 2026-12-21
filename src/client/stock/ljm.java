// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.util.SFGUIHitTestResult;
import spenefett.hid.gui.util.SFGUIHorizontalAlignment;
import spenefett.hid.gui.util.SFGUISpriteSizeMode;
import spenefett.hid.gui.util.SFGUIVerticalAlignment;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;

public class ljm
extends ljh {
    private ljw bchq;
    private String Texture;
    private SFGUIVerticalAlignment bchr = SFGUIVerticalAlignment.VERTICAL_TOP;
    private SFGUIHorizontalAlignment bchs = SFGUIHorizontalAlignment.HORIZONTAL_LEFT;
    private SFGUISpriteSizeMode bcht = SFGUISpriteSizeMode.AUTOSIZE;
    private SFVector2 qsc = new SFVector2(1.0f, 1.0f);
    private int bchb;
    private float bchu = 0.0f;
    private float bchv = 0.0f;
    private float bchw = 0.0f;
    private float bchx = 0.0f;

    public ljm() {
        this.bchq = new ljw();
    }

    public final void bel(String string) {
        if (string == null) {
            nhv.aav(5, "SFGUIComponentSprite", "setTexture(): Can't set a null texture");
            assert (false);
            return;
        }
        if (this.Texture != null && this.Texture.equalsIgnoreCase(string)) {
            return;
        }
        this.Texture = string;
        this.bchq.aaa(this.bcgr.bcfu.ben(this.Texture));
        this.qci();
    }

    public final String qch() {
        return this.Texture;
    }

    @Override
    public void djr(int n) {
        super.djr(n);
    }

    @Override
    public void djs(int n) {
        super.djs(n);
    }

    @Override
    protected void qbj() {
        super.qbj();
        this.qci();
    }

    @Override
    protected void qax() {
        super.qax();
        this.qci();
    }

    @Override
    protected void qay() {
        super.qay();
        this.qci();
    }

    @Override
    protected void qbk() {
        super.qbk();
        this.qci();
    }

    private final void qci() {
        if (this.bchq.qdl().hcv() == 0) {
            this.bcgr.aaa(this, true);
            return;
        }
        if (!this.qbg()) {
            if (this.bchq.cwi()) {
                this.bchq.remove();
            }
            return;
        }
        if (!this.bchq.cwi()) {
            this.bchq.qcs();
        }
        boolean bl = false;
        this.bchu = 1.0f;
        this.bchv = 1.0f;
        float f = this.qan();
        float f2 = this.qao();
        float f3 = this.bchq.qdl().qej() - this.bchq.qdl().qei();
        float f4 = this.bchq.qdl().qeh() - this.bchq.qdl().qeg();
        switch (this.bcht) {
            case NONE: {
                break;
            }
            case AUTOSIZE: {
                f = f3;
                f2 = f4;
                break;
            }
            case FIXED_SCALE: {
                bl = true;
                this.bchu = this.qsc.x;
                this.bchv = this.qsc.y;
                break;
            }
            case STRETCH: {
                bl = true;
                this.bchu = f / f3;
                this.bchv = f2 / f4;
                break;
            }
            case STRETCH_KEEP_RATIO: {
                bl = true;
                this.bchu = f / f3;
                this.bchu = this.bchv = Math.min(f2 / f4, this.bchu);
            }
        }
        if (!nfu.aav(f, this.qan(), ljc.bcfp) || !nfu.aav(f2, this.qao(), ljc.bcfp)) {
            this.abk(f, f2);
            return;
        }
        float f5 = -this.bchq.qdl().qei();
        float f6 = -this.bchq.qdl().qeg();
        this.bchq.bht(bl);
        if (bl) {
            this.bchq.abo(this.bchu, this.bchv);
            f3 *= this.bchu;
            f4 *= this.bchv;
            f5 *= this.bchu;
            f6 *= this.bchv;
        }
        this.bchw = 0.0f;
        this.bchx = 0.0f;
        switch (this.bchs) {
            case HORIZONTAL_LEFT: {
                this.bchw = 0.0f;
                break;
            }
            case HORIZONTAL_CENTRE: {
                this.bchw = (this.qan() - f3) / 2.0f;
                break;
            }
            case HORIZONTAL_RIGHT: {
                this.bchw = this.qan() - f3;
            }
        }
        switch (this.bchr) {
            case VERTICAL_TOP: {
                this.bchx = 0.0f;
                break;
            }
            case VERTICAL_CENTRE: {
                this.bchx = (this.qao() - f4) / 2.0f;
                break;
            }
            case VERTICAL_BOTTOM: {
                this.bchx = this.qao() - f4;
            }
        }
        this.bchw += f5;
        this.bchx += f6;
        float f7 = this.bchw + f3;
        float f8 = this.bchx + f4;
        this.bchq.aau(this.qar() + Math.round(this.bchw), this.qas() + Math.round(this.bchx), Math.round(f7 - this.bchw), Math.round(f8 - this.bchx));
        switch (this.qav()) {
            case CLIP_NONE: {
                this.bchq.bhs(false);
                break;
            }
            case CLIP_PARENT_ALL: 
            case CLIP_PARENT_CLIENT: {
                int n = this.qbb();
                int n2 = this.qbc();
                int n3 = this.qbd();
                int n4 = this.qbe();
                this.bchq.bhs(true);
                this.bchq.aat(n, n2, n3 - n, n4 - n2);
            }
        }
        this.bchq.aag(this.qbq(), this.qbr(), this.qbs(), this.qbm());
        this.bchq.bhr(true);
    }

    @Override
    public void tick(SFGameTime sFGameTime) {
        this.qci();
    }

    @Override
    public SFGUIHitTestResult abl(float f, float f2) {
        SFGUIHitTestResult sFGUIHitTestResult = super.abl(f, f2);
        if (sFGUIHitTestResult != SFGUIHitTestResult.HT_CLIENT) {
            return sFGUIHitTestResult;
        }
        if (this.Texture == null || !this.bchq.cwi()) {
            return sFGUIHitTestResult;
        }
        f -= this.bchw;
        f2 -= this.bchx;
        if (this.bchq.qdl().aiy(Math.round(f /= this.bchu), Math.round(f2 /= this.bchv))) {
            return SFGUIHitTestResult.HT_CLIENT;
        }
        return SFGUIHitTestResult.HT_NONE;
    }

    public final SFGUIVerticalAlignment qcj() {
        return this.bchr;
    }

    public final void aaa(SFGUIVerticalAlignment sFGUIVerticalAlignment) {
        if (this.bchr == sFGUIVerticalAlignment) {
            return;
        }
        this.bchr = sFGUIVerticalAlignment;
        this.qci();
    }

    public final SFGUIHorizontalAlignment qck() {
        return this.bchs;
    }

    public final void aaa(SFGUIHorizontalAlignment sFGUIHorizontalAlignment) {
        if (this.bchs == sFGUIHorizontalAlignment) {
            return;
        }
        this.bchs = sFGUIHorizontalAlignment;
        this.qci();
    }

    public final float qcl() {
        return this.qsc.x;
    }

    public final float qcm() {
        return this.qsc.y;
    }

    public final void abn(float f, float f2) {
        if (nfu.aav(f, this.qsc.x, ljc.bcfr) && nfu.aav(f2, this.qsc.y, ljc.bcfr)) {
            return;
        }
        this.qsc.x = f;
        this.qsc.y = f2;
        this.qci();
    }

    public final SFGUISpriteSizeMode qcn() {
        return this.bcht;
    }

    public final void aaa(SFGUISpriteSizeMode sFGUISpriteSizeMode) {
        if (this.bcht == sFGUISpriteSizeMode) {
            return;
        }
        this.bcht = sFGUISpriteSizeMode;
        this.qci();
    }

    @Override
    public int djq(int n) {
        this.bchb = n++;
        if (this.bchq != null) {
            this.bchq.djw(this.bchb);
        }
        return n;
    }
}

