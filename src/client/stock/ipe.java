// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormatSymbols;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class ipe
extends iow {
    final nko arjm;
    nko arjn;
    public bab arjo;
    private String arjp;
    private double arjq = 0.0;
    private final String ctoe;
    private final nlg ctof;
    private final nlg ctog;
    boolean Initialized;
    private final SFComponentText ciid;
    private String ciie = "";
    private SFSize ctoh;
    double arjr;
    double arjs;
    private nkq arjt;
    private final ndk arju = new ipf(this);
    private final ndk arjv = new ipg(this);
    private final ndk arjw = new iph(this);

    protected ipe(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, bab bab2, int n) {
        this(sFGuiDarkfall, string, sFPoint, bab2, bab2.cjm(), null, null, null, n);
    }

    protected ipe(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, sft sft2, int n) {
        this(sFGuiDarkfall, string, sFPoint, sft2.cvhh, sft2.cvhe != null ? sft2.cvhe : new nkh(SFDarkfallConfig.bpym, ""), sft2.cvhd, sft2.cvhf, sft2.cvhg, n);
    }

    private ipe(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, bab bab2, nkh nkh2, String string2, nlg nlg2, nlg nlg3, int n) {
        super(sFGuiDarkfall, string, sFPoint, null, nkh2, new SFRectangle(SFPoint.ZERO, new SFSize(nkh2.btxx.W, nkh2.btxx.H + 5)), false, 0);
        SFSize sFSize;
        assert (bab2.cji() <= this.axfv.axkj.ryj());
        assert (bab2.cjl() >= this.axfv.axkj.ryj());
        this.arjo = bab2;
        this.ctoe = string2;
        this.ctof = nlg2;
        this.ctog = nlg3;
        this.ctoh = sFSize = iuv.fov(n);
        if (sFSize.W != SFDarkfallConfig.bpym.W) {
            float f = (float)sFSize.W / (float)nkh2.btxx.W;
            this.ahm(sFSize.W, sFSize.H + 5);
            this.arik.aaj(0, 0, Math.round((float)nkh2.btxx.W * f), Math.round((float)nkh2.btxx.H * f));
            this.arik.abi(f, f);
        }
        this.ciid = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, this.nfs().cipq, "");
        this.aal(this.ciid);
        this.arjm = new nko(this.axfv.axkj);
        this.arjn = new nko(this.axfv.axkj);
        this.arjp = DecimalFormatSymbols.getInstance().getInfinity();
    }

    public boolean yec() {
        return this.ctoe != null;
    }

    public String yed() {
        return this.ctoe;
    }

    @Override
    protected void mrg() {
        SFSize sFSize;
        super.mrg();
        SFSize sFSize2 = sFSize = this.ctoh != null ? this.ctoh : SFDarkfallConfig.bpym;
        if (sFSize.H != SFDarkfallConfig.bpym.H) {
            this.ahm(sFSize.W, this.ovu() - SFDarkfallConfig.bpym.H + sFSize.H);
        }
        int n = this.axfv.aaa(this.nfs().awzf.bapz, "00:00", false, this.ovt(), true);
        int n2 = sFSize.H + this.nfs().annr.amrk.H;
        this.arin.ahl(0, n2 - n);
        this.arin.ahm(this.ovt(), n);
        if (this.ciid != null) {
            this.ciid.ahl(0, 0);
            this.ciid.ahm(this.ovt(), 18);
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        double d = this.axfv.axkj.ryj();
        this.arjr = this.arjo.cji() + this.nfs().annr.amri - d;
        if (this.arjr >= 0.0) {
            this.arjm.aiu(this.arjr);
        }
        this.arjt = new nkq(this.axfv.axkk, false);
        double d2 = this.arjo.cjl() - (double)this.nfs().annr.amua - d;
        this.arjt.aiw(d2);
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        if (this.arjt.sla()) {
            this.arjt.slc();
        }
        this.arjt = null;
        if (this.arjm.skp()) {
            this.arjm.skq();
        }
        if (this.arjn.skp()) {
            this.arjn.skq();
        }
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void adl(List list) {
        if (this.yec()) {
            if (this.ctof != null) {
                list.add(new kdu(this.nfs().axbn, this.ctof.fjh()));
            }
            if (this.ctog != null) {
                list.add(new kdu(this.nfs().axbq, this.ctog.fjh()));
            }
        } else {
            list.add(new kdu(this.nfs().axbn, this.arjo.cjo().fjh()));
        }
        super.adl(list);
    }

    private void bal(boolean bl) {
        this.arjm.skr().aaa(bl, this.arju);
        this.arjn.skr().aaa(bl, this.arjv);
        this.arjt.slb().aaa(bl, this.arjw);
    }

    private String aaa(double d, boolean bl) {
        return rxj.aag(d, bl);
    }

    @Override
    protected nlg nfp() {
        return new nly(this.arjp);
    }

    public void vlf() {
        int n = this.arjo.cff();
        if (n != 7552 && n != 7664) {
            return;
        }
        int n2 = this.arjo.cjh();
        if (n2 <= 0 && n == 7552) {
            n2 = (int)this.nft().aofz.vls();
        }
        String string = String.valueOf(Math.max(0, n2));
        if (this.ciid != null && !string.equals(this.ciie)) {
            this.ciie = string;
            this.ciid.bdx(string);
        }
    }

    public void bcj(boolean bl) {
        double d;
        double d2;
        if (this.arjo.cjj() >= 0.0 && (d2 = this.axfv.axkj.ryj()) - this.arjq >= 0.1 && (d = this.arjo.cjl() - d2) >= 0.0) {
            this.arjp = this.aaa(d, bl);
            this.arjq = d2;
            this.arin.bdx(this.arjp);
        }
    }

    public void aag(bab bab2) {
        this.bal(false);
        if (this.arjt.sla()) {
            this.arjt.slc();
        }
        if (this.arjm.skp()) {
            this.arjm.skq();
        }
        if (this.arjn.skp()) {
            this.arjn.skq();
        }
        this.arjo = bab2;
        this.abf(new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f));
        this.arin.abw(new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f));
        this.arjn = new nko(this.axfv.axkj);
        double d = this.axfv.axkj.ryj();
        this.arjt = new nkq(this.axfv.axkk, false);
        double d2 = this.arjo.cjl() - (double)this.nfs().annr.amua - d;
        this.arjt.aiw(d2);
        this.bal(true);
    }
}

