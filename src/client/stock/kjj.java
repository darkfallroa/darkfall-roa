// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kjj
extends kay {
    private final SFGuiDarkfall aysm;
    private kvo ayrl;
    private final SFSize aysn = new SFSize(64, 64);
    private int ajie = -1;
    private int ajjs = 0;
    private int ayso = 0;
    private kvo aloe;
    private SFComponentText asio;
    private SFComponentText aysp;
    private kgb cena;
    private SFColorRGBA ayrp = sjj.cwcx;

    public kjj(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.aysm = sFGuiDarkfall;
        this.aae(sFSize);
        this.uwm();
    }

    private void uwm() {
        int n = 30;
        this.cena = new kgb(this.aysm, "Quest search box", new SFPoint(12, (this.ovu() - n) / 2), new SFSize(220, n), 48);
        this.cena.aaj(nfb.cevb);
        this.aal(this.cena);
    }

    public ndi psp() {
        return this.cena.pen();
    }

    public String uwn() {
        return this.cena.getText();
    }

    private void aae(SFSize sFSize) {
        this.aloe = new kvo((kbr)this.aysm, "background sprite", SFPoint.ZERO, sFSize, this.aysm.annr.awhl);
        this.aal(this.aloe);
        this.aloe.abw(this.ayrp);
    }

    public void aaw(int n, int n2, int n3) {
        if (n == this.ajie) {
            return;
        }
        String string = kjc.pgr().dfk(n);
        this.phi();
        this.dfp(n);
        this.setTitle(string);
        this.ahz(n2, n3);
        this.phf();
    }

    private void phf() {
        int n = this.ovt();
        int n2 = this.asio.pqk();
        int n3 = this.ayrl.ovt();
        int n4 = n3 + n2;
        int n5 = n / 2 - n4 / 2;
        this.ayrl.ddu(n5);
        int n6 = this.ovu() / 2 - this.asio.ovu();
        int n7 = this.ayrl.ovn() + this.ayrl.ovt() + 4;
        this.asio.ahl(n7, n6);
        this.aysp.ddw(this.asio.ovt());
        this.aysp.abk(this.asio.ovm().newAdded(0, this.asio.ovu()));
    }

    private void setTitle(String string) {
        if (this.asio == null) {
            this.phg();
        }
        this.asio.bdx(string);
        this.asio.ddw(this.asio.pqk());
    }

    private void phg() {
        kwy kwy2 = kjc.pgr().ayqu;
        int n = Math.round(kwy2.bapz.axkb * 2);
        SFSize sFSize = new SFSize(200, n);
        this.asio = new SFComponentText(this.aysm, null, SFPoint.ZERO, sFSize, kwy2, "");
        this.aal(this.asio);
    }

    private void ahz(int n, int n2) {
        if (this.aysp == null) {
            this.phh();
        }
        this.aysp.bdx(String.format("%d/%d", n, n2));
    }

    private void phh() {
        kwy kwy2 = kjc.pgr().ayqu;
        int n = (int)Math.round((double)kwy2.bapz.axkb * 1.6);
        SFSize sFSize = new SFSize(200, n);
        this.aysp = new SFComponentText(this.aysm, null, SFPoint.ZERO, sFSize, kwy2, "");
        this.aal(this.aysp);
    }

    private void phi() {
        if (this.ayrl == null) {
            return;
        }
        this.ayrl.ous();
        this.ayrl = null;
    }

    private void dfp(int n) {
        SFSize sFSize = new SFSize(this.aysn);
        SFPoint sFPoint = SFPoint.ZERO;
        this.ayrl = kjc.pgr().aaa(n, this.axfv, sFPoint, sFSize);
        this.aal(this.ayrl);
    }
}

