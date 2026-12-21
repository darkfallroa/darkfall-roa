// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class guo
extends lvr {
    public static final lzk cNR = new lzk(335, 36, "gui/vendor/vendor_bar_category.dds");
    public static final lzk gRc = new lzk(335, 36, "gui/vendor/vendor_bar_category.dds");
    public static final eig hID = new eig(25, 25, "gui/vendor/vendor_button_edit_normal.dds", "gui/vendor/vendor_button_edit_pressed.dds");
    private static final int hIE = 10;
    private static final int ot = 8;
    private static final int hIF = 8;
    private static final int hIG = 6;
    private final iaq hIH;
    private att eeQ;
    private jat hII;
    private dck hIJ;
    private bpb hIK;
    private final bcs aK;
    private final boolean cNQ;
    private boolean hIL = false;
    private String hIM;
    private hcz hIN = new awm(this);
    private kii hIO = new awn(this);

    public guo(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, iaq iaq2, boolean bl2) {
        super(bcs2, string, sFPoint, sFSize, bcs2.cvK);
        this.aK = bcs2;
        this.hIH = iaq2;
        this.cNQ = bl2;
        this.hIM = "";
        this.eeQ = new att((hnf)this.aK, "Background", SFPoint.ZERO, guo.cNR.ang, cNR);
        this.c(this.eeQ);
        this.hIJ = new dck(bcs2, null, SFPoint.ZERO, sFSize, bcs2.kDk, "");
        this.c(this.hIJ);
        if (this.cNQ) {
            this.hII = new jat(bcs2, "Edit Button", SFPoint.ZERO, guo.hID.ang, SFControlButton$Mode.Click, this.aK.Tm, hID);
            this.hII.eB().a(true, this.hIN);
            this.c(this.hII);
        }
        this.bjX();
    }

    @Override
    public void B() {
        this.bjZ();
        super.B();
    }

    @Override
    public void cL() {
        super.cL();
        this.bjX();
    }

    @Override
    public void G() {
        super.G();
        this.hIH.c(this);
    }

    public String getLabel() {
        return this.hIM;
    }

    public void setLabel(String string) {
        if (this.hIJ != null) {
            this.hIJ.D(string);
        }
        if (this.hIK != null && !this.hIK.Uy().Dq().equals(string)) {
            this.hIK.Uy().iJ(string);
        }
        this.hIM = string;
    }

    void bjX() {
        int n2;
        eqi eqi2;
        if (this.getWidth() < 50) {
            return;
        }
        if (this.getHeight() < 10) {
            return;
        }
        int n3 = 8;
        if (this.hII != null) {
            this.hII.aI(n3, (this.getHeight() - guo.hID.ang.H) / 2);
            n3 += guo.hID.ang.W + 2;
        }
        if (this.hIK != null) {
            eqi2 = this.hIK;
            n2 = 6;
        } else if (this.hIJ != null) {
            eqi2 = this.hIJ;
            n2 = 8;
        } else {
            return;
        }
        eqi2.f(n3, n2, this.getWidth() - 2 * n3, this.getHeight() - 2 * n2);
    }

    private void bjY() {
        if (this.hIJ != null) {
            this.hIJ.remove();
            this.hIJ = null;
        }
        if (this.hIK == null) {
            this.hIK = new bpb(this.aK, null, SFPoint.ZERO, SFSize.llm, this.aK.kEo, 50);
            this.hIK.Uy().iJ(this.getLabel());
            this.hIK.bTL().a(true, this.hIO, 13, SFKeyModifier.SetOfNone);
            this.c(this.hIK);
            this.hIK.Uy().selectAll();
            alc alc2 = this.aFV();
            alc alc3 = this;
            while (alc2 != null) {
                alc2.i(alc3);
                alc3 = alc2;
                alc2 = alc3.aFV();
            }
            this.aK.JP.a(new awo(this));
        }
        this.bjX();
    }

    private void bjZ() {
        if (this.hIK != null) {
            this.hIK.bTL().a(false, this.hIO, 13, SFKeyModifier.SetOfNone);
            this.hIK.remove();
            this.hIK = null;
        }
        if (this.hIJ == null) {
            this.hIJ = new dck(this.aK, "Catgeory Name", SFPoint.ZERO, SFSize.llm, this.aK.kDk, this.getLabel());
            this.c(this.hIJ);
        }
        this.bjX();
    }

    private void bka() {
        if (!this.cNQ) {
            return;
        }
        if (this.hIK == null) {
            this.bjY();
        } else {
            String string = this.hIK.Uy().Dq().trim();
            this.bjZ();
            if (string.length() > 0) {
                this.setLabel(string);
                this.hIH.d(this);
            }
        }
    }

    public void setPressed(boolean bl2) {
        if (this.hIL == bl2) {
            return;
        }
        this.hIL = bl2;
        this.eeQ.b(this.hIL ? gRc : cNR);
        if (this.hIL) {
            this.eeQ.b(this.aK.byg.kbh);
        } else {
            this.bjZ();
            this.eeQ.b(SFColorRGBA.COLORSHIFT_NEUTRAL);
        }
    }

    static /* synthetic */ void a(guo guo2) {
        guo2.bka();
    }

    static /* synthetic */ bpb b(guo guo2) {
        return guo2.hIK;
    }
}

