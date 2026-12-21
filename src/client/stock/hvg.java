// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedList;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hvg
extends jzp {
    private static SFSize almr = new SFSize(4, 4);
    private static SFSize akyw = new SFSize(64, 28);
    private final hvn aoru;
    private final kuh aorv;
    private final SFControlButton aorw;
    private final SFControlButton aorx;
    private final lev aory;
    private final kzh aorz;
    private boolean Initialized;
    private SFComponent aosa;
    private kdw aosb;
    private kdw aosc;
    private final ndn aosd = new hvh(this);
    private final ndk aose = new hvi(this);
    private final ndk aosf = new hvj(this);
    private final ndk aosg = new hvk(this);

    public hvg(jzh jzh2, String string, SFPoint sFPoint, SFSize sFSize, hvn hvn2, ndk ndk2) {
        super(jzh2, string, sFPoint, sFSize, hvn2.aoss, new ked(new SFSize(200, 100), new SFSize(800, 600)), new kec(ndk2));
        this.aoru = hvn2;
        SFSize sFSize2 = sFSize.aav(hvn2.aoss.axdw.axud.piq());
        this.aorv = new kuh(this.axfv, null, SFPoint.ZERO, sFSize2, this.aoru.aost);
        this.aaz(this.aorv);
        int n = hvg.almr.W;
        int n2 = hvg.almr.H;
        this.aorv.aca(new SFPoint(n + 1, n2 + 1));
        this.aory = new lev(this.axfv, null, new SFPoint(n, n2), new SFSize(sFSize2.W - hvg.almr.W - n, sFSize2.H - hvg.almr.H - hvg.akyw.H - hvg.almr.H - n2), this.aoru.aosu);
        this.aorv.aal(this.aory);
        n2 += this.aory.ovu();
        this.aorz = new kzh(this.axfv, null, SFPoint.ZERO, SFSize.btwg, hvg.aaa(this.aoru), new nky());
        this.aory.pvk().ouf().aaa(this.aorz);
        n = sFSize2.W - hvg.almr.W;
        this.aorx = new lfp(this.axfv, null, new SFPoint(n -= hvg.akyw.W, n2 += hvg.almr.H), akyw, SFControlButton$Mode.Click, this.aoru.aosw, "Close");
        this.aorx.pti().aaa(true, this.aosf);
        this.aorv.aal(this.aorx);
        n -= hvg.almr.W;
        this.aorw = new lfp(this.axfv, null, new SFPoint(n -= hvg.akyw.W, n2), akyw, SFControlButton$Mode.Click, this.aoru.aosw, "Refresh");
        this.aorw.pti().aaa(true, this.aose);
        this.aorv.aal(this.aorw);
        n -= hvg.almr.W;
    }

    public final void mpm() {
        this.aorz.prm();
        kom kom2 = this.axfv.axln;
        SFComponent sFComponent = kom2.aab(kom2.ovk(), SFComponent.class);
        this.aorz.aab(null, kom2);
        if (sFComponent != null) {
            this.aorz.abb(sFComponent);
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.mpm();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        if (this.aosb != null) {
            this.aosb.ous();
            this.aosb = null;
        }
        if (this.aosc != null) {
            this.aosc.ous();
            this.aosc = null;
        }
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzy() {
        assert (this.Initialized);
        super.lzy();
        this.mpo();
    }

    @Override
    public void lzu() {
        assert (this.Initialized);
        SFComponent sFComponent = (SFComponent)this.aorz.prl();
        if (sFComponent != null) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            String string = sFComponent.toString();
            linkedList.add(new kdu(this.aoru.aoth, string));
            ArrayList arrayList = new ArrayList();
            sFComponent.aeh(arrayList);
            for (nhn nhn2 : arrayList) {
                linkedList.add(new kdu(this.aoru.aotg, nhn2.btin + ": " + nhn2.btio));
            }
            this.axfv.aaa(null, linkedList);
            return;
        }
        super.lzu();
    }

    private static final kzj aaa(hvn hvn2) {
        return new kzj(hvn2.aosv, hvn2.aosx, hvn2.aosy, hvn2.aosz, hvn2.aota, hvn2.aotb);
    }

    private SFComponent mpn() {
        if (this.owp()) {
            return (SFComponent)this.aorz.prk();
        }
        return null;
    }

    void mpo() {
        SFComponent sFComponent = this.mpn();
        if (sFComponent == this.aosa) {
            return;
        }
        if (this.aosb != null) {
            this.aosb.ous();
            this.aosb = null;
        }
        if (this.aosc != null) {
            this.aosc.ous();
            this.aosc = null;
        }
        this.aosa = sFComponent;
        if (this.aosa != null) {
            SFRectangle sFRectangle = this.axfv.axln.aaa(this.aosa, this.aosa.ovw());
            this.aosb = this.aaa(null, sFRectangle, this.aoru.aotc, this.aoru.aotd);
            sFRectangle = this.axfv.axln.aaa(this.aosa, this.aosa.ows());
            this.aosc = this.aaa(null, sFRectangle, this.aoru.aote, this.aoru.aotf);
            this.ovx();
        }
    }

    private hvl aaa(String string, SFRectangle sFRectangle, kee kee2, SFColorRGBA sFColorRGBA) {
        int n = sFRectangle.W;
        int n2 = sFRectangle.H;
        SFSize sFSize = kee2.axud.pir();
        if (n < sFSize.W) {
            n = sFSize.W;
        }
        if (n2 < sFSize.H) {
            n2 = sFSize.H;
        }
        hvl hvl2 = new hvl(this.axfv, string, sFRectangle.getLocation(), new SFSize(n, n2), kee2, sFColorRGBA);
        this.owr().aal(hvl2);
        return hvl2;
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.aosd, 27, SFKeyModifier.SetOfNone);
        this.aorz.bavg.pbq().aaa(bl, this.aosg);
    }
}

