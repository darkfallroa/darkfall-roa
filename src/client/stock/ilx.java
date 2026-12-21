// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ilx
extends kub {
    private static final SFSize aqwe = new SFSize(0, 4);
    private static final int aqwf = 450;
    private final ndk aqwg = new ily(this);
    private final ndk aqwh = new ilz(this);
    imj aqwi;
    private static final kuw aqwj = new kuw(nfb.bqla);
    private static final kuw aqwk = new kuw(nfb.bqlb, true);
    private static final kuw aqwl = new kuw(nfb.bqlc);
    private final int aqwm = 34;
    private final int aqwn = this.nct();
    final SFGUID aqwo;
    private final ndk aqwp = new ima(this);
    private final ndk aqwq = new imb(this);
    private final ndk aqwr = new imc(this);
    private final ndk aqws = new imd(this);
    private final ndk aqwt = new ime(this);
    private final ndk aqwu = new imf(this);
    boolean Initialized;
    kdw apbi;
    private SFComponentText aqnh;
    private SFComponentText aqni;
    private SFComponentText aqwv;
    private SFComponentText aqww;
    private final nky aqwx = new nky();
    private final jau aqwy;
    private final lev aqwz;
    private final kuh aqxa;
    private kvo aqxb;
    private kvo aqxc;
    private kvo aqxd;
    private SFComponentText aqxe;
    private SFComponentText aqxf;
    private SFComponentText aqxg;
    private iqg aqxh;
    lfp aqvg;
    private hsa aqxi;

    @Override
    public boolean cww(int n) {
        this.aqwz.ddz(n);
        return true;
    }

    void bay(String string) {
        this.ncw().aaa(string, null, new kuw[]{aqwl}, null, aqwl, aqwl, this.aqwg);
    }

    void aaa(hsf hsf2) {
        if (hsf2 == null) {
            this.aqxc.aag(nkh.btxu);
            this.aqxd.aag(nkh.btxu);
            this.aqxe.bdx("");
            this.aqxf.bdx("");
            this.aqxg.bdx("");
            if (this.aqxh != null) {
                this.aqxh.ous();
                this.aqxh = null;
            }
            if (this.aqwi != null) {
                this.aqwi.ous();
                this.aqwi = null;
            }
            return;
        }
        if (this.aqwi != null) {
            this.aqwi.ous();
            this.aqwi = null;
        }
        hsa hsa2 = hsf2.mkk();
        SFSkillExtension sFSkillExtension = dho.byo(hsa2.Type);
        if (sFSkillExtension == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "fillInSkillDetails() : SkillExtensionAllowed is null.");
            this.aaa((hsf)null);
            return;
        }
        nkh nkh2 = this.ncw().awtk.awmj;
        this.aqxc.aag(nkh2);
        this.aqxe.bdx(hsa2.miq().fjh());
        this.aqxf.bdx(hsa2.mir().fjh());
        float f = hsf2.mkp();
        nlg nlg2 = f == 0.0f ? nly.bube : new nme(f);
        this.aqxg.bdx(nlg2.fjh());
        if (this.aqxh != null) {
            this.aqxh.ous();
        }
        this.aqxh = new iqg(this.ncw(), null, new SFPoint(44, this.nct() + 13), hsa2, hsf2, true, true);
        this.aal(this.aqxh);
        int n = 24;
        int n2 = this.ovu() - 225;
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new lbb(nkh.btxu, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.aqwi = new imj(this, this.axfv, "skill extensions", new SFPoint(n, n2), new SFSize(450, 190), (lbb)sFSkillExtension$ExtensionTypeArray, sFSkillExtension.xqw);
        this.aal(this.aqwi);
        Map map2 = this.ncv().aofz.oet();
        SFSkillExtension sFSkillExtension2 = null;
        if (map2 == null) {
            this.ncv().aofz.ocq();
        } else {
            sFSkillExtension2 = (SFSkillExtension)map2.get(hsa2.Type);
        }
        if (sFSkillExtension2 != null) {
            sFSkillExtension$ExtensionTypeArray = sFSkillExtension2.xqw;
            if (sFSkillExtension$ExtensionTypeArray.length == 1) {
                nkh nkh3 = this.aal(sFSkillExtension$ExtensionTypeArray[0]);
                this.aqxd.aag(nkh3);
            } else {
                nhv.aav(5, this.getClass().getSimpleName(), "fillInSkillDetails() : Nr of skillextensions [" + sFSkillExtension$ExtensionTypeArray.length + "] is invalid:  " + String.valueOf(sFSkillExtension2));
                this.aqxd.aag(nkh.btxu);
                assert (false);
            }
        } else {
            this.aqxd.aag(nkh.btxu);
        }
    }

    public ilx(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID, hsa hsa2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, new SFSize(1, 3), SFPoint.ZERO);
        this.aqxi = hsa2;
        this.aac(SFDimension.HORIZONTAL, 0, 360);
        this.aac(SFDimension.VERTICAL, 0, 300);
        this.aac(SFDimension.VERTICAL, 1, sFGuiDarkfall.annr.amrg.btxx.H);
        Objects.requireNonNull(sFGuiDarkfall.annr);
        this.aac(SFDimension.VERTICAL, 2, 40);
        assert (sFGUID != null);
        this.aqwo = sFGUID;
        this.aqxa = new kuh(sFGuiDarkfall, "background", SFPoint.ZERO, new SFSize(this.ovt(), this.ovu()), sFGuiDarkfall.axar);
        this.aal(this.aqxa);
        this.aqwv = new SFComponentText(this.axfv, null, new SFPoint(14, 0), new SFSize(250, 20), sFGuiDarkfall.awvu, "Choose Spell to upgrade");
        this.aal(this.aqwv);
        this.aqww = new SFComponentText(this.axfv, null, new SFPoint(14, this.ovu() - 100), new SFSize(340, 20), sFGuiDarkfall.awvu, "Choose upgrade to apply to selected spell");
        this.aal(this.aqww);
        Object object = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, 20), new SFSize(this.ovt(), 4), sFGuiDarkfall.annr.amrg);
        this.aal((SFComponent)object);
        this.aqwz = new lev((kbr)sFGuiDarkfall, null, new SFPoint(0, 30), SFSize.btwg, sFGuiDarkfall.axad);
        this.aac(0, 0, this.aqwz);
        this.aqwy = new jau(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, this.aqwx, sFGuiDarkfall.annr.amqy);
        this.aqwz.pvk().ouf().aaa(this.aqwy);
        object = this.ncw().anot;
        int n = 34;
        int n2 = this.nct();
        this.aqxc = new kvo(this.axfv, null, new SFPoint(n, n2), new SFSize(406, 64), nkh.btxu);
        this.aal(this.aqxc);
        this.aqxe = new SFComponentText(this.axfv, null, new SFPoint(n + 56, n2 + 8), new SFSize(180, 20), ((ixj)object).asoj.atbl, "");
        this.aal(this.aqxe);
        this.aqxf = new SFComponentText(this.axfv, null, new SFPoint(n + 56, n2 + 22), new SFSize(300, 60), ((ixj)object).asoj.atbm, "");
        this.aal(this.aqxf);
        this.aqxg = new SFComponentText(this.axfv, null, new SFPoint(n + 306, n2 + 8), new SFSize(56, 20), ((ixj)object).asoj.atbn, "");
        this.aal(this.aqxg);
        this.aqxd = new kvo(this.axfv, null, new SFPoint(n + 366, n2 + 8), new SFSize(24, 24), nkh.btxu);
        this.aal(this.aqxd);
        this.aqxb = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, this.nct() + 66), new SFSize(this.ovt(), 4), sFGuiDarkfall.annr.amrg);
        this.aal(this.aqxb);
        object = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.annr.amrg);
        this.aac(1, 0, (SFComponent)object);
        object = new kuh(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.axar);
        this.aac(2, 0, (SFComponent)object);
        this.aqvg = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(338, 4), new SFSize(128, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Upgrade Spell");
        this.aqvg.pti().aaa(true, this.aqwu);
        this.aqvg.bga(true);
        ((kay)object).aal(this.aqvg);
        this.aqnh = new SFComponentText(this.axfv, null, new SFPoint(10, 10), new SFSize(148, 32), sFGuiDarkfall.awub, nfb.bqmz.fjh());
        ((kay)object).aal(this.aqnh);
        this.aqni = new SFComponentText(this.axfv, null, new SFPoint(140, 2), new SFSize(66, 32), sFGuiDarkfall.awwc, nfb.brbv.aad(new nls(this.yds())).fjh());
        ((kay)object).aal(this.aqni);
    }

    int yds() {
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType;
        hsf hsf2 = this.ncu();
        if (hsf2 == null) {
            return 250;
        }
        SFSkillExtension sFSkillExtension = dho.byo(hsf2.mkk().Type);
        if (sFSkillExtension == null || sFSkillExtension.xqw == null || sFSkillExtension.xqw.length == 0) {
            return 250;
        }
        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType2 = sFSkillExtension$ExtensionType = this.aqwi != null ? this.aqwi.aqyb : null;
        if (sFSkillExtension$ExtensionType == null) {
            sFSkillExtension$ExtensionType = sFSkillExtension.xqw[0];
        }
        return sFSkillExtension.aao(sFSkillExtension$ExtensionType);
    }

    void ydt() {
        if (this.aqni == null) {
            return;
        }
        this.aqni.bdx(nfb.brbv.aad(new nls(this.yds())).fjh());
    }

    private float ydu() {
        hsf hsf2 = this.ncu();
        if (hsf2 == null) {
            return 1.1f;
        }
        return SFSkillExtension.aai(hsf2.mkk().Type, SFSkillExtension$ExtensionType.EXTRA_DAMAGE);
    }

    String aak(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        switch (sFSkillExtension$ExtensionType) {
            case ALLOW_JUMPING: {
                return nfb.brbn.fjh();
            }
            case EXTRA_DAMAGE: {
                int n = Math.round((this.ydu() - 1.0f) * 100.0f);
                nls nls2 = new nls(n);
                return nfb.brbo.aad(nls2).fjh();
            }
            case FASTER_MISSILE: {
                int n = Math.round(39.999996f);
                nls nls3 = new nls(n);
                return nfb.brbp.aad(nls3).fjh();
            }
            case LONGER_MAX_TRAVEL: {
                int n = Math.round(100.0f);
                nls nls4 = new nls(n);
                return nfb.brbq.aad(nls4).fjh();
            }
            case ALLOW_FIRING_UNDER_WATER: 
            case CONSUME_LESS_STAMINA: 
            case DESTROYER: 
            case DOUBLE_JUMP: 
            case GUARDSMAN: 
            case INDESTRUCTIBLE: 
            case MAGE_HUNTER: 
            case MAGE_KILLER: 
            case MANA_SHIELD: 
            case MASTER_SCOUT: 
            case SIDE_STEP: 
            case UNFAZED: {
                return "BAD EXTENSION: " + String.valueOf((Object)sFSkillExtension$ExtensionType);
            }
        }
        assert (false);
        return "BAD EXTENSION: " + String.valueOf((Object)sFSkillExtension$ExtensionType);
    }

    nkh aal(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        switch (sFSkillExtension$ExtensionType) {
            case ALLOW_JUMPING: {
                return this.nbj().annr.awmn;
            }
            case EXTRA_DAMAGE: {
                return this.nbj().annr.awmo;
            }
            case FASTER_MISSILE: {
                return this.nbj().annr.awmp;
            }
            case LONGER_MAX_TRAVEL: {
                return this.nbj().annr.awmq;
            }
            case ALLOW_FIRING_UNDER_WATER: 
            case CONSUME_LESS_STAMINA: 
            case DESTROYER: 
            case DOUBLE_JUMP: 
            case GUARDSMAN: 
            case INDESTRUCTIBLE: 
            case MAGE_HUNTER: 
            case MAGE_KILLER: 
            case MANA_SHIELD: 
            case MASTER_SCOUT: 
            case SIDE_STEP: 
            case UNFAZED: {
                return nkh.btxu;
            }
        }
        assert (false);
        return nkh.btxu;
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
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        super.lzw();
    }

    @Override
    public void lzu() {
        assert (this.Initialized);
        hsa hsa2 = (hsa)this.aqwy.prk();
        if (hsa2 == null) {
            super.lzu();
            return;
        }
        if (this.aqxh != null && this.aqxh.ovz() && SFGamelogicInfo.sbz().adz(hsa2.Type, SFSkillConstants.wdl) && this.aqwx.aca(hsa2)) {
            kbc kbc2 = new kbc(this.axfv, "test tooltip", this.ovk(), new SFSize(256, 145), ((SFGuiDarkfall)this.axfv).anrl, hsa2.fja(), hsa2);
            this.axfv.aaa(hsa2.fja(), (SFComponent)kbc2);
            return;
        }
        super.lzu();
    }

    private int nct() {
        return this.ovu() - 320;
    }

    private void aal(hrv hrv2) {
        if (hrv2 != null) {
            LinkedList linkedList = new LinkedList();
            this.nbj().aaa(hrv2, hrv2.aobs, linkedList);
            this.axfv.aaa(hrv2.aobs.fja(), linkedList);
            return;
        }
    }

    hsf ncu() {
        hsa hsa2 = (hsa)this.aqwy.prk();
        if (hsa2 == null) {
            return null;
        }
        if (!this.aqwx.aca(hsa2)) {
            return null;
        }
        hsf hsf2 = this.ncv().aofz.aag(hsa2);
        if (hsf2 == null) {
            return null;
        }
        return hsf2;
    }

    void mrg() {
        int n = this.ovu();
        int n2 = n - 360;
        int n3 = this.nct();
        this.aqwz.ahm(this.ovt(), n2);
        this.aqwz.ddv(30);
        this.aqxc.ddv(n3);
        this.aqxe.ddv(n3 + 8);
        this.aqxf.ddv(n3 + 22);
        this.aqxg.ddv(n3 + 8);
        this.aqxd.ddv(n3 + 8);
        this.aqxa.ddx(n);
        this.aqww.ddv(n - 250);
        if (this.aqwi != null) {
            this.aqwi.ddv(n - 225);
        }
        if (this.aqxh != null) {
            this.aqxh.ddv(n3 + 13);
        }
        this.aqxb.ddv(n3 + 66);
        int n4 = 200;
        if (n4 < 450) {
            n4 = 450;
        }
    }

    SFGuiDarkfall nbj() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall ncv() {
        return this.nbj().mfz();
    }

    protected final SFGuiDarkfall ncw() {
        return (SFGuiDarkfall)this.axfv;
    }

    private void nbm() {
        assert (this.Initialized);
        assert (this.apbi != null);
        this.axfv.aav(this.apbi);
        assert (this.apbi == null);
    }

    private void nbn() {
        this.aqwx.slr();
        for (hsa hsa2 = this.aqxi.mjs(); hsa2 != null; hsa2 = hsa2.mjt()) {
            this.aab(null, hsa2);
        }
        this.aqwx.aaa((Object)null, hsa.aoed, true);
        this.aqwy.nrn();
    }

    private int aab(hsa hsa2, hsa hsa3) {
        this.aqwx.aaa((Object)hsa3, (Object)hsa2, null);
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
        if (this.aqwx.acg(hsa3) == 0) {
            this.aqwx.acc(hsa3);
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
        hsf hsf2;
        if (hsa3.mjr() && (hsf2 = this.ncv().aofz.aag(hsa3)) != null && dho.byp(hsa3.Type)) {
            this.aqwx.aaa((Object)hsa3, (Object)hsa2, null);
            return 1;
        }
        return 0;
    }

    private void bal(boolean bl) {
        this.aqwy.ouz().aaa(bl, this.aqwq);
        this.aqwz.pvk().ouf().otk().aaa(bl, this.aqwr);
        this.aqwy.prj().aaa(bl, this.aqwh);
        this.aqwy.bavg.pbq().aaa(bl, this.aqwh);
        this.ncv().aofz.aumq.mma().aaa(bl, this.aqws);
        this.ncv().aofz.odz().aaa(bl, this.aqwt);
    }
}

