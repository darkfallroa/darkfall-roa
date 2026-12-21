// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.spenefett;

import spenefett.gui.spenefett.SFApplicationWindow$WindowState;
import spenefett.input.darkfall.SFInputRouterForDarkfall$WindowState;
import spenefett.util.SFCursor;
import spenefett.util.SFCursor$TYPE;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFRectangle;
import spenefett.util.jni.SFJNStub;

public class SFApplicationWindow {
    protected static final hhq bbwr = hhq.akxy;
    private final nde bbws;
    private final njj bbwt;
    public final njj bbwu;
    public final SFRectangle bbwv = new SFRectangle();
    public final SFRectangle bbww = new SFRectangle();
    private final SFRectangle bbwx = new SFRectangle(0, 0, 800, 600);
    private final nfo bbwy = new nfo();
    private final nfo bbwz = new nfo();
    private final nfo bbxa = new nfo();
    public final nfo bbxb = new nfo();
    private final nfo bbxc = new nfo();
    private final ndk bbxd = new lgx(this);
    private final ndk bbxe = new lhc(this);
    private final ndf bbxf = new lhd(this);
    private final ndf bbxg = new lhe(this);
    private final ndf bbxh = new lhf(this);
    private final ndf bbxi = new lhg(this);
    private final ndf bbxj = new lhh(this);
    private final ndf bbxk = new lhi(this);
    private final ndf bbxl = new lhj(this);
    private final ndf bbxm = new lgy(this);
    private final ndf bbxn = new lgz(this);
    private final ndf bbxo = new lha(this);
    public SFGUID bbxp;
    private boolean aidv;
    public SFApplicationWindow$WindowState bbxq = SFApplicationWindow$WindowState.WINDOWED;
    private boolean aidy;
    private boolean aiea;
    private boolean aidz;
    private boolean bbxr;
    private boolean bbxs;
    public boolean bbxt;
    private SFCursor axlx;
    public int bbxu;
    public boolean bbxv = false;
    public int bbxw;
    private boolean bbxx;
    protected static SFApplicationWindow bbxy;

    public SFApplicationWindow(nde nde2, njj njj2, njj njj3) {
        bbxy = this;
        this.bbws = nde2;
        this.bbwt = njj2;
        this.bbwu = njj3;
        this.bbwu.btpz.aab(true, nuv.class, this.bbxf);
        this.bbwu.btpz.aab(true, nux.class, this.bbxg);
        this.bbwu.btpz.aac(true, nuq.class, this.bbxh);
        this.bbwu.btpz.aac(true, nuz.class, this.bbxh);
        this.bbwu.btpz.aab(true, nuo.class, this.bbxi);
        this.bbwu.btpz.aab(true, nup.class, this.bbxj);
        this.bbwu.btpz.aab(true, nur.class, this.bbxk);
        this.bbwu.btpz.aab(true, nus.class, this.bbxl);
        this.bbwu.btpz.aab(true, nuu.class, this.bbxm);
        this.bbwu.btpz.aab(true, nuw.class, this.bbxn);
        this.bbwu.btpz.aab(true, nuy.class, this.bbxo);
        nui nui2 = num.aar(this.bbwu.btqa);
        ((num)nui2).bll(SFGUID.DUMMY_GUID);
        ((num)nui2).dla(0);
        ((num)nui2).dkz(127);
        this.bbwu.btqb.aah(nui2);
        nui2 = nuh.aaq(this.bbwu.btqa);
        ((nuh)nui2).ebl(255);
        this.bbwu.btqb.aah(nui2);
        this.ahp(true);
        this.pwz();
    }

    public final void pwn() {
        this.ahp(false);
        assert (this.bbwy.saz());
        assert (this.bbwz.saz());
        assert (this.bbxa.saz());
        assert (this.bbxb.saz());
        assert (this.bbxc.saz());
    }

    public static void pwo() {
        SFApplicationWindow.bbxy.bbxa.say();
    }

    public static ndi vzn() {
        return bbxy == null ? null : bbxy.pwv();
    }

