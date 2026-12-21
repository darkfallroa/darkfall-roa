// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class ihv
extends kay {
    private final kvo aqin;
    private final kvo aqio;
    private final kvo aqip;
    private final kvo aqiq;
    private final boolean ctje;
    private final ndk aqir = new ihw(this);
    private final ndk aqis = new ihx(this);
    private final ndk aqit = new ihy(this);
    final ndk aqiu = new ihz(this);
    boolean Initialized;
    nkq aqiv;
    private iqg aqiw;

    private static final kvo aaa(kbr kbr2, String string, SFPoint sFPoint, int n, int n2, int n3, int n4, String string2) {
        nkh nkh2 = new nkh(n, n2, n3, n4, string2 + ".dds");
        nei nei2 = nlf.btj((String)("texture/dds/" + string2 + "_s.bmp"));
        if (nei2 != null && (n != 0 || n2 != 0)) {
            nei2 = new nej(n, n2, n3, n4, (ndd)nei2);
        }
        return new kvo(kbr2, string, sFPoint, null, nkh2, (ndd)nei2);
    }

    public ihv(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint) {
        this(sFGuiDarkfall, string, sFPoint, false);
    }

    public ihv(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, boolean bl) {
        super((kbr)((Object)sFGuiDarkfall), string, sFPoint, SFSize.btwg);
        this.ctje = bl;
        if (bl) {
            int n = 0;
            this.aqin = ihv.aaa((kbr)((Object)sFGuiDarkfall), null, new SFPoint(n, 7), 0, 0, 4, 32, "gui/border/hotbar/dongle_hinge_ccw");
            this.aal(this.aqin);
            this.aqio = ihv.aaa((kbr)((Object)sFGuiDarkfall), null, new SFPoint(n += this.aqin.ovt(), 0), 0, 17, 47, 46, "gui/border/hotbar/dongle_skill_ccw");
            this.aal(this.aqio);
            this.aqip = ihv.aaa((kbr)((Object)sFGuiDarkfall), null, new SFPoint(n += this.aqio.ovt(), 0), 4, 17, 50, 46, "gui/border/hotbar/dongle_item_sheathed_ccw");
            this.aal(this.aqip);
            this.aqiq = new kvo((kbr)((Object)sFGuiDarkfall), null, this.aqip.ovm().newAdded(0, 4), new SFSize(35, 35), nkh.btxu, (ndd)nlf.btj((String)"texture/dds/dongle_item_sheathed_s.bmp"));
            this.aal(this.aqiq);
            this.ahm(n += this.aqip.ovt(), this.aqip.ovu());
            this.nah();
            this.naf();
            this.nag();
            return;
        }
        int n = 0;
        this.aqin = ihv.aaa((kbr)((Object)sFGuiDarkfall), null, new SFPoint(7, n), 0, 0, 32, 4, "gui/border/hotbar/dongle_hinge");
        this.aal(this.aqin);
        this.aqio = ihv.aaa((kbr)((Object)sFGuiDarkfall), null, new SFPoint(0, n += this.aqin.ovu()), 1, 0, 46, 47, "gui/border/hotbar/dongle_skill");
        this.aal(this.aqio);
        this.aqip = ihv.aaa((kbr)((Object)sFGuiDarkfall), null, new SFPoint(0, n += this.aqio.ovu()), 1, 4, 46, 50, "gui/hotbar/dongle_item_sheathed");
        this.aal(this.aqip);
        this.aqiq = new kvo((kbr)((Object)sFGuiDarkfall), null, this.aqip.ovm().newAdded(7, 0), new SFSize(35, 35), nkh.btxu, (ndd)nlf.btj((String)"texture/dds/dongle_item_sheathed_s.bmp"));
        this.aal(this.aqiq);
        this.ahm(this.aqip.ovt(), n += this.aqip.ovu());
        this.nah();
        this.naf();
        this.nag();
    }

    public final SFRectangle ycu() {
        return this.aqip.ovv();
    }

    public final void byz(boolean bl) {
        this.aqip.bew(!bl);
        this.aqiq.bew(!bl);
    }

    public final void abe(SFColorRGBA sFColorRGBA) {
        this.aqin.abw(sFColorRGBA);
        this.aqio.abw(sFColorRGBA);
        this.aqip.abw(sFColorRGBA);
        this.aqiq.abw(sFColorRGBA);
    }

    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bat(true);
    }

    public void cne() {
        assert (this.Initialized);
        if (this.aqiv != null) {
            this.aqiv.slc();
            this.aqiv = null;
        }
        this.bat(false);
        super.cne();
        this.Initialized = false;
    }

    public void lzu() {
        assert (this.Initialized);
        SFComponent sFComponent = this.aaa(this.ovk(), SFComponent.class);
        if (sFComponent != null && sFComponent == this.aqiw) {
            this.aan(null);
            return;
        }
        super.lzu();
    }

    public void lyq() {
        super.lyq();
        this.lyt().anse.mfl().mpg();
    }

    public SFCursor mpq() {
        return this.axfv.axla;
    }

    public boolean agi(int n, int n2) {
        if (!super.agi(n, n2)) {
            return false;
        }
        for (SFComponent sFComponent : this.oxp()) {
            int n3;
            int n4;
            if (!sFComponent.ahn(n4 = sFComponent.aaa((SFComponent)this, SFDimension.HORIZONTAL, n), n3 = sFComponent.aaa((SFComponent)this, SFDimension.VERTICAL, n2))) continue;
            return true;
        }
        return false;
    }

    void nae() {
        if (!this.lyt().anvb.xss().sse()) {
            return;
        }
        hsf hsf2 = this.lyu().aofz.oba();
        if (hsf2 != null) {
            SFPoint sFPoint = this.aqiw.ovv().getCenterPoint();
            sFPoint = this.axfv.axln.aaa((SFComponent)this, sFPoint);
            sFPoint = new SFPoint(sFPoint.X + 10, sFPoint.Y - 45);
            this.aan(sFPoint);
            if (this.aqiv != null) {
                this.aqiv.slc();
                this.aqiv = null;
            }
            this.aqiv = new nkq(this.axfv.axkk, false);
            this.aqiv.aiw(this.lyt().anvb.mdn().ssl());
            this.aqiv.slb().aaa(true, (ndm)this.aqiu);
            return;
        }
    }

    private void aan(SFPoint sFPoint) {
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        nkh nkh2 = null;
        hsf hsf2 = this.lyu().aofz.oba();
        if (hsf2 instanceof hsf && hsf2.aobs instanceof hsa) {
            this.axfv.aaa(sFPoint, sdt.aaa((SFGuiDarkfall)this.lyt(), (hsa)((hsa)hsf2.aobs), null));
            return;
        }
        if (hsf2 != null) {
            this.lyt().aaa((hrv)hsf2, hsf2.aobs, linkedList);
            nkh2 = hsf2.aobs.fja();
        } else {
            linkedList.add(new kdu(this.lyt().axbn, nfb.bqut.fjh()));
            linkedList.add(new kdu(this.lyt().axbq, nfb.bquu.fjh()));
        }
        this.axfv.aaa(sFPoint, nkh2, linkedList);
    }

    void naf() {
        hsc hsc2 = this.lyu().aofz.oeo();
        if (hsc2 == null) {
            this.aqiq.aag(nkh.btxu);
        } else {
            this.aqiq.aag(hsc2.mjw().fja());
            float f = 0.5625f;
            this.aqiq.abi(f, f);
        }
    }

    void nag() {
        boolean bl = this.lyu().aofz.oep();
        if (this.ctje) {
            this.aqip.aag(bl ? this.lyt().annr.crgt : this.lyt().annr.crgs);
        } else {
            this.aqip.aag(bl ? this.lyt().annr.amrs : this.lyt().annr.amrr);
        }
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)((Object)this.axfv);
    }

    private SFGuiManagerDarkfall lyu() {
        return this.lyt().mfz();
    }

    void nah() {
        hsf hsf2 = this.lyu().aofz.oba();
        if (this.aqiw != null && hsf2 != this.aqiw.aric) {
            this.aqiw.ous();
            this.aqiw = null;
        }
        if (hsf2 != null && this.aqiw == null) {
            SFPoint sFPoint = this.aqio.ovm();
            this.aqiw = new iqg(this.lyt(), null, new SFPoint(sFPoint.X + 7, sFPoint.Y + 11), hsf2.mkk(), hsf2, false, false);
            this.aal((SFComponent)this.aqiw);
            if (this.ctje) {
                this.aqiw.ahl(sFPoint.X + 11, sFPoint.Y + this.aqio.ovu() - 7 - this.aqiw.ovu());
            }
        }
    }

    private void bat(boolean bl) {
        this.lyu().aofz.oap().aaa(bl, (ndm)this.aqit);
        this.lyu().aofz.odx().aaa(bl, (ndm)this.aqir);
        this.lyu().aofz.oea().aaa(bl, (ndm)this.aqis);
    }
}

