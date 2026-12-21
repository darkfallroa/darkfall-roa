// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iml
extends kub {
    private static final SFSize aqyh = new SFSize(0, 14);
    private static final int aqyi = 450;
    static final kuw aqyj = new kuw(nfb.bqla);
    private static final kuw aqyk = new kuw(nfb.bqlb, true);
    private final ArrayList aqyl = new ArrayList();
    private final SFGUID aqym;
    private final kuh aqyn;
    private final SFControlButton aqyo;
    private final kvo aqyp;
    private final ndk aqyq = new imm(this);
    private final ndk aqyr = new imn(this);
    private final ndk aqys = new imo(this);
    private final ndk aqyt = new imp(this);
    private final ndk aqyu = new imq(this);
    private final ndk aqyv = new imr(this);
    private final ndk aqyw = new ims(this);
    boolean Initialized;
    kdw apbi;
    private final lev aqyx;
    private final Set ctnz = new HashSet();
    private final jam aqyy;
    private final nky aqyz = new nky();

    @Override
    public boolean cww(int n) {
        this.aqyx.ddz(n);
        return true;
    }

    public iml(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, new SFSize(1, 3), SFPoint.ZERO);
        assert (sFGUID != null);
        this.aqym = sFGUID;
        this.aac(SFDimension.HORIZONTAL, 0, 360);
        this.aac(SFDimension.VERTICAL, 0, 300);
        this.aac(SFDimension.VERTICAL, 1, sFGuiDarkfall.annr.amrg.btxx.H);
        Objects.requireNonNull(sFGuiDarkfall.annr);
        this.aac(SFDimension.VERTICAL, 2, 40);
        int n = iml.aqyh.W;
        int n2 = iml.aqyh.H;
        jat jat2 = new jat(sFGuiDarkfall.axch, 16, sFGuiDarkfall.awub, sFGuiDarkfall.awub, sFGuiDarkfall.awts, sFGuiDarkfall.awub, sFGuiDarkfall.awtk.awmm);
        this.aqyx = new lev(this.axfv, null, new SFPoint(n, n2), SFSize.btwg, sFGuiDarkfall.axad);
        n2 += this.aqyx.ovu();
        n2 += iml.aqyh.H;
        this.aqyy = new jam(this.ncz(), null, SFPoint.ZERO, SFSize.btwg, jat2, true, this.aqyz);
        this.aqyx.pvk().ouf().aaa(this.aqyy);
        this.aac(0, 0, this.aqyx);
        this.aar(this.aqyx);
        this.aqyp = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.annr.amrg);
        this.aac(1, 0, this.aqyp);
        this.aqyn = new kuh(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.axar);
        this.aac(2, 0, this.aqyn);
        this.aqyo = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(338, 4), new SFSize(120, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqmj.fjh());
        this.aqyo.pti().aaa(true, this.aqyq);
        this.aqyo.bga(true);
        this.aqyn.aal(this.aqyo);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
        this.mrg();
        this.nbn();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        if (this.apbi != null) {
            this.nbm();
        }
        this.bal(false);
        super.cne();
        this.aqyl.clear();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        super.lzw();
    }

    @Override
    public void lzu() {
        assert (this.Initialized);
        super.lzu();
    }

    hsf ncx() {
        hsa hsa2 = (hsa)this.aqyy.prk();
        if (hsa2 == null) {
            return null;
        }
        hsf hsf2 = this.aab(hsa2);
        if (hsf2 == null) {
            return null;
        }
        return hsf2;
    }

    void mrg() {
        int n = this.ovu() - iml.aqyh.H * 2 - this.aqyo.ovu();
        this.aqyx.ahm(this.ovt(), n);
        int n2 = this.aqyx.pvk().ouf().otl().W;
        if (n2 < 450) {
            n2 = 450;
        }
        this.aqyy.dav(n2);
    }

    private SFGuiDarkfall nbj() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall ncy() {
        return this.nbj().mfz();
    }

    void aai(hrv hrv2) {
        if (this.ncz().anvb.mdj().sse()) {
            nlg nlg2 = hrv2.mia();
            float f = hrv2.mid();
            nlv nlv2 = new nlv(f);
            this.apbi = this.ncz().aaa(nfb.brbd.aad(nlg2, nlv2).fjh(), null, new kuw[]{aqyj, aqyk}, nfb.bqll.fjh(), !this.ncz().anvb.mdj().sse(), (Object)new imt(hrv2), aqyj, aqyk, this.aqys);
        } else {
            this.aak(hrv2);
        }
        this.nbn();
    }

    void aak(hrv hrv2) {
        this.ncy().aofz.aam(this.aqym, hrv2.aobr, 1);
    }

    protected final SFGuiDarkfall ncz() {
        return (SFGuiDarkfall)this.axfv;
    }

    void mtx() {
        hsf hsf2 = this.ncx();
        this.aqyo.bga(hsf2 == null || !this.aam(hsf2));
    }

    private void nbm() {
        assert (this.Initialized);
        assert (this.apbi != null);
        this.axfv.aav(this.apbi);
        assert (this.apbi == null);
    }

    boolean aam(hrv hrv2) {
        float f = hrv2.mid();
        return this.ncy().aofz.bca(Float.toString(f));
    }

    void nbn() {
        this.aqyz.slr();
        this.ctnz.clear();
        Object object = this.ncy().aofx.okf().mmo();
        int n = nle.aaa((Collection)object, hsf.class).size();
        nhv.aav(5, this.getClass().getSimpleName(), "[TRAIN] vendor inventory holds " + object.size() + " item(s), " + n + " of them trainable skill(s)");
        for (object = hsa.aoee.mjs(); object != null; object = ((hsa)object).mjt()) {
            this.aab(null, (hsa)object);
        }
        for (object = hsa.aoef.mjs(); object != null; object = ((hsa)object).mjt()) {
            this.aab(null, (hsa)object);
        }
        nhv.aav(5, this.getClass().getSimpleName(), "[TRAIN] the tree kept " + this.aqyz.sls() + " node(s) after filtering");
        this.aqyz.aaa((Object)null, hsa.aoed, true);
        this.aqyy.nrk().pwj();
    }

    private int aab(hsa hsa2, hsa hsa3) {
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
        if (!dho.ael(SFClientStateInfo.kaj().axs(), hsa3.Type)) {
            return 0;
        }
        int n = this.aad(hsa2, hsa3);
        for (hsa hsa4 = (hsa)hsa3.miv(); hsa4 != null; hsa4 = (hsa)hsa4.miw()) {
            n += this.aac(hsa2, hsa4);
        }
        return n;
    }

    private int aad(hsa hsa2, hsa hsa3) {
        boolean bl;
        boolean bl2 = hsa3.mjr();
        boolean bl3 = this.aab(hsa3) != null;
        boolean bl4 = bl = this.ncy().aofz.aag(hsa3) != null;
        if (bl2 && bl3 && !bl && this.ctnz.add(hsa3)) {
            this.aqyz.aaa((Object)hsa3, (Object)null, (Object)null);
            return 1;
        }
        if (bl3) {
            nhv.aav(5, this.getClass().getSimpleName(), "[TRAIN] dropped " + hsa3.mip() + " - " + (!bl2 ? "not ShowInGui in the skill tree" : (bl ? "the character already has this skill" : "unknown")));
        }
        return 0;
    }

    private final hsf aab(hsa hsa2) {
        Collection collection = this.ncy().aofx.okf().mmo();
        Collection collection2 = nle.aaa(collection, hsf.class);
        for (hsf hsf2 : collection2) {
            if (!hsf2.aobs.aac(hsa2)) continue;
            return hsf2;
        }
        return null;
    }

    private void bal(boolean bl) {
        this.ncy().aofz.aumq.mma().aaa(bl, this.aqyt);
        this.aqyy.ouz().aaa(bl, this.aqyw);
        this.aqyy.prj().aaa(bl, this.aqyr);
        this.aqyy.bavg.pbq().aaa(bl, this.aqyu);
        this.aqyx.pvk().ouf().otk().aaa(bl, this.aqyv);
    }
}

