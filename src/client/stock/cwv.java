// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class cwv
extends cwu {
    float[] seh = new float[8];
    private static final int sei = 7;
    private static final float sej = 0.33333334f;
    private grs sek = null;
    private static final float sel = 2.0f;
    private static final float sem = 0.5f;
    private int sen = 0;

    public cwv() {
        super(false);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.hmx();
        if (this.gdz() == null || this.gdz().gas()) {
            // empty if block
        }
    }

    @Override
    public void gwm() {
        super.gwm();
        this.hmy();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 26120: {
                this.aaa((grs)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(grs grs2) {
        this.sek = grs2;
        this.bhq(SFSpecialEffectConstants.ygf);
    }

    private int bky(int n) {
        assert (this.sek != null);
        if (this.sek == null) {
            return 0;
        }
        switch (n) {
            case 0: {
                return this.sek.ajsx;
            }
            case 1: {
                return this.sek.ajsy;
            }
            case 2: {
                return this.sek.ajsz;
            }
        }
        assert (false);
        return 0;
    }

    private int bkz(int n) {
        afx afx2 = null;
        switch (n) {
            case 0: {
                afx2 = this.gvx().adi(10544);
                if (afx2 == null) break;
                return afx2.aop();
            }
            case 1: {
                afx2 = this.gvx().adi(10560);
                if (afx2 == null) break;
                return afx2.aop();
            }
            case 2: {
                afx2 = this.gvx().adi(10576);
                if (afx2 == null) break;
                return afx2.aop();
            }
            default: {
                assert (false);
                return 0;
            }
        }
        assert (false);
        return 0;
    }

    private void hmx() {
        if (this.sek != null) {
            float f = (float)((this.MessageDelegator.fcs().TotalTime - this.sek.StartTime) / this.sek.Duration);
            if (f < 1.0f) {
                f = nhd.aax(f, 0.0f, 1.0f);
                for (int i = 0; i < 3; ++i) {
                    if (!(f >= 0.33333334f * (float)i) || !(f < 0.33333334f * (float)(i + 1))) continue;
                    while (this.sen < i) {
                        this.bla(this.sen);
                        ++this.sen;
                    }
                    this.sen = i;
                    float f2 = (f - 0.33333334f * (float)i) / 0.33333334f;
                    f2 = nhd.aax(f2, 0.0f, 1.0f);
                    int n = this.bkz(i);
                    int n2 = this.bky(i);
                    float f3 = (float)n / 8.0f;
                    float f4 = (float)n2 / 8.0f;
                    this.aax(i, this.aai(f3, f4, f2));
                }
            } else {
                this.bla(2);
                if (this.sek.ajsx == this.sek.ajsy && this.sek.ajsx == this.sek.ajsz) {
                    this.bhq(SFSpecialEffectConstants.ygg);
                }
                this.sen = 0;
                this.sek = null;
            }
        }
    }

    private void bla(int n) {
        assert (this.sek != null);
        if (this.sek == null) {
            return;
        }
        assert (n >= 0 && n < 3);
        switch (n) {
            case 0: {
                this.adp(this.sek.ajsx, 0);
                this.bhq(SFSpecialEffectConstants.ygh);
                break;
            }
            case 1: {
                this.adp(this.sek.ajsy, 1);
                this.bhq(SFSpecialEffectConstants.ygi);
                break;
            }
            case 2: {
                this.adp(this.sek.ajsz, 2);
                this.bhq(SFSpecialEffectConstants.ygj);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private float aai(float f, float f2, float f3) {
        float f4;
        if (f > f2) {
            f2 += 1.0f;
        }
        if ((f4 = Math.abs(f2 - f)) < 1.0f) {
            f2 += 1.0f;
        }
        float f5 = nhd.lerp(f, f2, f3);
        f5 -= (float)Math.floor(f5);
        return f5;
    }

    @Override
    public void aac(afx afx2, int n) {
        super.aac(afx2, n);
        if (afx2.getType() == 10544) {
            this.adp(afx2.aop(), 0);
            if (this.sek != null) assert (this.sek.ajsx == afx2.aop());
            this.sek = null;
            this.sen = 0;
        } else if (afx2.getType() == 10560) {
            this.adp(afx2.aop(), 1);
            if (this.sek != null) assert (this.sek.ajsy == afx2.aop());
            this.sek = null;
            this.sen = 0;
        } else if (afx2.getType() == 10576) {
            this.adp(afx2.aop(), 2);
            if (this.sek != null) assert (this.sek.ajsz == afx2.aop());
            this.sek = null;
            this.sen = 0;
        }
    }

    private void hmy() {
        afx afx2 = this.gvx().adi(10544);
        if (afx2 != null) {
            this.adp(afx2.aop(), 0);
        }
        if ((afx2 = this.gvx().adi(10560)) != null) {
            this.adp(afx2.aop(), 1);
        }
        if ((afx2 = this.gvx().adi(10576)) != null) {
            this.adp(afx2.aop(), 2);
        }
    }

    private void adp(int n, int n2) {
        float f = (float)n / 8.0f;
        this.aax(n2, f);
    }

    private void aax(int n, float f) {
        if (this.gdz() == null) {
            return;
        }
        switch (n) {
            case 0: {
                n = 2;
                break;
            }
            case 1: {
                n = 0;
                break;
            }
            case 2: {
                n = 1;
            }
        }
        mnj mnj2 = (mnj)this.MessageDelegator.aae(3589);
        mnj2.avf(false);
        mnj2.bjk(false);
        mnj2.ahm(this.gdz().gau());
        mnj2.blu(this.getGUID());
        mnj2.dtn(32);
        mnj2.aaa(new nmh(0.0f, f, 0.0f, 0.0f));
        mnj2.dto(7 + n);
        mnj2.alc(0);
        this.MessageDelegator.aaa(mnj2);
    }

    private float blb(int n) {
        return 0.125f * (float)n;
    }
}