    public final SFApplicationWindow$WindowState pwp() {
        return this.bbxq;
    }

    public final boolean pwq() {
        return this.aidv;
    }

    public final SFRectangle pwr() {
        return new SFRectangle(this.bbwx.X, this.bbwx.Y, (int)((float)this.bbwx.W / SFDarkfallConfig.bpjc), (int)((float)this.bbwx.H / SFDarkfallConfig.bpjc));
    }

    public final void beg(String string) {
        nun nun2 = nun.aas(this.bbwu.btqa);
        nun2.setTitle(string);
        this.bbwu.btqb.aah(nun2);
    }

    public final void aad(SFCursor sFCursor) {
        if (sFCursor == this.axlx) {
            return;
        }
        this.axlx = sFCursor;
        this.pxe();
    }

    public final ndi pws() {
        return this.bbxc;
    }

    public final ndi pwt() {
        return this.bbwy;
    }

    public final ndi pwu() {
        return this.bbwz;
    }

    public final ndi pwv() {
        return this.bbxa;
    }

    public final ndi pww() {
        return this.bbxb;
    }

    public final void bgt(boolean bl) {
        if (bl == this.aidy) {
            return;
        }
        this.aidy = bl;
        this.mfi();
    }

    public final void bgu(boolean bl) {
        if (bl == this.aiea) {
            return;
        }
        this.aiea = bl;
        this.pxa();
    }

    public final boolean pwx() {
        return this.aiea;
    }

    public final void bgv(boolean bl) {
        if (bl == this.aidz) {
            return;
        }
        this.aidz = bl;
        this.pxb();
    }

    public final void bgw(boolean bl) {
        if (bl == this.bbxr) {
            return;
        }
        this.bbxr = bl;
        this.pxd();
    }

    public void pwy() {
        SFRectangle sFRectangle = new SFRectangle(this.bbwv.X + this.bbww.X, this.bbwv.Y + this.bbww.Y, this.bbww.W, this.bbww.H);
        if (sFRectangle.equals(this.bbwx)) {
            return;
        }
        this.bbwx.copyFrom(sFRectangle);
        SFDarkfallConfig.bpjc = SFDarkfallConfig.cxie > 0.0f ? SFDarkfallConfig.cxie : SFJNStub.getGUIScaling();
        SFJNStub.setGUIScaling(SFDarkfallConfig.bpjc, false);
        this.bbxa.say();
    }

    public void bgx(boolean bl) {
        if (this.bbxs) {
            this.bbxs = false;
        } else {
            this.bbxx = bl;
            if (!bl) {
                this.pxh();
            }
        }
    }

    public void dja(int n) {
        assert (nfe.dwt(n));
    }

    public void bgy(boolean bl) {
        assert (nfe.bpc(bl));
    }

    public void bgz(boolean bl) {
        if (bl == this.aidv) {
            return;
        }
        this.aidv = bl;
        if (!bl && this.aidz) {
            this.bgv(false);
        }
        SFDarkfallConfig.bpih = bl;
        this.bbwz.say();
        this.bbwt.btqb.aah(ftc.aab(this.bbwt.btqa, this.aidv));
    }

    private void pwz() {
        this.pxd();
        this.bbwt.btqb.aah(fte.aaa(this.bbwt.btqa, this.aidy, this.aidz, this.aiea));
    }

    public void aaa(SFApplicationWindow$WindowState sFApplicationWindow$WindowState) {
        if (sFApplicationWindow$WindowState == this.bbxq) {
            return;
        }
        this.bbxq = sFApplicationWindow$WindowState;
        this.pxc();
    }

    private void mfi() {
        this.pwz();
        if (this.aidy) {
            nug nug2 = nug.aap(this.bbwu.btqa);
            nug2.ebk(8);
            nug2.bvtf = this.bbwx.W / 2;
            nug2.bvtg = this.bbwx.H / 2;
            this.bbwu.btqb.aah(nug2);
        }
    }

    private void pxa() {
        this.pwz();
    }

