// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFDocumentOptionsMap;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public abstract class hwe
extends hus {
    private final ndk aovu = new hwf(this);
    private final ndk aovv = new hwg(this);
    boolean Initialized;
    hus aovw;

    public hwe(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hvf hvf2, kea ... keaArray) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, hwe.aaa(keaArray), hvf2);
    }

    protected hwe(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, List list, hvf hvf2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, hvf2, hwe.aaa(list, new hvd(true), new hva(true)));
    }

    public final void mqc() {
        int n;
        assert (this.Initialized);
        this.aovw = new hus(this.mqf(), null, SFPoint.ZERO, new SFSize(100, 100), this.mqf().anoz, new hvc(this.mqd()), new kec(this.aovv));
        koz koz2 = new koz(this.axfv, null, SFPoint.ZERO, this.aovw.pcy(), this.mqf().axaw, true, true, false, true, this.aovv, null);
        this.aovw.aaz(koz2);
        SFDocumentOptionsMap sFDocumentOptionsMap = this.mqe();
        kai kai2 = new kai(koz2, sFDocumentOptionsMap, true);
        koz2.aaa(kai2);
        SFDocumentOptionsMap sFDocumentOptionsMap2 = (SFDocumentOptionsMap)kai2.ouh();
        hnc hnc2 = this.aaa(sFDocumentOptionsMap2);
        koz2.aaa(hnc2);
        koz2.pkx();
        SFSize sFSize = koz2.ovl();
        SFSize sFSize2 = this.aovw.pcy();
        this.aovw.ahm(this.aovw.ovt() + (sFSize.W - sFSize2.W), this.aovw.ovu() + (sFSize.H - sFSize2.H));
        SFPoint[] sFPointArray = new SFPoint[4];
        SFSize[] sFSizeArray = this.ovm();
        sFPointArray[0] = new SFPoint(sFSizeArray.X, sFSizeArray.Y + this.ovu());
        sFPointArray[1] = new SFPoint(sFSizeArray.X + this.ovt(), sFSizeArray.Y);
        sFPointArray[2] = new SFPoint(sFSizeArray.X - this.aovw.ovt(), sFSizeArray.Y);
        sFPointArray[3] = new SFPoint(sFSizeArray.X, sFSizeArray.Y - this.aovw.ovu());
        sFSizeArray = new SFSize[4];
        SFRectangle sFRectangle = this.axfv.axln.ovw();
        for (n = 0; n < sFPointArray.length; ++n) {
            SFRectangle sFRectangle2 = new SFRectangle(sFPointArray[n], this.aovw.ovl());
            SFRectangle sFRectangle3 = sFRectangle.newIntersection(sFRectangle2);
            sFSizeArray[n] = sFRectangle3.getSize();
        }
        n = 0;
        for (int i = 1; i < sFSizeArray.length; ++i) {
            if (sFSizeArray[i].aax(sFSizeArray[n]) <= 0) continue;
            n = i;
        }
        this.aovw.abk(sFPointArray[n]);
        this.bbk(true);
        this.axfv.aaa((String)null, (SFComponent)this.aovw);
        this.aovw.owt();
        this.aovw.ovj().aaa((SFComponent)this.aovw, (float)this.axfv.ozj());
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    protected abstract hnc aaa(SFDocumentOptionsMap var1);

    protected abstract nlg mqd();

    protected abstract SFDocumentOptionsMap mqe();

    protected final SFGuiDarkfall mqf() {
        return (SFGuiDarkfall)this.axfv;
    }

    void bbk(boolean bl) {
        this.aovw.oux().aaa(bl, this.aovu);
    }

    void mqg() {
        assert (this.Initialized);
        assert (this.aovw != null);
        this.axfv.aav(this.aovw);
        assert (this.aovw == null);
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

