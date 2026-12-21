// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForConquest$ChallengePhase;
import spenefett.gui.darkfall.managers.SFManagerForConquest$ChallengeType;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ief
extends kuh {
    private boolean apue = false;
    private boolean apuf = false;
    private int apvd = 0;
    private SFGuiDarkfall pxr = null;
    private jms apug = null;
    private ndk apve = null;
    private kvo aoyk = null;
    private lfw apvf = null;
    private lfw apvg = null;
    private kvp apvh = null;
    private kyv apvi = null;
    private SFComponentText apvj = null;
    private kyv apvk = null;
    private kyr apvl = null;
    private SFComponentText apvm = null;

    public ief(SFGuiDarkfall sFGuiDarkfall, jms jms2, boolean bl) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, sFGuiDarkfall.annr.anap, sFGuiDarkfall.anqp);
        this.pxr = sFGuiDarkfall;
        this.apug = jms2;
        this.apue = bl;
        this.apuf = false | this.apue;
        if (this.apug.kyy()) {
            this.apvd = 16;
            this.ahm(sFGuiDarkfall.annr.anap.W, sFGuiDarkfall.annr.anap.H + this.apvd);
            this.apvm = new SFComponentText(this.pxr, null, new SFPoint(5, 2), new SFSize(sFGuiDarkfall.annr.anap.W, 12), this.pxr.awxy, "-- GM Monitor for " + this.apug.kza() + " --");
        }
        this.apvh = new kvp(this.pxr, null, new SFPoint(this.pxr.annr.anas.X, this.pxr.annr.anas.Y + this.apvd), this.pxr.annr.amzw.btxx, this.apug.dxi() == SFCityType.ClanHamlet ? this.pxr.annr.amzv : this.pxr.annr.amzw, this.apug.dxi() == SFCityType.ClanHamlet ? "Hamlet" : "City", this.pxr.axbv);
        this.apvi = new kyv(this.pxr, null, new SFPoint(this.pxr.annr.anat.getLocation().X, this.pxr.annr.anat.getLocation().Y + this.apvd), this.pxr.annr.anat.getSize(), this.pxr.awxi, this.apug.dxa(), "The name of the holding being challenged", this.pxr.axbv);
        this.apvj = new SFComponentText(this.pxr, null, new SFPoint(this.pxr.annr.anau.getLocation().X, this.pxr.annr.anau.getLocation().Y + this.apvd), this.pxr.annr.anau.getSize(), this.pxr.awxk, nfb.bqtz.fjh());
        this.apvk = new kyv(this.pxr, null, new SFPoint(this.pxr.annr.anav.getLocation().X, this.pxr.annr.anav.getLocation().Y + this.apvd), this.pxr.annr.anav.getSize(), this.pxr.awxl, this.apug.ogk().getDisplayName(), "The current challenge phase", this.pxr.axbv);
        this.apvl = new kyr(this.pxr, null, new SFPoint(this.pxr.annr.anaw.getLocation().X, this.pxr.annr.anaw.getLocation().Y + this.apvd), this.pxr.annr.anaw.getSize(), this.pxr.awxl, this.apug.ogl(), "The time remaining in the current challenge phase", this.pxr.axbv);
    }

    private void mxo() {
        if (this.apug.kyy() && this.oxp().contains(this.apvm)) {
            this.apvm.ous();
        }
        if (this.oxp().contains(this.aoyk)) {
            this.aoyk.ous();
        }
        if (this.oxp().contains(this.apvh)) {
            this.apvh.ous();
        }
        if (this.oxp().contains(this.apvi)) {
            this.apvi.ous();
        }
        if (this.oxp().contains(this.apvj)) {
            this.apvj.ous();
        }
        if (this.oxp().contains(this.apvk)) {
            this.apvk.ous();
        }
        if (this.oxp().contains(this.apvl)) {
            this.apvl.ous();
        }
        if (!this.apue) {
            if (this.oxp().contains(this.apvf)) {
                this.apvf.ous();
            }
            if (this.oxp().contains(this.apvg)) {
                this.apvg.ous();
            }
        }
    }

    private void mxp() {
        this.mxo();
        this.aoyk = new kvo((kbr)this.pxr, null, new SFPoint(0, this.apvd), this.aaa((SFGuiDarkfall)this.pxr, (SFManagerForConquest$ChallengeType)this.apug.ogh(), (SFManagerForConquest$ChallengePhase)this.apug.ogk()).btxx, this.aaa(this.pxr, this.apug.ogh(), this.apug.ogk()));
        this.aal(this.aoyk);
        this.apvi.bdx(this.apug.dxa());
        this.apvk.bdx(this.apug.ogk().getDisplayName());
        if (this.apug.kyy()) {
            this.aal(this.apvm);
        }
        this.aal(this.apvh);
        this.aal(this.apvi);
        this.aal(this.apvj);
        this.aal(this.apvk);
        this.aal(this.apvl);
        this.mxs();
        switch (this.apug.ogk()) {
            case PhaseOne: {
                this.apvk.aab(this.pxr.awxs);
                break;
            }
            case PhaseTwo: {
                this.apvk.aab(this.pxr.awxu);
                break;
            }
            case SiegeStonePlacement: {
                this.apvk.aab(this.pxr.awxt);
            }
        }
        if (!this.apue) {
            this.apvf = new lfw(this.pxr, null, new SFPoint(this.pxr.annr.anaq.X, this.pxr.annr.anaq.Y + this.apvd), this.pxr.annr.amzs.btyc, SFControlButton$Mode.Click, this.pxr.awyr, this.pxr.annr.amzs, "Show challenge in separate window", this.pxr.axbv);
            this.apvf.pti().aaa(true, new ieh(this));
            this.aal(this.apvf);
            this.apvg = new lfw(this.pxr, null, new SFPoint(this.pxr.annr.anar.X, this.pxr.annr.anar.Y + this.apvd), this.pxr.annr.amzt.btyc, SFControlButton$Mode.Click, this.pxr.awyr, this.apuf ? this.pxr.annr.amzu : this.pxr.annr.amzt, this.apuf ? "Hide detailed information" : "Show detailed information", this.pxr.axbv);
            this.apvg.pti().aaa(true, new iei(this));
            this.aal(this.apvg);
        }
    }

    void mxs() {
        if (this.apug.ogl() > 0.0) {
            this.apvl.ahq(this.apug.ogl());
            if ((int)this.apug.ogl() % 60 == 0 || this.apug.ogl() < 600.0 && this.apug.ogl() > 60.0) {
                this.apvl.aab(this.pxr.awxq);
            } else if (this.apug.ogl() <= 60.0) {
                this.apvl.aab(this.pxr.awxr);
            } else {
                this.apvl.aab(this.pxr.awxp);
            }
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.apve = new iej(this);
        this.pxr.mfz().aohd.aab(true, this.apve, this.apug);
        this.mxp();
    }

    @Override
    public void cne() {
        this.mxo();
        this.pxr.mfz().aohd.aab(false, this.apve, this.apug);
        super.cne();
    }

    void mxt() {
        if (this.apug.auxm != null) {
            this.apug.auxm.bav(true);
        }
    }

    void mxu() {
        boolean bl = this.apuf = !this.apuf;
        if (this.ovj() != null && this.ovj() instanceof idy) {
            ((idy)this.ovj()).mxr();
        }
    }

    private nkh aaa(SFGuiDarkfall sFGuiDarkfall, SFManagerForConquest$ChallengeType sFManagerForConquest$ChallengeType, SFManagerForConquest$ChallengePhase sFManagerForConquest$ChallengePhase) {
        nkh nkh2 = null;
        switch (sFManagerForConquest$ChallengeType) {
            case Attack: {
                nkh2 = sFManagerForConquest$ChallengePhase == SFManagerForConquest$ChallengePhase.PhaseTwo ? sFGuiDarkfall.annr.amzz : sFGuiDarkfall.annr.amzy;
                break;
            }
            case Defence: {
                nkh2 = sFManagerForConquest$ChallengePhase == SFManagerForConquest$ChallengePhase.PhaseTwo ? sFGuiDarkfall.annr.anad : sFGuiDarkfall.annr.anac;
            }
        }
        return nkh2;
    }
}