    private void pxb() {
        this.pwz();
    }

    private final SFInputRouterForDarkfall$WindowState aab(SFApplicationWindow$WindowState sFApplicationWindow$WindowState) {
        if (sFApplicationWindow$WindowState == null) {
            return SFInputRouterForDarkfall$WindowState.Windowed;
        }
        switch (sFApplicationWindow$WindowState.ordinal()) {
            case 0: {
                return SFInputRouterForDarkfall$WindowState.Minimized;
            }
            case 1: {
                return SFInputRouterForDarkfall$WindowState.Windowed;
            }
            case 2: {
                return SFInputRouterForDarkfall$WindowState.Fullscreen;
            }
        }
        assert (false);
        return SFInputRouterForDarkfall$WindowState.Windowed;
    }

    public final SFApplicationWindow$WindowState djb(int n) {
        switch (n) {
            case 0: {
                return SFApplicationWindow$WindowState.MINIMIZED;
            }
            case 1: {
                return SFApplicationWindow$WindowState.WINDOWED;
            }
            case 2: {
                return SFApplicationWindow$WindowState.FULLSCREEN;
            }
        }
        assert (false);
        return SFApplicationWindow$WindowState.WINDOWED;
    }

    protected void pxc() {
        SFInputRouterForDarkfall$WindowState sFInputRouterForDarkfall$WindowState = this.aab(this.bbxq);
        this.bbwt.btqb.aah(ftd.aaa(this.bbwt.btqa, sFInputRouterForDarkfall$WindowState));
        this.pxd();
        this.bbwy.say();
    }

    private void pxd() {
        boolean bl;
        boolean bl2 = bl = this.bbxr || !this.aidy || this.bbxq == SFApplicationWindow$WindowState.FULLSCREEN;
        if (bl == this.bbxt) {
            return;
        }
        this.bbxt = bl;
        this.bbxs = true;
        this.bhb(this.bbxt);
    }

    private void pxe() {
        if (this.axlx != null) {
            this.djc(switch (this.axlx.bphp) {
                case SFCursor$TYPE.APPSTARTING -> 0;
                case SFCursor$TYPE.ARROW -> 1;
                case SFCursor$TYPE.CROSS -> 2;
                case SFCursor$TYPE.HAND -> 3;
                case SFCursor$TYPE.HELP -> 4;
                case SFCursor$TYPE.IBEAM -> 5;
                case SFCursor$TYPE.NO -> 6;
                case SFCursor$TYPE.SIZEALL -> 7;
                case SFCursor$TYPE.SIZENESW -> 8;
                case SFCursor$TYPE.SIZENS -> 9;
                case SFCursor$TYPE.SIZENWSE -> 10;
                case SFCursor$TYPE.SIZEWE -> 11;
                case SFCursor$TYPE.UPARROW -> 12;
                case SFCursor$TYPE.WAIT -> 13;
                default -> {
                    if (!bbxz) {
                        throw new AssertionError();
                    }
                    yield 1;
                }
            });
        }
        this.pxf();
    }

    private void pxf() {
        boolean bl = !this.aidz && this.axlx != null;
        this.bha(bl);
    }

    private void bha(boolean bl) {
        if (bl == this.bbxv) {
            return;
        }
        this.bbxv = bl;
        this.djd(2);
    }

    private void djc(int n) {
        if (n == this.bbxu) {
            return;
        }
        this.bbxu = n;
        this.djd(4);
    }

    private void bhb(boolean bl) {
        if (bl == this.bbxx) {
            return;
        }
        this.bbxx = bl;
        this.djd(1);
    }

    private void djd(int n) {
        if ((this.bbxw & n) != 0) {
            return;
        }
        this.bbxw |= n;
        this.pxg();
    }

    private void pxg() {
        this.bbws.aag(this.bbxe);
    }

    private void pxh() {
        this.bbxc.say();
    }

    private void ahp(boolean bl) {
        this.bbws.rym().aaa(bl, this.bbxd);
    }
}

