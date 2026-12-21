// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;

public class gmj
extends alc
implements ajy,
fzu {
    private att hsL;
    private final dck hsM;
    private final dck hsN;
    private final bcs aK;
    private int ResourceType = -1;
    private final ihz esY;
    private int hsO = 0;
    private int hsP = 0;

    public gmj(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, ihz ihz2) {
        super(bcs2, string, sFPoint, sFSize);
        this.esY = ihz2;
        this.aK = bcs2;
        this.hsM = new dck(this.fvt, null, SFPoint.ZERO, this.getSize(), this.aK.kDy, "");
        this.hsN = new dck(this.fvt, null, SFPoint.ZERO, this.getSize(), this.aK.kDA, "");
        this.c(this.hsM);
        this.c(this.hsN);
    }

    public void S(int n2) {
        fcv fcv2;
        if (this.ResourceType == n2) {
            return;
        }
        this.ResourceType = n2;
        if (this.hsL != null) {
            this.hsL.remove();
            this.hsL = null;
        }
        if ((fcv2 = hsj.bvJ().pi(this.ResourceType)) == null || !(fcv2 instanceof cex)) {
            this.ResourceType = -1;
            this.bfL();
            return;
        }
        cex cex2 = (cex)fcv2;
        aur aur2 = aur.gb(this.ResourceType);
        if (aur2 == null) {
            this.ResourceType = -1;
            this.bfL();
            return;
        }
        lzk lzk2 = aur2.kS();
        this.hsL = new att(this.fvt, (String)null, SFPoint.ZERO, this.getSize(), aur2.kS());
        SFVector2 sFVector2 = new SFVector2((float)this.getSize().W / (float)lzk2.ang.W, (float)this.getSize().H / (float)lzk2.ang.H);
        this.hsL.a(sFVector2);
        this.c(this.hsL);
        this.hsL.aGg();
        this.bfL();
    }

    public int br() {
        return this.ResourceType;
    }

    private boolean bfK() {
        cex cex2 = (cex)hsj.bvJ().pi(this.ResourceType);
        if (cex2 == null) {
            return true;
        }
        return this.esY.CH(this.br()) + this.esY.CI(this.br()) == 0;
    }

    void bfL() {
        int n2;
        int n3;
        cex cex2 = (cex)hsj.bvJ().pi(this.ResourceType);
        if (cex2 == null) {
            this.hsN.D("");
            this.hsM.D("");
            return;
        }
        if (cex2.zu()) {
            n3 = 20;
            n2 = 10;
        } else {
            n3 = 5;
            n2 = 1;
        }
        this.hsO = this.esY.CH(this.br());
        if (this.hsO < n3) {
            this.hsN.a(this.aK.kDB);
        } else {
            this.hsN.a(this.aK.kDA);
        }
        this.hsN.D("" + this.hsO);
        if (!cex2.zt()) {
            this.hsM.D("");
            return;
        }
        this.hsP = this.esY.CI(this.br());
        if (this.hsP < n2) {
            this.hsM.a(this.aK.kDz);
        } else {
            this.hsM.a(this.aK.kDy);
        }
        this.hsM.D("" + this.hsP);
        this.bfM();
        this.hsM.aGf();
        this.hsN.aGf();
    }

    public final boolean a(fzj fzj2, boolean bl2) {
        if (bl2) {
            return true;
        }
        this.S(fzj2.agc().Type);
        return false;
    }

    public final boolean a(gmj gmj2, boolean bl2) {
        if (bl2) {
            return true;
        }
        int n2 = this.ResourceType;
        int n3 = gmj2.br();
        this.S(n3);
        gmj2.S(n2);
        return false;
    }

    private void bfM() {
        SFColorRGBA sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        if (this.aK.bAE.acF() && this.aK.bAE.acy() == this) {
            if (!this.aK.bAE.acz()) {
                sFColorRGBA = sFColorRGBA.newShiftedBy(this.aK.byg.kbh);
            }
        } else if (this.aGp()) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.aK.kCZ.arq);
        } else if (this.bfK()) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.aK.kCZ.arp);
        }
        if (this.hsL != null) {
            this.hsL.b(sFColorRGBA);
        }
    }

    @Override
    protected void di() {
        super.di();
        this.bfM();
    }

    @Override
    protected void dj() {
        super.dj();
        this.bfM();
    }

    @Override
    protected void cK() {
        aur aur2;
        super.cK();
        if (this.ResourceType != -1 && (aur2 = aur.gb(this.ResourceType)) != null) {
            ArrayList arrayList = kvs.cgy();
            this.aK.a(null, aur2, (List)arrayList);
            az az2 = aur2.zt() ? new az(this.aK.kEB, "Quantity: " + this.hsP + " / " + this.hsO) : new az(this.aK.kEB, "Quantity: " + this.hsO);
            arrayList.add(az2);
            this.aK.a(aur2.kS(), arrayList);
        }
    }

    @Override
    protected void G() {
        super.G();
        if (this.ResourceType != -1 && !this.fvt.btn()) {
            this.aK.bAE.b(this, this.aK.bsZ());
        }
    }

    @Override
    public boolean a(eqi eqi2) {
        return eqi2 instanceof fzj || eqi2 instanceof gmj;
    }

    @Override
    public void qH() {
    }

    @Override
    public void qI() {
    }

    @Override
    public void df() {
        this.bfM();
    }

    @Override
    public void dh() {
        this.bfM();
    }

    @Override
    public boolean a(alc alc2, boolean bl2) {
        if (alc2 instanceof gmj) {
            return ((gmj)alc2).a(this, bl2);
        }
        if (alc2 instanceof hoh) {
            if (bl2) {
                return true;
            }
            this.S(-1);
            return false;
        }
        return false;
    }

    @Override
    public void dg() {
        this.bfM();
    }
}

