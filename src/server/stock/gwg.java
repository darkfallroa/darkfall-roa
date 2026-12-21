// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class gwg
extends ggb {
    private final bcs aK;
    private final dck[] hLb = new dck[hsj.ixV.size()];
    private final att[] hLc = new att[hsj.ixV.size()];
    private boolean hLd = false;
    public SFColorRGBA hLe = null;
    public final eys hLf = new eys();
    private final hcz hz = new iep(this);
    private final fvj dQt = new iel(this);

    private SFRectangle xP(int n2) {
        int n3 = this.getWidth() - 4;
        int n4 = this.getHeight() - 6;
        int n5 = 2;
        int n6 = 2;
        int n7 = (n3 + 2) / 8;
        int n8 = n7 - 2;
        int n9 = (n4 + 4) / 2;
        int n10 = n9 - 2;
        int n11 = n6 + n9 * (n2 / 8);
        int n12 = n5 + n7 * (n2 % 8);
        return new SFRectangle(n12, n11, n8, n10);
    }

    public gwg(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(bcs2, string, sFPoint, sFSize, bcs2.kDp);
        this.aK = bcs2;
        boolean bl2 = false;
        boolean bl3 = false;
        for (int i2 = 0; i2 < hsj.ixV.size(); ++i2) {
            ejn ejn2 = (ejn)hsj.ixV.get(i2);
            this.hLb[i2] = new dck(bcs2, "Color " + i2 + " '" + ejn2.DisplayName + "' text", this.xQ(i2), kcc.kba, (double)ejn2.Color.g >= 0.71 ? bcs2.byi : bcs2.byj, "" + ejn2.foI);
            this.hLc[i2] = new att((hnf)bcs2, "Color " + i2 + " '" + ejn2.DisplayName + "' sprite", this.xR(i2), kcc.kaY.ang, kcc.kaY);
            this.hLc[i2].b(ejn2.Color);
            this.c(this.hLc[i2]);
            this.c(this.hLb[i2]);
        }
    }

    private void blc() {
        for (int i2 = 0; i2 < 16; ++i2) {
            SFRectangle sFRectangle = this.xP(i2);
            this.hLb[i2].j(sFRectangle);
        }
    }

    @Override
    protected void cL() {
        super.cL();
        this.blc();
    }

    @Override
    protected void H() {
        this.fvt.a(this.isFocusOwner(), this.dQt);
        super.H();
        if (!this.isFocusOwner()) {
            this.Q(null);
        }
    }

    private void bld() {
    }

    @Override
    protected void G() {
        dck dck2 = (dck)this.a(this.aFW(), dck.class);
        if (dck2 != null) {
            this.e(dck2.getText().charAt(0));
            return;
        }
        super.G();
    }

    protected void Q(SFColorRGBA sFColorRGBA) {
        if (this.hLd) {
            return;
        }
        this.hLd = true;
        this.hLe = sFColorRGBA;
        this.aK.fbb.JP.aun().a(true, this.hz);
    }

    protected void UQ() {
        this.aK.fbb.JP.aun().a(false, this.hz);
        this.hLf.aKM();
        this.aK.bzI.aGT();
    }

    protected SFPoint xQ(int n2) {
        int n3 = n2 % 4;
        int n4 = n2 / 4;
        SFPoint sFPoint = new SFPoint(n3 * kcc.kba.W, n4 * kcc.kba.H);
        return sFPoint;
    }

    protected SFPoint xR(int n2) {
        int n3 = n2 % 4;
        int n4 = n2 / 4;
        SFPoint sFPoint = new SFPoint(n3 * kcc.kba.W + (kcc.kba.W - kcc.kaY.ang.W) / 2, n4 * kcc.kba.H + (kcc.kba.H - kcc.kaY.ang.H) / 2);
        return sFPoint;
    }

    protected void e(char c2) {
        c2 = Character.toLowerCase(c2);
        for (int i2 = 0; i2 < hsj.ixV.size(); ++i2) {
            if (c2 != ((ejn)hsj.ixV.get((int)i2)).foI.charValue()) continue;
            this.Q(((ejn)hsj.ixV.get((int)i2)).Color);
            return;
        }
    }
}

