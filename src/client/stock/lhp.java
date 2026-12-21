// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class lhp
extends lhl {
    private float bbzs;
    private final SFVector2 bbzw = new SFVector2(1.0f, 1.0f);
    private final SFRectangle bbzx = new SFRectangle();
    private boolean bbzj = true;
    private final SFGUID bbzy;
    private SFColorRGBA aosn = SFColorRGBA.COLORSHIFT_NEUTRAL;
    private SFPoint erc = SFPoint.ZERO;
    private SFSize erd = SFSize.btwg;

    public lhp(lid lid2, String string, SFGUID sFGUID) {
        super(lid2, string, 1, 2, 512);
        this.bbzy = sFGUID;
    }

    public final void acl(SFPoint sFPoint) {
        if (this.erc.equals(sFPoint)) {
            return;
        }
        this.erc = sFPoint;
        this.djf(128);
    }

    public final void aas(SFSize sFSize) {
        if (this.erd.aaw(sFSize)) {
            return;
        }
        this.erd = sFSize;
    }

    public final void acf(SFColorRGBA sFColorRGBA) {
        if (this.aosn.equals(sFColorRGBA)) {
            return;
        }
        this.aosn = sFColorRGBA;
        this.djf(4096);
    }

    public final void aam(SFRectangle sFRectangle) {
        assert (sFRectangle.W >= 0 && sFRectangle.H >= 0);
        if (this.bbzx.equals(sFRectangle)) {
            return;
        }
        this.bbzx.copyFrom(sFRectangle);
    }

    public final void bhh(boolean bl) {
        if (this.bbzj == bl) {
            return;
        }
        this.bbzj = bl;
        this.djf(512);
    }

    public final void atw(float f) {
        if (nfu.abs(this.bbzs, f)) {
            return;
        }
        this.bbzs = f;
        this.djf(8192);
    }

    @Override
    protected final void pxl() {
        assert (this.pxo() != 0);
        mlu mlu2 = (mlu)this.dje(262);
        int n = this.pxo();
        if ((n & 1) != 0) {
            mlu2.bjk(true);
        }
        mlu2.dse(n);
        mlu2.bmi(this.bbzy);
        if ((n & 1) != 0) {
            mlu2.dsl(Math.max(this.erd.W, 5));
            mlu2.dsk(Math.max(this.erd.H, 5));
        }
        if ((n & 0x1001) != 0) {
            mlu2.setColor(this.aosn);
        }
        if ((n & 0x81) != 0) {
            mlu2.setTranslation(new SFVector2(this.erc.X, this.erc.Y));
        }
        if ((n & 0x401) != 0) {
            mlu2.bnd(false);
        }
        if ((n & 0x2001) != 0) {
            mlu2.setZPos(this.bbzs);
        }
        if ((n & 0x201) != 0) {
            mlu2.setVisible(this.bbzj);
        }
        if ((n & 0x11) != 0) {
            mlu2.setUseRotation(false);
        }
        if ((n & 0x21) != 0) {
            mlu2.setRotation(0.0f);
        }
        if ((n & 0x41) != 0) {
            float f = (float)this.erd.W / 2.0f;
            float f2 = (float)this.erd.H / 2.0f;
            mlu2.setRotationCenter(new SFVector3(f, f2, 0.0f));
        }
        if ((n & 5) != 0) {
            mlu2.setUseScaling(false);
        }
        if ((n & 9) != 0) {
            mlu2.setScaling(this.bbzw);
        }
        this.aab(mlu2);
        n = 0;
    }

    @Override
    protected final void aab(mqs mqs2, mlr mlr2) {
        mlu mlu2;
        if (mlr2 instanceof mlu && ((mlu2 = (mlu)mlr2).ril() & 1) != 0) {
            switch (mqs2.kph()) {
                case 0: {
                    this.pxp();
                    return;
                }
            }
        }
        super.aab(mqs2, mlr2);
    }

    @Override
    protected boolean isVisible() {
        return this.bbzj;
    }
}

