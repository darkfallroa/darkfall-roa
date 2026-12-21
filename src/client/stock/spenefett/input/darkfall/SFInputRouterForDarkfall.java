// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.darkfall;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.input.darkfall.SFInputRouterForDarkfall$AcquisitionMode;
import spenefett.input.darkfall.SFInputRouterForDarkfall$WindowState;
import spenefett.input.framework.action.SFModifierOfAction;
import spenefett.input.gamelogic.SFCameraManager$CameraControllerTypes;
import spenefett.input.spenefett.SFDeviceDirectInput;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

public class SFInputRouterForDarkfall
implements ndu {
    protected static final llk bdhy = llk.bdbh;
    private static final int[] bdhz = new int[]{59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 75, 76, 77, 79, 80, 81, 82, 87, 88, 100, 101, 102, 126, 141, 145, 146, 147, 149, 151, 153, 160, 161, 178, 183, 197, 219, 220, 221, 222, 223, 227, 229, 230, 231, 232, 233, 234, 235, 236, 237};
    public final njj bdia;
    public final lpe bdib;
    public final lmr bdic;
    public final llm bdid = new llm();
    public final lmo bdie;
    public final lmt bdif;
    private final llf bdig;
    public final Set bdih = new HashSet();
    private final ndk clvu = new llo(this);
    private final ndk bdii = new llu(this);
    private final ndk bdij = new llv(this);
    private final ndf bdik = new llw(this);
    private final ndf bdil = new llx(this);
    private final ndf bdim = new lly(this);
    private final ndf bdin = new llz(this);
    private final ndf bdio = new lma(this);
    private final lmh bdip = new lmb(this);
    private final lmh bdiq = new llp(this);
    private final lmh cxdr = new llq(this);
    private final lmh bdir = new llr(this);
    private final lmh ckwa = new lls(this);
    private final lmh bdis = new llt(this);
    public final lmh bdit = new rbo(this);
    private final ndk bdiu = new rdz(this);
    private boolean Initialized;
    public boolean bdiv = false;
    private boolean aidy;
    public boolean aidz;
    private boolean aiea;
    private boolean aidv;
    private SFInputRouterForDarkfall$WindowState aidw;
    private SFInputRouterForDarkfall$AcquisitionMode bdiw;
    private final Set bdix = EnumSet.noneOf(SFModifierOfAction.class);
    public boolean bdiy;
    private Collection bdiz;
    public String bdja;
    public long bdjb;
    private lmz cxds;

    private static boolean dkf(int n) {
        for (int n2 : bdhz) {
            if (n2 != n) continue;
            return true;
        }
        return false;
    }

    public SFInputRouterForDarkfall(nde nde2, lpe lpe2, njj njj2, lmo lmo2) {
        assert (njj2 != null);
        assert (lpe2 != null);
        this.bdia = njj2;
        this.bdib = lpe2;
        this.bdie = lmo2;
        lms lms2 = new lms(this.bdib.begj, lll.qfw());
        this.bdic = new lmr(lms2);
        this.bdif = new lmt(this.bdib.begj, this.bdic);
        this.bdif.bdlb.aaa(true, this.bdie.bdkl);
        this.bdig = new llf(nde2, this.bdia, this.bdie.bdkm);
        this.qgi();
        aku.bgw().aaa(this.bdia);
        this.qgq();
        SFClientStateInfo.kaj().aam(this.clvu);
        this.bat(true);
        this.bdia.btqb.aah(ftf.aaa(this.bdia.btqa, net.bpct, this.bdib.begj, this.bdic.qgz()));
        this.qgr();
        this.Initialized = true;
        this.aad(SFPersistentStore$Direction.INPUT);
        this.bdiv = true;
        this.pwz();
    }

    public final void qgg() {
        assert (this.Initialized);
        this.bat(false);
        this.aad(SFPersistentStore$Direction.OUTPUT);
        this.bdig.dispose();
        this.Initialized = false;
    }

    public final void aac(boolean bl, boolean bl2, boolean bl3) {
        if (bl != this.aidy || bl2 != this.aidz || bl3 != this.aiea) {
            this.aidy = bl;
            this.aidz = bl2;
            this.aiea = bl3;
            this.pwz();
        }
    }

    public final void bhv(boolean bl) {
        if (bl == this.aidv) {
            return;
        }
        this.aidv = bl;
        this.qgk();
    }

    public final void aaa(SFInputRouterForDarkfall$WindowState sFInputRouterForDarkfall$WindowState) {
        if (sFInputRouterForDarkfall$WindowState == this.aidw) {
            return;
        }
        this.aidw = sFInputRouterForDarkfall$WindowState;
        this.qgl();
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        assert (this.Initialized);
        boolean bl = false;
        bl |= sFPersistence.persist("Bindings", this.bdic);
        bl |= sFPersistence.persist("Options", this.bdid);
        if (sFPersistence.isReading()) {
            for (lmj lmj2 : nle.aaa(this.bdic.aaa((lmm)null), lmj.class)) {
                this.bdie.bdkm.aaa(true, lmj2, this.bdit);
            }
        }
        return bl;
    }

    public final void finalize() {
        assert (!this.Initialized);
    }

    private void aad(SFPersistentStore$Direction sFPersistentStore$Direction) {
        nie.aaa(this, sFPersistentStore$Direction, this.qgj(), "InputPersistence", SFDarkfallConfig.bpim);
    }

    public void qgh() {
        this.aad(SFPersistentStore$Direction.OUTPUT);
    }

    private void qgi() {
        for (lmj lmj2 : nle.aaa(this.bdic.aaa((lmm)null), lmj.class)) {
            this.bdie.bdkm.aaa(true, lmj2, this.bdit);
        }
    }

    private String qgj() {
        assert (this.Initialized);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("input_persistence.xml");
        return stringBuilder.toString();
    }

    private void pwz() {
        this.qgm();
    }

    private void qgk() {
        if (!this.aidv) {
            this.qgp();
            smt.yry();
        }
        this.qgm();
    }

    private void qgl() {
        this.qgm();
    }

    private void qgm() {
        SFInputRouterForDarkfall$AcquisitionMode sFInputRouterForDarkfall$AcquisitionMode = this.qgn();
        this.aaa(sFInputRouterForDarkfall$AcquisitionMode);
    }

    private void aaa(SFInputRouterForDarkfall$AcquisitionMode sFInputRouterForDarkfall$AcquisitionMode) {
        if (sFInputRouterForDarkfall$AcquisitionMode == this.bdiw) {
            return;
        }
        this.bdiw = sFInputRouterForDarkfall$AcquisitionMode;
        this.qgo();
    }

    private SFInputRouterForDarkfall$AcquisitionMode qgn() {
        if (!this.aidv) {
            return SFInputRouterForDarkfall$AcquisitionMode.WinMsgQueue;
        }
        if (this.aidw == SFInputRouterForDarkfall$WindowState.Minimized) {
            return SFInputRouterForDarkfall$AcquisitionMode.WinMsgQueue;
        }
        if (this.aidz) {
            return SFInputRouterForDarkfall$AcquisitionMode.DirectInput;
        }
        if (this.aidy) {
            return SFInputRouterForDarkfall$AcquisitionMode.WinMsgQueue;
        }
        if (this.aiea) {
            return SFInputRouterForDarkfall$AcquisitionMode.Mixed;
        }
        return SFInputRouterForDarkfall$AcquisitionMode.DirectInput;
    }

    private void qgo() {
        switch (this.bdiw.ordinal()) {
            case 0: {
                this.bdib.befy.qkf();
                for (SFDeviceDirectInput sFDeviceDirectInput : this.bdib.befu) {
                    sFDeviceDirectInput.qjy();
                }
                break;
            }
            case 3: {
                this.bdib.befy.qkf();
                for (SFDeviceDirectInput sFDeviceDirectInput : this.bdib.befu) {
                    boolean bl = true;
                    sFDeviceDirectInput.big(bl);
                }
                break;
            }
            case 2: {
                this.bdib.befy.bih(true);
                lor lor2 = this.bdib.befv;
                lor2.qjy();
                for (SFDeviceDirectInput sFDeviceDirectInput : this.bdib.befu) {
                    if (sFDeviceDirectInput == lor2) continue;
                    boolean bl = true;
                    sFDeviceDirectInput.big(bl);
                }
                break;
            }
            case 1: {
                this.bdib.befy.bih(true);
                for (SFDeviceDirectInput sFDeviceDirectInput : this.bdib.befu) {
                    sFDeviceDirectInput.qjy();
                }
                break;
            }
            default: {
                assert (false) : this.bdiw;
                break;
            }
        }
        this.bdif.qhe();
        this.qgp();
    }

    private void qgp() {
        EnumSet<SFModifierOfAction> enumSet = EnumSet.copyOf(this.bdix);
        this.bdix.clear();
        block10: for (SFModifierOfAction sFModifierOfAction : enumSet) {
            int n;
            int n2;
            switch (sFModifierOfAction) {
                case LeftCtrl: {
                    n2 = 162;
                    n = 29;
                    break;
                }
                case RightCtrl: {
                    n2 = 163;
                    n = 157;
                    break;
                }
                case LeftAlt: {
                    n2 = 164;
                    n = 56;
                    break;
                }
                case RightAlt: {
                    n2 = 165;
                    n = 184;
                    break;
                }
                case LeftShift: {
                    n2 = 160;
                    n = 42;
                    break;
                }
                case RightShift: {
                    n2 = 161;
                    n = 54;
                    break;
                }
                case LeftWin: {
                    n2 = 91;
                    n = 219;
                    break;
                }
                case RightWin: {
                    n2 = 92;
                    n = 220;
                    break;
                }
                default: {
                    assert (false);
                    continue block10;
                }
            }
            this.aac(n2, n, false, false);
            this.aaa(sFModifierOfAction, false);
        }
    }

    private SFCameraManager$CameraControllerTypes win() {
        return SFClientStateInfo.kaj().wid();
    }

    private double aku(double d) {
        if (!this.bdid.wik().sse()) {
            return d;
        }
        SFCameraManager$CameraControllerTypes sFCameraManager$CameraControllerTypes = this.win();
        if (sFCameraManager$CameraControllerTypes == SFCameraManager$CameraControllerTypes.THIRD_PERSON) {
            return this.bdid.wil().ssl();
        }
        if (sFCameraManager$CameraControllerTypes == SFCameraManager$CameraControllerTypes.FIRST_PERSON) {
            return this.bdid.wim().ssl();
        }
        return d;
    }

    public void qgq() {
        loc.cxfl = this.bdid.yqz().sse();
        if (this.bdib.befw != null) {
            this.bdib.befw.aac(this.bdid.qgb().sse(), this.bdid.qgc().ssl());
            double d = this.aku(this.bdid.qfy().ssl());
            double d2 = this.aku(this.bdid.qfz().ssl());
            if (this.bdib.befw.beeb != null) {
                this.bdib.befw.beeb.aic(d);
            }
            if (this.bdib.befw.beec != null) {
                this.bdib.befw.beec.bii(this.bdid.qga().sse());
                this.bdib.befw.beec.aic(d2);
            }
        }
        if (this.bdib.befx != null) {
            if (this.bdib.befx.bedn != null) {
                this.bdib.befx.bedn.aic(this.bdid.qgd().ssl());
            }
            if (this.bdib.befx.bedo != null) {
                this.bdib.befx.bedo.aic(this.bdid.qge().ssl());
            }
            if (this.bdib.befx.bedp != null) {
                this.bdib.befx.bedp.aic(this.bdid.qgf().ssl());
            }
        }
    }

    public boolean aad(lni lni2) {
        switch (lni2.bdtm) {
            case 513: {
                if (this.aidy) {
                    return false;
                }
                return this.aaa(this.bdib.befw.bedw, true);
            }
            case 515: {
                if (this.aidy) {
                    return false;
                }
                return this.aaa(this.bdib.befw.bedw, true);
            }
            case 514: {
                if (this.aidy) {
                    return false;
                }
                return this.aaa(this.bdib.befw.bedw, false);
            }
            case 516: {
                if (this.aidy && !this.aaa(this.bdib.befw.bedx)) {
                    return false;
                }
                return this.aaa(this.bdib.befw.bedx, true);
            }
            case 518: {
                if (this.aidy && !this.aaa(this.bdib.befw.bedx)) {
                    return false;
                }
                return this.aaa(this.bdib.befw.bedx, true);
            }
            case 517: {
                if (this.aidy && !this.aaa(this.bdib.befw.bedx)) {
                    return false;
                }
                return this.aaa(this.bdib.befw.bedx, false);
            }
            case 519: {
                if (this.aidy && !this.aaa(this.bdib.befw.bedy)) {
                    return false;
                }
                return this.aaa(this.bdib.befw.bedy, true);
            }
            case 520: {
                if (this.aidy && !this.aaa(this.bdib.befw.bedy)) {
                    return false;
                }
                return this.aaa(this.bdib.befw.bedy, false);
            }
            case 523: {
                return this.abt(lni2.bdtn, true);
            }
            case 524: {
                return this.abt(lni2.bdtn, false);
            }
            case 525: {
                return this.abt(lni2.bdtn, true);
            }
            case 256: 
            case 260: {
                boolean bl;
                int n = lni2.bdtn;
                boolean bl2 = (lni2.bdto & 0x1000000) != 0;
                int n2 = lni2.bdto & 0xFFFF;
                assert (nfe.dwt(n2));
                int n3 = (lni2.bdto & 0xFF0000) >> 16;
                boolean bl3 = bl = (lni2.bdto & 0x40000000) != 0;
                if (this.aab(n, n3, bl2, true)) {
                    return true;
                }
                if (this.aiea) {
                    return false;
                }
                return this.aaa(n3, bl2, true, bl);
            }
            case 257: 
            case 261: {
                int n = lni2.bdtn;
                boolean bl = (lni2.bdto & 0x1000000) != 0;
                int n4 = (lni2.bdto & 0xFF0000) >> 16;
                if (this.aab(n, n4, bl, false)) {
                    return true;
                }
                if (this.aiea) {
                    return false;
                }
                return this.aaa(n4, bl, false, false);
            }
            case 258: {
                assert (nfe.ahn(lni2));
                break;
            }
            case 522: {
                assert (nfe.ahn(lni2));
                break;
            }
        }
        return false;
    }

    private boolean abt(int n, boolean bl) {
        loz loz2;
        switch (n >> 16) {
            case 1: {
                loz2 = this.bdib.befw.bedz;
                break;
            }
            case 2: {
                loz2 = this.bdib.befw.beea;
                break;
            }
            default: {
                return false;
            }
        }
        return this.aaa(loz2, bl);
    }

    private boolean aab(int n, int n2, boolean bl, boolean bl2) {
        switch (n) {
            case 16: {
                if (!bl2) {
                    this.aab(160, 42, false, false);
                    this.aab(161, 54, false, false);
                    return true;
                }
                if (n2 == 54) {
                    return this.aab(161, 54, false, true);
                }
                return this.aab(160, 42, false, true);
            }
            case 17: {
                if (!bl2) {
                    this.aab(162, 29, false, false);
                    this.aab(163, 157, false, false);
                    return true;
                }
                if (bl) {
                    return this.aab(163, 157, false, true);
                }
                return this.aab(162, 29, false, true);
            }
            case 18: {
                if (!bl2) {
                    this.aab(164, 56, false, false);
                    this.aab(165, 184, false, false);
                    return true;
                }
                if (bl) {
                    return this.aab(165, 184, false, true);
                }
                return this.aab(164, 56, false, true);
            }
        }
        SFModifierOfAction sFModifierOfAction = SFModifierOfAction.fromVirtualKey(n);
        if (sFModifierOfAction == null) {
            return false;
        }
        if (bl2 != this.bdix.contains((Object)sFModifierOfAction)) {
            this.aaa(this.bdix, (Object)sFModifierOfAction, bl2);
            this.aaa(sFModifierOfAction, bl2);
            this.aac(n, n2, bl, bl2);
        }
        return true;
    }

    private void aac(int n, int n2, boolean bl, boolean bl2) {
        lni lni2 = new lni(bl2 ? 256 : 257, n, n2 << 16 | (bl ? 0x1000000 : 0), 0, 0);
        this.bdia.btqb.aah(fsy.aaa(this.bdia.btqa, net.bpct, lni2));
    }

    private boolean aaa(int n, boolean bl, boolean bl2, boolean bl3) {
        if (bl) {
            n += 128;
        }
        if (!this.dkg(n)) {
            return false;
        }
        lnb lnb2 = this.dkh(n);
        if (lnb2 == null) {
            return false;
        }
        if (bl3) {
            return true;
        }
        this.aaa(lnb2, bl2);
        return true;
    }

    private void aaa(Set set2, Object object, boolean bl) {
        if (bl) {
            set2.add(object);
        } else {
            set2.remove(object);
        }
    }

    private boolean aaa(lnb lnb2, boolean bl) {
        if (lnb2 == null) {
            return false;
        }
        this.bdif.bdla.aah(new lng(lnb2, bl));
        return true;
    }

    private boolean dkg(int n) {
        if (!this.aiea) {
            for (lmn lmn2 : this.bdiz) {
                if (!this.aaa(n, lmn2)) continue;
                return true;
            }
        }
        return SFInputRouterForDarkfall.dkf(n);
    }

    private boolean aaa(lnb lnb2) {
        for (lmn lmn2 : this.bdiz) {
            if (!((lnb)lmn2.bdkg).equals(lnb2)) continue;
            return true;
        }
        return false;
    }

    private boolean aaa(int n, lmn lmn2) {
        if (!(lmn2.bdkg instanceof lpa)) {
            return false;
        }
        lpa lpa2 = (lpa)lmn2.bdkg;
        if (n != lpa2.befd) {
            return false;
        }
        return this.bdix.containsAll(lmn2.bdkf);
    }

    private void aaa(SFModifierOfAction sFModifierOfAction, boolean bl) {
        lnb lnb2 = this.dkh(sFModifierOfAction.ScanCode);
        if (lnb2 == null) {
            return;
        }
        this.bdif.bdla.aah(new lng(lnb2, bl));
    }

    private lnb dkh(int n) {
        return (lnb)this.bdib.befv.beds.get(new Integer(n));
    }

    public void aad(now now2) {
        if (this.bdiy) {
            return;
        }
        for (SFGUID sFGUID : this.bdih) {
            this.bdia.btqb.aah(fsw.aaa(this.bdia.btqa, sFGUID, now2));
        }
    }

    public void qgr() {
        Object object2;
        ArrayList<lmn> arrayList = new ArrayList<lmn>();
        for (Object object2 : lll.bddy) {
            lmn lmn2 = this.bdic.aaj((lmi)object2);
            if (lmn2 == null) continue;
            arrayList.add(lmn2);
        }
        this.bdiz = arrayList;
        lmn lmn3 = this.bdic.aaj(lll.bdfa);
        Object object3 = object2 = lmn3 == null ? null : lmn3.bdkg;
        if (object2 != this.cxds) {
            smt.yry();
        }
        this.cxds = object2;
    }

    public void aaa(lmz lmz2, boolean bl) {
        if (lmz2 != null && lmz2 == this.cxds) {
            smt.cay(bl);
        }
    }

    public void aae(lni lni2) {
        if (this.cxds == null) {
            return;
        }
        los los2 = this.bdib.befw;
        switch (lni2.bdtm) {
            case 256: 
            case 257: 
            case 260: 
            case 261: {
                int n = (lni2.bdto & 0xFF0000) >> 16;
                if ((lni2.bdto & 0x1000000) != 0) {
                    n += 128;
                }
                boolean bl = lni2.bdtm == 256 || lni2.bdtm == 260;
                this.aaa((lmz)this.dkh(n), bl);
                break;
            }
            case 513: 
            case 514: 
            case 515: {
                if (los2 == null) break;
                this.aaa((lmz)los2.bedw, lni2.bdtm != 514);
                break;
            }
            case 516: 
            case 517: 
            case 518: {
                if (los2 == null) break;
                this.aaa((lmz)los2.bedx, lni2.bdtm != 517);
                break;
            }
            case 519: 
            case 520: 
            case 521: {
                if (los2 == null) break;
                this.aaa((lmz)los2.bedy, lni2.bdtm != 520);
                break;
            }
            case 523: 
            case 524: 
            case 525: {
                if (los2 == null) break;
                int n = lni2.bdtn >> 16;
                this.aaa((lmz)(n == 1 ? los2.bedz : (n == 2 ? los2.beea : null)), lni2.bdtm != 524);
                break;
            }
        }
    }

    public void qgs() {
        this.bdia.btqb.aah(ftb.aaj(this.bdia.btqa, net.bpct));
        this.qgp();
        this.bdif.qhe();
    }

    private void bat(boolean bl) {
        this.bdib.aab(bl, this.bdin);
        this.bdib.aac(bl, this.bdio);
        this.bdib.qkp().aaa(bl, this.bdiu);
        this.bdid.sqw().aaa(bl, this.bdii);
        this.bdic.sqw().aaa(bl, this.bdij);
        this.bdie.bdkm.aaa(bl, lll.bdeg, this.bdip);
        this.bdie.bdkm.aaa(bl, lll.bdeh, this.bdiq);
        this.bdie.bdkm.aaa(bl, lll.cxdb, this.cxdr);
        this.bdie.bdkm.aaa(bl, lll.bdei, this.bdir);
        this.bdie.bdkm.aaa(bl, lll.bdej, this.bdis);
        this.bdie.bdkm.aaa(bl, lll.ckvz, this.ckwa);
        this.bdia.btpz.aab(bl, fsv.class, this.bdik);
        this.bdia.btpz.aab(bl, fsu.class, this.bdil);
        this.bdia.btpz.aab(bl, fst.class, this.bdim);
    }
}

