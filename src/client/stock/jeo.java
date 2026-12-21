// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jeo
extends kay {
    private kvo atnf;
    private kvo atng;
    private kvo atnh;
    private kvo atni;
    private kvo atnj;
    private kvo atnk;
    private kvo atnl;
    private kvo atnm;
    private kvo atnn;
    private kyo atno;

    public jeo(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, String string2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.atnf = new kvo(this.axfv, null, new SFPoint(0, 0), new SFSize(24, 24), new nkh(24, 24, "gui/global_market/market_contentbox_tl.dds"));
        this.aal(this.atnf);
        this.atnh = new kvo(this.axfv, null, new SFPoint(sFSize.W - 24, 0), new SFSize(24, 24), new nkh(24, 24, "gui/global_market/market_contentbox_tr.dds"));
        this.aal(this.atnh);
        this.atnk = new kvo(this.axfv, null, new SFPoint(0, sFSize.H - 24), new SFSize(24, 24), new nkh(24, 24, "gui/global_market/market_contentbox_bl.dds"));
        this.aal(this.atnk);
        this.atnm = new kvo(this.axfv, null, new SFPoint(sFSize.W - 24, sFSize.H - 24), new SFSize(24, 24), new nkh(24, 24, "gui/global_market/market_contentbox_br.dds"));
        this.aal(this.atnm);
        if (sFSize.H > 48) {
            this.atni = new kvo(this.axfv, null, new SFPoint(0, 24), new SFSize(24, sFSize.H - 48), new nkh(24, 24, "gui/global_market/market_contentbox_left.dds"));
            this.aal(this.atni);
            this.atnj = new kvo(this.axfv, null, new SFPoint(sFSize.W - 24, 24), new SFSize(24, sFSize.H - 48), new nkh(24, 24, "gui/global_market/market_contentbox_right.dds"));
            this.aal(this.atnj);
        }
        if (sFSize.W > 48) {
            this.atng = new kvo(this.axfv, null, new SFPoint(24, 0), new SFSize(sFSize.W - 48, 24), new nkh(24, 24, "gui/global_market/market_contentbox_top.dds"));
            this.aal(this.atng);
            this.atnl = new kvo(this.axfv, null, new SFPoint(24, sFSize.H - 24), new SFSize(sFSize.W - 48, 24), new nkh(24, 24, "gui/global_market/market_contentbox_bottom.dds"));
            this.aal(this.atnl);
        }
        if (sFSize.W > 48 || sFSize.H > 48) {
            this.atnn = new kvo(this.axfv, null, new SFPoint(24, 24), new SFSize(sFSize.W - 48, sFSize.H - 48), new nkh(24, 24, "gui/global_market/market_contentbox_center.dds"));
            this.aal(this.atnn);
        }
        if (string2 != null) {
            this.atno = new kyo(sFGuiDarkfall, null, new SFPoint(sFSize.W / 2 - 100, 2), new SFSize(200, 26), sFGuiDarkfall.awvj, string2);
            this.aal(this.atno);
        }
    }

    @Override
    public void lzw() {
        super.lzw();
        int n = this.ovt() - 26;
        int n2 = this.ovu() - 48;
        this.atnh.ahl(n - this.atnh.ovt(), 0);
        this.atnm.ahl(n - this.atnm.ovt(), n2 - this.atnm.ovu());
        this.atnk.ahl(0, n2 - this.atnk.ovu());
        if (this.atnj != null) {
            this.atnj.ahl(n - this.atnj.ovt(), this.atnh.ovu());
            this.atnj.ahm(this.atnj.ovt(), n2 - this.atnh.ovu() - this.atnm.ovu());
        }
        if (this.atni != null) {
            this.atni.ahm(this.atni.ovt(), n2 - this.atnf.ovu() - this.atnk.ovu());
        }
        if (this.atng != null) {
            this.atng.ahm(n - this.atnf.ovt() - this.atnh.ovt(), this.atng.ovu());
        }
        if (this.atnl != null) {
            this.atnl.ahl(this.atnl.ovn(), n2 - this.atnk.ovu());
            this.atnl.ahm(n - this.atnk.ovt() - this.atnm.ovt(), this.atnl.ovu());
        }
        if (this.atnn != null) {
            this.atnn.ahm(n - this.atnf.ovt() - this.atnh.ovt(), n2 - this.atnh.ovu() - this.atnm.ovu());
        }
        if (this.atno != null) {
            this.atno.ahl(this.ovt() / 2 - 100, 2);
        }
    }
}

