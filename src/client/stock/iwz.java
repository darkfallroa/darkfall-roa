// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iwz
extends koq {
    private static final boolean asnb = false;
    private static final SFSize asnc = new SFSize(4, 4);
    private static final SFSize asnd = new SFSize(64, 28);
    private static final int asne = 450;
    private final ixj asnf;
    private final hsa asng;
    private final nky asnh = new nky();
    private final lev asni;
    private final jam asnj;
    private final lfp asnk;
    private final lfp asnl;
    private final lfp asnm;
    private final lfp asnn;
    private final ndk asno = new ixa(this);
    private final ndk asnp = new ixb(this);
    private final ndk asnq = new ixc(this);
    private final ndk asnr = new ixd(this);
    private final ndn asns = new ixe(this);
    private final ndk asnt = new ixf(this);
    private final ndk asnu = new ixg(this);
    private final ndk asnv = new ixh(this);
    private final ndk asnw = new ixi(this);
    private boolean Initialized;

    public iwz(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ixj ixj2, hsa hsa2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, ixj2.asoh, false, false, false, false, null, null);
        assert (hsa2 != null);
        this.asnf = ixj2;
        this.asng = hsa2;
        int n = iwz.asnc.W;
        int n2 = iwz.asnc.H;
        this.asnn = null;
        this.asnm = null;
        this.asnl = null;
        this.asnk = null;
        this.asni = new lev(this.axfv, null, new SFPoint(n, n2), SFSize.btwg, this.asnf.asoi);
        this.aal(this.asni);
        n2 += this.asni.ovu();
        n2 += iwz.asnc.H;
        this.asnj = new jam(this.non(), null, SFPoint.ZERO, SFSize.btwg, this.asnf.asoj, false, this.asnh);
        this.asni.pvk().ouf().aaa(this.asnj);
        this.noo().aofz.ocq();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.mrg();
        this.nbn();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.mrg();
    }

    @Override
    protected void lzv() {
        super.lzv();
        this.asnj.psm();
    }

    @Override
    protected boolean mbs() {
        return false;
    }

    @Override
    public void lzu() {
        hsa hsa2 = (hsa)this.asnj.prl();
        if (hsa2 == null) {
            return;
        }
        if (SFGamelogicInfo.sbz().adz(hsa2.Type, SFSkillConstants.wdl)) {
            Object object;
            boolean bl = false;
            ngx ngx2 = SFGamelogicInfo.sbz().dxj(hsa2.Type);
            if (ngx2 instanceof njq) {
                object = (njq)ngx2;
                bl = ((njq)object).ftt();
            }
            if (bl) {
                object = new kbc(this.axfv, "test tooltip", this.ovk(), new SFSize(256, 145), ((SFGuiDarkfall)this.axfv).anrl, hsa2.fja(), hsa2);
                this.axfv.aaa(hsa2.fja(), (SFComponent)object);
                return;
            }
        }
        super.lzu();
    }

    void mrg() {
        int n = this.ovu() - iwz.asnc.H * 2;
        this.asni.ahm(this.ovt() - iwz.asnc.W * 2, n);
        int n2 = this.asni.pvk().ouf().otl().W;
        if (n2 < 460) {
            n2 = 460;
        }
        this.asnj.dav(n2);
    }

    protected final SFGuiDarkfall non() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall noo() {
        return this.non().mfz();
    }

    void nbn() {
        this.asnh.slr();
        for (hsa hsa2 = this.asng.mjs(); hsa2 != null; hsa2 = hsa2.mjt()) {
            this.aab(null, hsa2);
        }
        this.asnh.aaa((Object)null, hsa.aoed, true);
        this.asnj.atah.pwj();
    }

    private int aab(hsa hsa2, hsa hsa3) {
        this.asnh.aaa((Object)hsa3, (Object)hsa2, null);
        int n = 0;
        if (hsa3.miv() != null) {
            hsa hsa4;
            for (hsa4 = hsa3.mjs(); hsa4 != null; hsa4 = hsa4.mjt()) {
                n += this.aab(hsa3, hsa4);
            }
            for (hsa4 = (hsa)hsa3.miv(); hsa4 != null; hsa4 = (hsa)hsa4.miw()) {
                n += this.aac(hsa3, hsa4);
            }
        } else {
            for (hsa hsa5 = (hsa)hsa3.miv(); hsa5 != null; hsa5 = (hsa)hsa5.miw()) {
                n += this.aac(hsa3, hsa5);
            }
        }
        return n;
    }

    private int aac(hsa hsa2, hsa hsa3) {
        if (hsa3.mju()) {
            return 0;
        }
        int n = this.aad(hsa2, hsa3);
        for (hsa hsa4 = (hsa)hsa3.miv(); hsa4 != null; hsa4 = (hsa)hsa4.miw()) {
            n += this.aac(hsa2, hsa4);
        }
        return n;
    }

    private int aad(hsa hsa2, hsa hsa3) {
        if (hsa3.mjr() && dho.aem(SFClientStateInfo.kaj().axs(), hsa3.Type) && dho.ael(SFClientStateInfo.kaj().axs(), hsa3.Type)) {
            this.asnh.aaa((Object)hsa3, (Object)hsa2, null);
            return 1;
        }
        return 0;
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.asns, 27, SFKeyModifier.SetOfNone);
        this.asnj.ouz().aaa(bl, this.asnt);
        this.asni.pvk().ouf().otk().aaa(bl, this.asnu);
        this.noo().aofz.aumq.mma().aaa(bl, this.asnv);
        this.noo().aofz.odz().aaa(bl, this.asnw);
    }
}

