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

public class bhi
extends ieo {
    public static final int csr = 44;
    public static final int css = 322;
    public static final int cst = 144;
    public static final boolean csu = true;
    private int bsH;
    private String bD = "";
    private float ana;
    private SFGUID FontGUID;
    private boolean anc = true;
    private final SFRectangle anb = new SFRectangle();
    private SFColorRGBA Color = SFColorRGBA.BRIGHT_WHITE;
    private SFPoint anf = SFPoint.ZERO;
    private SFSize ang = SFSize.llm;
    private int LB = 0;

    public static boolean hF(int n2) {
        if ((n2 & 1) != 0) {
            n2 &= 0xFFFFFFFE;
        } else {
            switch (n2 & 0x2C) {
                case 4: 
                case 8: 
                case 32: {
                    break;
                }
                default: {
                    return false;
                }
            }
            switch ((n2 &= 0xFFFFFFD3) & 0x142) {
                case 2: 
                case 64: 
                case 256: {
                    break;
                }
                default: {
                    return false;
                }
            }
            switch ((n2 &= 0xFFFFFEBD) & 0x90) {
                case 0: 
                case 16: 
                case 128: {
                    break;
                }
                default: {
                    return false;
                }
            }
            n2 &= 0xFFFFFF6F;
        }
        return n2 == 0;
    }

    public bhi(how how2, String string) {
        super(how2, string, 1, 2048, 32);
    }

    public final void setDisplayMethod(int n2) {
        assert (bhi.hF(n2));
        if (n2 == this.bsH) {
            return;
        }
        this.bsH = n2;
        this.BP(128);
    }

    public final void c(SFPoint sFPoint) {
        if (this.anf.equals(sFPoint)) {
            return;
        }
        this.anf = sFPoint;
        this.BP(4);
        this.BP(256);
    }

    public final void setSize(SFSize sFSize) {
        if (this.ang.j(sFSize)) {
            return;
        }
        this.ang = sFSize;
        this.BP(256);
    }

    public final void setText(String string) {
        if (this.bD.equals(string)) {
            return;
        }
        this.bD = string;
        this.BP(2);
    }

    public void cw(SFGUID sFGUID) {
        if (SFGUID.equal(this.FontGUID, sFGUID)) {
            return;
        }
        this.FontGUID = sFGUID;
        this.BP(64);
    }

    public final void setColor(SFColorRGBA sFColorRGBA) {
        if (this.Color.equals(sFColorRGBA)) {
            return;
        }
        this.Color = sFColorRGBA;
        this.BP(8);
    }

    public final void b(SFRectangle sFRectangle) {
        if (this.anb.equals(sFRectangle)) {
            return;
        }
        this.anb.copyFrom(sFRectangle);
        this.BP(1024);
    }

    public final void aO(float f2) {
        if (koz.E(this.ana, f2)) {
            return;
        }
        this.ana = f2;
        this.BP(16);
    }

    public final void dF(int n2) {
        if (n2 == this.LB) {
            return;
        }
        this.LB = n2;
        this.BP(4096);
    }

    public final void aK(boolean bl2) {
        if (this.anc == bl2) {
            return;
        }
        this.anc = bl2;
        this.BP(32);
    }

    @Override
    protected void uq() {
        assert (this.bCi() != 0);
        assert (this.bD.length() > 0);
        eep eep2 = (eep)this.BO(257);
        int n2 = this.bCi();
        if ((n2 & 1) != 0) {
            n2 |= 0x200;
            eep2.setUsePostClippingRectangle(true);
            eep2.ey(true);
        }
        if ((n2 & 0x1001) != 0) {
            eep2.dF(this.LB);
        }
        if ((n2 & 5) != 0) {
            eep2.setPosition(new SFVector2(this.anf.X, this.anf.Y));
        }
        if ((n2 & 0x41) != 0) {
            eep2.cw(this.FontGUID);
        }
        if ((n2 & 0x11) != 0) {
            eep2.setZPos(this.ana);
        }
        if ((n2 & 9) != 0) {
            eep2.setColor(this.Color);
        }
        if ((n2 & 0x21) != 0) {
            eep2.setVisible(this.anc);
        }
        if ((n2 & 3) != 0) {
            eep2.setText(this.bD);
        }
        if ((n2 & 0x81) != 0) {
            eep2.setDisplayMethod(this.bsH);
        }
        if ((n2 & 0x101) != 0) {
            eep2.setRectStop(new SFVector2(this.anf.X + this.ang.W, this.anf.Y + this.ang.H));
        }
        if ((n2 & 0x504) != 0) {
            eep2.setUsePostClippingRectangle(true);
            n2 |= 0x400;
            eep2.setPostClippingRectangleLeft(this.anb.X);
            eep2.setPostClippingRectangleTop(this.anb.Y);
            eep2.setPostClippingRectangleRight(this.anb.X + this.anb.W);
            eep2.setPostClippingRectangleBottom(this.anb.Y + this.anb.H);
        }
        eep2.gG(n2);
        this.c(eep2);
        n2 = 0;
    }

    @Override
    protected void a(ny ny2, cld cld2) {
        eep eep2;
        if (cld2 instanceof eep && ((eep2 = (eep)cld2).Hu() & 1) != 0) {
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
    public String toString() {
        return super.toString();
    }

    @Override
    protected boolean isVisible() {
        return this.anc;
    }
}

