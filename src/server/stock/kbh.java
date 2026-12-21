// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;

public class kbh
extends dt
implements lct {
    public static final int jYn = 1;
    public static final int jYo = 2;
    public static final int jYp = 3;
    public static final int jYq = 4;
    private float aNT;
    private float aNU;
    private SFColorRGBA aNV;
    private SFColorRGBA dTA;
    private SFColorRGBA jYr = null;

    public kbh() {
        this.ObjectType = 50;
        this.gg = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE;
        ejd.c(this.gg);
        this.aNT = 0.62f;
        this.aNU = 0.9f;
        this.aNV = new SFColorRGBA(0.52156866f, 0.64705884f, 0.9372549f);
        this.dTA = new SFColorRGBA(0.1f, 0.1f, 0.1f);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            assert (this.GUID != null);
            super.initialize();
            this.nv(true);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ge != 0) {
            this.nv(false);
        }
    }

    public float Bj() {
        return this.aNT;
    }

    public void bx(float f2) {
        this.aNT = f2;
        this.ge |= 2;
    }

    public float Bk() {
        return this.aNU;
    }

    public void by(float f2) {
        this.aNU = f2;
        this.ge |= 4;
    }

    public SFColorRGBA Bl() {
        return this.aNV;
    }

    public void f(SFColorRGBA sFColorRGBA) {
        this.aNV = sFColorRGBA;
        this.ge |= 8;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1795: {
                this.a((cqk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(cqk cqk2) {
        int n2 = cqk2.aiN();
        if (n2 == 2) {
            this.MessageDelegator.bv(this.GUID);
            return;
        }
        if ((n2 & 8) != 0) {
            this.f(cqk2.Bl());
        }
        if ((n2 & 4) != 0) {
            this.bx(cqk2.Bj());
        }
        if ((n2 & 0x10) != 0) {
            this.by(cqk2.Bk());
        }
        if ((n2 & 0x20) != 0) {
            this.E(cqk2.aiO());
            this.jYr = new SFColorRGBA(this.aiO());
        }
        if ((n2 & 0x40) != 0) {
            float f2 = cqk2.ju;
            if (f2 < 0.0f || f2 > 1.0f) {
                dkh.c(5, this.getClass().getSimpleName(), "handleEnvironmentGlobalAtmosphereMessage() : Mulitplier is invalid = " + f2);
                return;
            }
            if (this.jYr == null) {
                this.jYr = new SFColorRGBA(this.aiO());
            }
            float f3 = this.jYr.a * f2;
            float f4 = this.jYr.r * f2;
            float f5 = this.jYr.g * f2;
            float f6 = this.jYr.b * f2;
            SFColorRGBA sFColorRGBA = new SFColorRGBA(f4, f5, f6, f3);
            this.E(sFColorRGBA);
            n2 &= 0xFFFFFFBF;
            n2 |= 0x20;
        }
        this.nv(false);
    }

    private void nv(boolean bl2) {
        khk khk2 = (khk)this.MessageDelegator.ef(1798);
        khk2.nf(this.GUID);
        khk2.i(this.GUID);
        if (bl2) {
            khk2.mf(1);
            khk2.b(false);
            khk2.ey(true);
            khk2.f(this.aNV);
            khk2.by(this.aNU);
            khk2.bx(this.aNT);
            khk2.E(this.dTA);
            this.MessageDelegator.a(khk2);
            this.ge = 0;
            return;
        }
        khk2.f(this.aNV);
        khk2.by(this.aNU);
        khk2.bx(this.aNT);
        khk2.E(this.dTA);
        if ((this.ge & 2) != 0) {
            khk2.mf(khk2.aiN() | 4);
            khk2.bx(this.aNT);
        }
        if ((this.ge & 4) != 0) {
            khk2.mf(khk2.aiN() | 0x10);
            khk2.by(this.aNU);
        }
        if ((this.ge & 8) != 0) {
            khk2.mf(khk2.aiN() | 8);
            khk2.f(this.aNV);
        }
        if ((this.ge & 0x10) != 0) {
            khk2.mf(khk2.aiN() | 0x20);
            khk2.E(this.dTA);
        }
        this.MessageDelegator.a(khk2);
        this.ge = 0;
    }

    public SFColorRGBA aiO() {
        return this.dTA;
    }

    public void E(SFColorRGBA sFColorRGBA) {
        this.dTA = sFColorRGBA;
        this.ge |= 0x10;
    }

    @Override
    public Object C(int n2) {
        switch (n2) {
            case 1: {
                return new Float(this.aNT);
            }
            case 2: {
                return new Float(this.aNU);
            }
            case 3: {
                return new SFColorRGBA(this.aNV);
            }
            case 4: {
                return new SFColorRGBA(this.dTA);
            }
        }
        dkh.c(4, this.getClass().getName(), "getPropertyValue() : Unknown PropertyID = " + n2);
        assert (false);
        return null;
    }

    @Override
    public void a(int n2, Object object) {
        switch (n2) {
            case 1: {
                this.bx(((Float)object).floatValue());
                break;
            }
            case 2: {
                this.by(((Float)object).floatValue());
                break;
            }
            case 3: {
                this.f((SFColorRGBA)object);
                break;
            }
            case 4: {
                this.E((SFColorRGBA)object);
                break;
            }
            default: {
                dkh.c(4, this.getClass().getName(), "getPropertyValue() : Unknown PropertyID = " + n2);
                assert (false);
                break;
            }
        }
    }
}

