// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShadowOptions$ShadowQualityEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShadowOptions$ShadowSmoothingEnum;

public class hxu
extends ixg {
    public static final boolean iFe = true;
    private boolean fVm = true;
    public static final boolean iFf = true;
    private boolean hoo = true;
    public static final boolean iFg = true;
    private boolean iFh = true;
    public static final SFVideoShadowOptions$ShadowQualityEnum iFi = SFVideoShadowOptions$ShadowQualityEnum.High;
    private SFVideoShadowOptions$ShadowQualityEnum iFj = iFi;
    public static final SFVideoShadowOptions$ShadowSmoothingEnum iFk = SFVideoShadowOptions$ShadowSmoothingEnum.High;
    private SFVideoShadowOptions$ShadowSmoothingEnum iFl = iFk;
    public static final boolean iFm = true;
    private boolean iFn = true;

    @Override
    public void a(itp itp2) {
        if (itp2.bJs().getValue() != this.ben()) {
            this.kg(itp2.bJs().getValue());
            this.byX();
        }
        if (itp2.bJt().getValue() != this.bzc()) {
            this.lH(itp2.bJt().getValue());
            this.byX();
        }
        if (itp2.bJu().gL() != this.bzd()) {
            this.a((SFVideoShadowOptions$ShadowQualityEnum)itp2.bJu().gL());
            this.byY();
        }
        if (itp2.bJr().getValue() != this.aMt()) {
            this.io(itp2.bJr().getValue());
            this.bza();
        }
        if (itp2.bJv().gL() != this.bze()) {
            this.a((SFVideoShadowOptions$ShadowSmoothingEnum)itp2.bJv().gL());
            this.byZ();
        }
        if (itp2.bJw().getValue() != this.bzf()) {
            this.lI(itp2.bJw().getValue());
            this.bzb();
        }
    }

    @Override
    public void b(itp itp2) {
        itp2.bJs().pi(this.ben());
        itp2.bJt().pi(this.bzc());
        itp2.bJu().a(this.bzd());
        itp2.bJr().pi(this.aMt());
        itp2.bJv().a(this.bze());
        itp2.bJw().pi(this.bzf());
    }

    private void byX() {
        ghm ghm2 = this.bhM();
        ghm2.wf(384);
        ghm2.kh(this.bzc());
        ghm2.kg(this.ben());
        this.MessageDelegator.a(ghm2);
    }

    private void byY() {
        ghm ghm2 = this.bhM();
        ghm2.wf(512);
        ghm2.wi(this.bzd().ordinal());
        this.MessageDelegator.a(ghm2);
    }

    private void byZ() {
        ghm ghm2 = this.bhM();
        ghm2.wf(1024);
        ghm2.wj(this.bze().ordinal());
        this.MessageDelegator.a(ghm2);
    }

    private void bza() {
        ghm ghm2 = this.bhM();
        ghm2.wf(1);
        ghm2.it(this.aMt());
        this.MessageDelegator.a(ghm2);
    }

    private void bzb() {
        fbx fbx2 = this.bhL();
        fbx2.ss(32);
        fbx2.io(this.bzf());
        this.MessageDelegator.a(fbx2);
    }

    public boolean aMt() {
        return this.fVm;
    }

    public void io(boolean bl2) {
        this.fVm = bl2;
    }

    public boolean ben() {
        return this.hoo;
    }

    public void kg(boolean bl2) {
        this.hoo = bl2;
    }

    public boolean bzc() {
        return this.iFh;
    }

    public void lH(boolean bl2) {
        this.iFh = bl2;
    }

    public SFVideoShadowOptions$ShadowQualityEnum bzd() {
        return this.iFj;
    }

    public void a(SFVideoShadowOptions$ShadowQualityEnum sFVideoShadowOptions$ShadowQualityEnum) {
        this.iFj = sFVideoShadowOptions$ShadowQualityEnum;
    }

    public SFVideoShadowOptions$ShadowSmoothingEnum bze() {
        return this.iFl;
    }

    public void a(SFVideoShadowOptions$ShadowSmoothingEnum sFVideoShadowOptions$ShadowSmoothingEnum) {
        this.iFl = sFVideoShadowOptions$ShadowSmoothingEnum;
    }

    public boolean bzf() {
        return this.iFn;
    }

    public void lI(boolean bl2) {
        this.iFn = bl2;
    }
}

