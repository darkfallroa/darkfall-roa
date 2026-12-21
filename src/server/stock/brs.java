// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class brs
extends alc
implements ajl,
ajy,
czi {
    public ixa cNP;
    public final boolean cNQ;
    public final bcs aK;
    public static final lzk cNR = new lzk(449, 61, "gui/vendor/vendor_bar_item.dds");
    public static final lzk cNS = new lzk(102, 33, "gui/vendor/vendor_value_field.dds");
    public static final eig cNT = new eig(25, 25, "gui/vendor/vendor_button_default_normal.dds", "gui/vendor/vendor_button_default_pressed.dds");
    private final aud cNU;
    private att cNV;
    private hkk cNW;
    private goa cNX;
    private fov cNY;
    private fov cNZ;
    private jat cOa;
    private dck cOb;
    private dck cOc;
    private hcz cOd = new bqu(this);
    private hcz cOe = new bqv(this);

    public brs(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, aud aud2, boolean bl2) {
        super(bcs2, string, sFPoint, sFSize);
        this.aK = bcs2;
        this.cNU = aud2;
        this.cNQ = bl2;
        this.cNV = new att((hnf)this.aK, "Background", SFPoint.ZERO, brs.cNR.ang, cNR);
        this.c(this.cNV);
        if (!this.cNQ) {
            this.cNW = new hkk((hnf)this.aK, "Checkbox", SFPoint.ZERO, this.aK.gkd.ftk.ang, this.aK.gkd, "");
            this.cNW.eB().a(true, this.cOd);
            this.c(this.cNW);
        }
    }

    public void iZ(int n2) {
        if (this.cNY != null) {
            this.cNY.tX(n2);
        }
    }

    public void aa(int n2) {
        if (this.cNZ != null) {
            this.cNZ.tX(n2 * 10);
        }
    }

    public void b(ixa ixa2) {
        if (this.cNX != null) {
            this.cNX.remove();
            this.cNX = null;
        }
        if (this.cNY != null) {
            this.cNY.remove();
            this.cNY = null;
        }
        if (this.cNZ != null) {
            this.cNZ.remove();
            this.cNZ = null;
        }
        if (this.cOc != null) {
            this.cOc.remove();
            this.cOc = null;
        }
        if (this.cOa != null) {
            this.cOa.eB().a(false, this.cOe);
            this.cOa.remove();
            this.cOa = null;
        }
        this.cNP = ixa2;
        if (this.cNP == null) {
            return;
        }
        this.cNX = new goa(this.aK, "Item", SFPoint.ZERO, SFSize.llm, this.cNP, this, this.cNQ);
        this.c(this.cNX);
        this.cNY = this.cNP.zu() ? new fov(this.aK, "Price Editor", SFPoint.ZERO, SFSize.llm, this, 0, 5000000, 1, 1, "") : new fov(this.aK, "Price Editor", SFPoint.ZERO, SFSize.llm, this, 0, 100000000, 0, 10, "");
        this.cNY.e(this.cNY.aRP());
        this.c(this.cNY);
        this.cNY.setReadOnly(!this.cNQ);
        this.cNY.tX(this.cNP.bLg());
        if (this.cNQ) {
            this.cOa = new jat(this.aK, "Default Price", SFPoint.ZERO, brs.cNT.ang, SFControlButton$Mode.Click, this.aK.Tm, cNT);
            this.c(this.cOa);
            this.cOa.eB().a(true, this.cOe);
        }
        if (this.cNP.zu() && !this.cNQ) {
            this.cNZ = new fov(this.aK, "Quantity Editor", SFPoint.ZERO, SFSize.llm, this, 0, this.cNP.eo() * 10, 0, 10, "Qt");
            this.cNZ.e(this.cNZ.aRP());
            this.c(this.cNZ);
            this.cNZ.setReadOnly(this.cNQ);
            this.cNZ.tX(this.cNP.eo() * 10);
        }
        this.cOc = new dck(this.aK, "Item Name", SFPoint.ZERO, SFSize.llm, this.aK.kEC.dd, lft.Jn(this.cNP.br()));
        this.c(this.cOc);
        this.VH();
    }

    public ixa VB() {
        return this.cNP;
    }

    public int VC() {
        if (this.cNY == null) {
            return 0;
        }
        return this.cNY.aSc();
    }

    public void dz(boolean bl2) {
        if (this.cNW != null) {
            this.cNW.p(bl2);
        }
    }

    public boolean VD() {
        if (this.cNW == null) {
            return false;
        }
        return this.cNW.eD();
    }

    public int VE() {
        if (this.cNZ != null) {
            return this.cNZ.aSc() / 10;
        }
        if (this.cNP == null) {
            return 0;
        }
        return 1;
    }

    private void VF() {
        if (this.cNP == null) {
            return;
        }
        this.cNU.a(this.cNP, this.VC());
    }

    private void VG() {
        this.cNW.p(!this.cNW.eD());
        if (this.cNP != null) {
            this.cNU.a(this.cNP, this.cNW.eD());
        }
    }

    @Override
    public void B() {
        if (this.cNW != null) {
            this.cNW.eB().a(false, this.cOd);
        }
        super.B();
    }

    @Override
    public void cL() {
        super.cL();
        this.VH();
    }

    @Override
    public void G() {
        super.G();
        this.cNU.a(this);
    }

    void VH() {
        this.cNV.f(0, 0, brs.cNR.ang.W, brs.cNR.ang.H);
        if (this.cNW != null) {
            this.cNW.aI(4, 4);
        }
        if (this.cNX != null) {
            this.cNX.f(27, 6, 48, 48);
        }
        int n2 = this.getWidth() - 9;
        if (this.cOa != null) {
            this.cOa.aI(n2 - this.cOa.getWidth(), 18);
            n2 -= this.cOa.getWidth() + 2;
        }
        if (this.cNY != null) {
            this.cNY.aI(n2 - this.cNY.getWidth(), 18);
            n2 -= this.cNY.getWidth() + 2;
        }
        if (this.cNZ != null) {
            this.cNZ.aI(n2 - this.cNZ.getWidth(), 18);
            n2 -= this.cNZ.getWidth() + 2;
        }
        int n3 = 85;
        if (this.cOc != null) {
            this.cOc.f(n3, 22, n2 - n3, 20);
        }
    }

    void setPressed(boolean bl2) {
    }

    public void VI() {
        if (this.cNP != null) {
            this.cNU.a(this.cNP);
        }
    }

    public final boolean a(fzj fzj2, boolean bl2) {
        if (this.cNX != null) {
            return false;
        }
        if (bl2) {
            return true;
        }
        SFGUID sFGUID = fzj2.aZr().abu;
        this.cNU.a(sFGUID, this);
        return false;
    }

    @Override
    public boolean a(eqi eqi2) {
        if (eqi2 instanceof fzj && this.cNX == null) {
            fzj fzj2 = (fzj)eqi2;
            int n2 = fzj2.aZr().agi().br();
            if (n2 == lft.las) {
                return false;
            }
            if (lft.Km(n2)) {
                return false;
            }
            return !fzj2.agc().zv();
        }
        return false;
    }

    @Override
    public void qH() {
    }

    @Override
    public void qI() {
    }

    @Override
    public void a(fov fov2) {
        if (this.cNP == null) {
            return;
        }
        if (fov2 == this.cNY && !fov2.isReadOnly()) {
            this.cNU.c(this.cNP, fov2.aSc());
        } else {
            this.cNU.b(this.cNP, fov2.aSc() / 10);
        }
    }

    @Override
    public void a(ixa ixa2) {
        this.cNU.a(ixa2);
    }

    static /* synthetic */ void b(brs brs2) {
        brs2.VG();
    }

    static /* synthetic */ void c(brs brs2) {
        brs2.VF();
    }
}

