// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.render.videooptions;

import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShadowOptions$ShadowQualityEnum;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoShadowOptions$ShadowSmoothingEnum;

public class SFVideoShadowOptions
extends ddg {
    public static final boolean tui = true;
    private boolean tuj = true;
    public static final boolean tuk = true;
    private boolean tul = true;
    public static final boolean tum = true;
    private boolean tun = true;
    public static final SFVideoShadowOptions$ShadowQualityEnum tuo = SFVideoShadowOptions$ShadowQualityEnum.Medium;
    private SFVideoShadowOptions$ShadowQualityEnum tup = SFVideoShadowOptions$ShadowQualityEnum.High;
    public static final SFVideoShadowOptions$ShadowSmoothingEnum tuq = SFVideoShadowOptions$ShadowSmoothingEnum.Medium;
    private SFVideoShadowOptions$ShadowSmoothingEnum tur = SFVideoShadowOptions$ShadowSmoothingEnum.High;
    public static final boolean tus = true;
    private boolean tut = true;

    @Override
    public void aaa(dbk dbk2) {
        if (dbk2.iay().sse() != this.iel()) {
            this.aql(dbk2.iay().sse());
            this.ief();
        }
        if (dbk2.iaz().sse() != this.iem()) {
            this.aqm(dbk2.iaz().sse());
            this.ief();
        }
        if (dbk2.iba().sss() != this.ien()) {
            this.aaa((SFVideoShadowOptions$ShadowQualityEnum)dbk2.iba().sss());
            this.ieg();
        }
        if (dbk2.iax().sse() != this.iek()) {
            this.aqk(dbk2.iax().sse());
            this.iei();
        }
        if (dbk2.ibb().sss() != this.ieo()) {
            this.aaa((SFVideoShadowOptions$ShadowSmoothingEnum)dbk2.ibb().sss());
            this.ieh();
        }
        if (dbk2.ibc().sse() != this.iep()) {
            this.aqn(dbk2.ibc().sse());
            this.iej();
        }
    }

    @Override
    public void aab(dbk dbk2) {
        dbk2.iay().bqe(this.iel());
        dbk2.iaz().bqe(this.iem());
        dbk2.iba().aaa(this.ien());
        dbk2.iax().bqe(this.iek());
        dbk2.ibb().aaa(this.ieo());
        dbk2.ibc().bqe(this.iep());
    }

    private void ief() {
        mfe mfe2 = this.dvp();
        mfe2.dng(384);
        mfe2.bkb(this.iem());
        mfe2.aql(this.iel());
        this.MessageDelegator.aab(mfe2);
    }

    private void ieg() {
        mfe mfe2 = this.dvp();
        mfe2.dng(512);
        mfe2.dnj(this.ien().ordinal());
        this.MessageDelegator.aab(mfe2);
    }

    private void ieh() {
        mfe mfe2 = this.dvp();
        mfe2.dng(1024);
        mfe2.dnk(this.ieo().ordinal());
        this.MessageDelegator.aab(mfe2);
    }

    private void iei() {
        mfe mfe2 = this.dvp();
        mfe2.dng(1);
        mfe2.bka(this.iek());
        this.MessageDelegator.aab(mfe2);
    }

    private void iej() {
        mfg mfg2 = this.dvo();
        mfg2.dnm(32);
        mfg2.aqk(this.iep());
        this.MessageDelegator.aab(mfg2);
    }

    public boolean iek() {
        return this.tuj;
    }

    public void aqk(boolean bl) {
        this.tuj = bl;
    }

    public boolean iel() {
        return this.tul;
    }

    public void aql(boolean bl) {
        this.tul = bl;
    }

    public boolean iem() {
        return this.tun;
    }

    public void aqm(boolean bl) {
        this.tun = bl;
    }

    public SFVideoShadowOptions$ShadowQualityEnum ien() {
        return this.tup;
    }

    public void aaa(SFVideoShadowOptions$ShadowQualityEnum sFVideoShadowOptions$ShadowQualityEnum) {
        this.tup = sFVideoShadowOptions$ShadowQualityEnum;
    }

    public SFVideoShadowOptions$ShadowSmoothingEnum ieo() {
        return this.tur;
    }

    public void aaa(SFVideoShadowOptions$ShadowSmoothingEnum sFVideoShadowOptions$ShadowSmoothingEnum) {
        this.tur = sFVideoShadowOptions$ShadowSmoothingEnum;
    }

    public boolean iep() {
        return this.tut;
    }

    public void aqn(boolean bl) {
        this.tut = bl;
    }
}

