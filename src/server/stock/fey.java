// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class fey
extends kyn {
    float[] fZE = new float[8];
    private static final int fZF = 7;
    private static final float fZG = 0.33333334f;
    private cbe fZH = null;
    private static final float fZI = 2.0f;
    private static final float fZJ = 0.5f;
    private int fZK = 0;

    public fey() {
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
        this.aOb();
        if (this.bu() == null || this.bu().dY()) {
            // empty if block
        }
    }

    @Override
    protected void q() {
        super.q();
        this.aOc();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 26120: {
                this.a((cbe)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(cbe cbe2) {
        this.fZH = cbe2;
        this.vx(lut.lyl);
    }

    private int sR(int n2) {
        assert (this.fZH != null);
        if (this.fZH == null) {
            return 0;
        }
        switch (n2) {
            case 0: {
                return this.fZH.dwb;
            }
            case 1: {
                return this.fZH.dwc;
            }
            case 2: {
                return this.fZH.dwd;
            }
        }
        assert (false);
        return 0;
    }

    private int sS(int n2) {
        biu biu2 = null;
        switch (n2) {
            case 0: {
                biu2 = this.aup().ju(10544);
                if (biu2 == null) break;
                return biu2.NS();
            }
            case 1: {
                biu2 = this.aup().ju(10560);
                if (biu2 == null) break;
                return biu2.NS();
            }
            case 2: {
                biu2 = this.aup().ju(10576);
                if (biu2 == null) break;
                return biu2.NS();
            }
            default: {
                assert (false);
                return 0;
            }
        }
        assert (false);
        return 0;
    }

    private void aOb() {
        if (this.fZH != null) {
            float f2 = (float)((this.MessageDelegator.yx().TotalTime - this.fZH.StartTime) / this.fZH.Duration);
            if (f2 < 1.0f) {
                f2 = izc.r(f2, 0.0f, 1.0f);
                for (int i2 = 0; i2 < 3; ++i2) {
                    if (!(f2 >= 0.33333334f * (float)i2) || !(f2 < 0.33333334f * (float)(i2 + 1))) continue;
                    while (this.fZK < i2) {
                        this.sT(this.fZK);
                        ++this.fZK;
                    }
                    this.fZK = i2;
                    float f3 = (f2 - 0.33333334f * (float)i2) / 0.33333334f;
                    f3 = izc.r(f3, 0.0f, 1.0f);
                    int n2 = this.sS(i2);
                    int n3 = this.sR(i2);
                    float f4 = (float)n2 / 8.0f;
                    float f5 = (float)n3 / 8.0f;
                    this.o(i2, this.k(f4, f5, f3));
                }
            } else {
                this.sT(2);
                if (this.fZH.dwb == this.fZH.dwc && this.fZH.dwb == this.fZH.dwd) {
                    this.vx(lut.lym);
                }
                this.fZK = 0;
                this.fZH = null;
            }
        }
    }

    private void sT(int n2) {
        assert (this.fZH != null);
        if (this.fZH == null) {
            return;
        }
        assert (n2 >= 0 && n2 < 3);
        switch (n2) {
            case 0: {
                this.aV(this.fZH.dwb, 0);
                this.vx(lut.lyn);
                break;
            }
            case 1: {
                this.aV(this.fZH.dwc, 1);
                this.vx(lut.lyo);
                break;
            }
            case 2: {
                this.aV(this.fZH.dwd, 2);
                this.vx(lut.lyp);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private float k(float f2, float f3, float f4) {
        float f5;
        if (f2 > f3) {
            f3 += 1.0f;
        }
        if ((f5 = Math.abs(f3 - f2)) < 1.0f) {
            f3 += 1.0f;
        }
        float f6 = izc.lerp(f2, f3, f4);
        f6 -= (float)Math.floor(f6);
        return f6;
    }

    @Override
    public void b(biu biu2, int n2) {
        super.b(biu2, n2);
        if (biu2.getType() == 10544) {
            this.aV(biu2.NS(), 0);
            if (this.fZH != null) assert (this.fZH.dwb == biu2.NS());
            this.fZH = null;
            this.fZK = 0;
        } else if (biu2.getType() == 10560) {
            this.aV(biu2.NS(), 1);
            if (this.fZH != null) assert (this.fZH.dwc == biu2.NS());
            this.fZH = null;
            this.fZK = 0;
        } else if (biu2.getType() == 10576) {
            this.aV(biu2.NS(), 2);
            if (this.fZH != null) assert (this.fZH.dwd == biu2.NS());
            this.fZH = null;
            this.fZK = 0;
        }
    }

    private void aOc() {
        biu biu2 = this.aup().ju(10544);
        if (biu2 != null) {
            this.aV(biu2.NS(), 0);
        }
        if ((biu2 = this.aup().ju(10560)) != null) {
            this.aV(biu2.NS(), 1);
        }
        if ((biu2 = this.aup().ju(10576)) != null) {
            this.aV(biu2.NS(), 2);
        }
    }

    private void aV(int n2, int n3) {
        float f2 = (float)n2 / 8.0f;
        this.o(n3, f2);
    }

    private void o(int n2, float f2) {
        switch (n2) {
            case 0: {
                n2 = 2;
                break;
            }
            case 1: {
                n2 = 0;
                break;
            }
            case 2: {
                n2 = 1;
            }
        }
        li li2 = (li)this.MessageDelegator.ef(3589);
        li2.mP(false);
        li2.ey(false);
        li2.c(this.bu().Jr());
        li2.i(this.getGUID());
        li2.aK(32);
        li2.a(new lkp(0.0f, f2, 0.0f, 0.0f));
        li2.aL(7 + n2);
        li2.dK(0);
        this.MessageDelegator.a(li2);
    }

    private float sU(int n2) {
        return 0.125f * (float)n2;
    }
}

