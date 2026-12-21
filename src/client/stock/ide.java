// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class ide
extends kpb {
    private static final SFPoint apro = new SFPoint(16, 16);
    private static final SFSize aprp = new SFSize(64, 28);
    private static final SFSize aprq = new SFSize(10, 10);
    final ndk aprr;
    final ldj aprs;
    private final lfp aprt;
    private final lfp apru;
    private final List aprv = new ArrayList();
    private final ndn aprw = new idf(this);
    private final ndk aprx = new idg(this);
    private final ndk apry = new idh(this);
    private final ndk aprz = new idi(this);
    private final ndk apsa = new idj(this);
    private boolean Initialized;

    public ide(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ndk ndk2) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axat);
        this.aprs = new ldj(sFGuiDarkfall, null, apro, SFSize.btwg, sFGuiDarkfall.axdc, this.aprv);
        this.aal(this.aprs);
        this.aprt = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, aprp, SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brds.fjh());
        this.aprt.pti().aaa(true, this.aprx);
        this.aal(this.aprt);
        this.apru = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, aprp, SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brdr.fjh());
        this.apru.pti().aaa(true, this.apry);
        this.aal(this.apru);
        this.aprr = ndk2;
        this.map();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.psm();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lyq() {
        super.lyq();
        jzy jzy2 = this.aprs.puo().otx();
        if (jzy2 != null) {
            idk idk2 = (idk)jzy2;
            if (this.axfv.paf()) {
                this.mxh().aogm.aaa(idk2.apsi);
            } else {
                this.mxh().aogm.aab(idk2.apsi);
            }
        }
    }

    @Override
    protected void lzv() {
        assert (this.Initialized);
        this.map();
        super.lzv();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mag();
    }

    private void map() {
        List list = this.lyt().mfz().aogm.ofw();
        this.aprv.clear();
        for (hkg hkg2 : list) {
            this.aprv.add(new idk(this.lyt(), hkg2));
        }
        if (this.Initialized) {
            this.aprs.puo().imx();
        }
        this.aprt.bga(this.aprs.puo().otx() == null);
        this.mag();
    }

    private void mag() {
        SFSize sFSize = this.ovl();
        int n = Math.max(0, sFSize.H - ide.apro.X * 2 - ide.aprq.H - ide.aprp.H);
        int n2 = Math.max(0, sFSize.W - ide.apro.Y * 2);
        this.aprs.ahm(n2, n);
        int n3 = sFSize.W - ide.apro.X - ide.aprp.W;
        int n4 = sFSize.H - ide.apro.Y - ide.aprp.H;
        this.apru.ahl(n3, n4);
        this.aprt.ahl(n3 -= ide.aprp.W + ide.aprq.W, n4);
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall mxh() {
        return this.lyt().mfz();
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.aprw, 27, SFKeyModifier.SetOfNone);
        this.aprs.puo().otw().aaa(bl, this.aprz);
        this.mxh().aogm.ofs().aaa(bl, this.apsa);
    }
}

