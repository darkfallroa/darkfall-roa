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

public class aeg
extends ieo {
    private float ana;
    private final SFVector2 Scaling = new SFVector2(1.0f, 1.0f);
    private final SFRectangle anb = new SFRectangle();
    private boolean anc = true;
    private final SFGUID and;
    private SFColorRGBA ane = SFColorRGBA.COLORSHIFT_NEUTRAL;
    private SFPoint anf = SFPoint.ZERO;
    private SFSize ang = SFSize.llm;

    public aeg(how how2, String string, SFGUID sFGUID) {
        super(how2, string, 1, 2, 512);
        this.and = sFGUID;
    }

    public final void c(SFPoint sFPoint) {
        if (this.anf.equals(sFPoint)) {
            return;
        }
        this.anf = sFPoint;
        this.BP(128);
    }

    public final void setSize(SFSize sFSize) {
        if (this.ang.j(sFSize)) {
            return;
        }
        this.ang = sFSize;
    }

    public final void b(SFColorRGBA sFColorRGBA) {
        if (this.ane.equals(sFColorRGBA)) {
            return;
        }
        this.ane = sFColorRGBA;
        this.BP(4096);
    }

    public final void b(SFRectangle sFRectangle) {
        assert (sFRectangle.W >= 0 && sFRectangle.H >= 0);
        if (this.anb.equals(sFRectangle)) {
            return;
        }
        this.anb.copyFrom(sFRectangle);
    }

    public final void aK(boolean bl2) {
        if (this.anc == bl2) {
            return;
        }
        this.anc = bl2;
        this.BP(512);
    }

    public final void aO(float f2) {
        if (koz.E(this.ana, f2)) {
            return;
        }
        this.ana = f2;
        this.BP(8192);
    }

    @Override
    protected final void uq() {
        assert (this.bCi() != 0);
        hrt hrt2 = (hrt)this.BO(262);
        int n2 = this.bCi();
        if ((n2 & 1) != 0) {
            hrt2.ey(true);
        }
        hrt2.An(n2);
        hrt2.ji(this.and);
        if ((n2 & 1) != 0) {
            hrt2.zB(Math.max(this.ang.W, 5));
            hrt2.zy(Math.max(this.ang.H, 5));
        }
        if ((n2 & 0x1001) != 0) {
            hrt2.setColor(this.ane);
        }
        if ((n2 & 0x81) != 0) {
            hrt2.setTranslation(new SFVector2(this.anf.X, this.anf.Y));
        }
        if ((n2 & 0x401) != 0) {
            hrt2.lx(false);
        }
        if ((n2 & 0x2001) != 0) {
            hrt2.setZPos(this.ana);
        }
        if ((n2 & 0x201) != 0) {
            hrt2.setVisible(this.anc);
        }
        if ((n2 & 0x11) != 0) {
            hrt2.setUseRotation(false);
        }
        if ((n2 & 0x21) != 0) {
            hrt2.setRotation(0.0f);
        }
        if ((n2 & 0x41) != 0) {
            float f2 = (float)this.ang.W / 2.0f;
            float f3 = (float)this.ang.H / 2.0f;
            hrt2.setRotationCenter(new SFVector3(f2, f3, 0.0f));
        }
        if ((n2 & 5) != 0) {
            hrt2.setUseScaling(false);
        }
        if ((n2 & 9) != 0) {
            hrt2.setScaling(this.Scaling);
        }
        this.c(hrt2);
        n2 = 0;
    }

    @Override
    protected final void a(ny ny2, cld cld2) {
        hrt hrt2;
        if (cld2 instanceof hrt && ((hrt2 = (hrt)cld2).bum() & 1) != 0) {
            switch (ny2.getResult()) {
                case 0: {
                    this.bCj();
                    return;
                }
            }
        }
        super.a(ny2, cld2);
    }

    @Override
    protected boolean isVisible() {
        return this.anc;
    }
}

