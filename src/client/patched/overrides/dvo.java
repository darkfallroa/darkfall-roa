// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;

public class dvo
extends dvk
implements cgj {
    public static final int zqc = 1;
    public static final int zqd = 2;
    public static final int zqe = 3;
    public static final int zqf = 4;
    private float zqg;
    private float zqh;
    private SFColorRGBA zqi;
    private SFColorRGBA zqj;
    private SFColorRGBA zqk = null;

    public dvo() {
        this.ObjectType = 50;
        this.zpf = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_ATMOSPHERE;
        brk.aad(this.zpf);
        this.zqg = 0.62f;
        this.zqh = 0.9f;
        this.zqi = new SFColorRGBA(0.52156866f, 0.64705884f, 0.9372549f);
        this.zqj = new SFColorRGBA(0.1f, 0.1f, 0.1f);
    }

    public void initialize() {
        if (!this.Initialized) {
            assert (this.GUID != null);
            super.initialize();
            this.atn(true);
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.znf != 0) {
            this.atn(false);
        }
    }

    public float jtv() {
        return this.zqg;
    }

    public void afj(float f) {
        this.zqg = f;
        this.znf |= 2;
    }

    public float jtw() {
        return this.zqh;
    }

    public void afi(float f) {
        this.zqh = f;
        this.znf |= 4;
    }

    public SFColorRGBA jtx() {
        return this.zqi;
    }

    public void aaf(SFColorRGBA sFColorRGBA) {
        this.zqi = sFColorRGBA;
        this.znf |= 8;
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1795: {
                this.aaa((flh)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(flh flh2) {
        int n = flh2.lbb();
        if (n == 2) {
            this.MessageDelegator.aoi(this.GUID);
            return;
        }
        if ((n & 8) != 0) {
            this.aaf(flh2.jtx());
        }
        if ((n & 4) != 0) {
            this.afj(flh2.jtv());
        }
        if ((n & 0x10) != 0) {
            this.afi(flh2.jtw());
        }
        if ((n & 0x20) != 0) {
            this.aam(flh2.jty());
            this.zqk = new SFColorRGBA(this.jty());
        }
        if ((n & 0x40) != 0) {
            float f = flh2.hlv;
            if (f < 0.0f || f > 1.0f) {
                nhv.aav((int)5, (String)((Object)((Object)this)).getClass().getSimpleName(), (String)("handleEnvironmentGlobalAtmosphereMessage() : Mulitplier is invalid = " + f));
                return;
            }
            if (this.zqk == null) {
                this.zqk = new SFColorRGBA(this.jty());
            }
            float f2 = this.zqk.a * f;
            float f3 = this.zqk.r * f;
            float f4 = this.zqk.g * f;
            float f5 = this.zqk.b * f;
            SFColorRGBA sFColorRGBA = new SFColorRGBA(f3, f4, f5, f2);
            this.aam(sFColorRGBA);
            n &= 0xFFFFFFBF;
            n |= 0x20;
        }
        this.atn(false);
    }

    private void atn(boolean bl) {
        mhw mhw2 = (mhw)this.MessageDelegator.aae(1798);
        mhw2.bmg(this.GUID);
        mhw2.blu(this.GUID);
        if (bl) {
            mhw2.cnu(1);
            mhw2.ayg(false);
            mhw2.bjk(true);
            mhw2.aaf(this.zqi);
            mhw2.afi(this.zqh);
            mhw2.afj(this.zqg);
            mhw2.aam(this.zqj);
            this.MessageDelegator.aaa((mfr)mhw2);
            this.znf = 0;
            return;
        }
        mhw2.aaf(this.zqi);
        mhw2.afi(this.zqh);
        mhw2.afj(this.zqg);
        mhw2.aam(this.zqj);
        if ((this.znf & 2) != 0) {
            mhw2.cnu(mhw2.lbb() | 4);
            mhw2.afj(this.zqg);
        }
        if ((this.znf & 4) != 0) {
            mhw2.cnu(mhw2.lbb() | 0x10);
            mhw2.afi(this.zqh);
        }
        if ((this.znf & 8) != 0) {
            mhw2.cnu(mhw2.lbb() | 8);
            mhw2.aaf(this.zqi);
        }
        if ((this.znf & 0x10) != 0) {
            mhw2.cnu(mhw2.lbb() | 0x20);
            mhw2.aam(this.zqj);
        }
        this.MessageDelegator.aaa((mfr)mhw2);
        this.znf = 0;
    }

    public SFColorRGBA jty() {
        return this.zqj;
    }

    public void aam(SFColorRGBA sFColorRGBA) {
        this.zqj = sFColorRGBA;
        this.znf |= 0x10;
    }

    public Object aqk(int n) {
        switch (n) {
            case 1: {
                return new Float(this.zqg);
            }
            case 2: {
                return new Float(this.zqh);
            }
            case 3: {
                return new SFColorRGBA(this.zqi);
            }
            case 4: {
                return new SFColorRGBA(this.zqj);
            }
        }
        nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getName(), (String)("getPropertyValue() : Unknown PropertyID = " + n));
        assert (false);
        return null;
    }

    public void aaa(int n, Object object) {
        switch (n) {
            case 1: {
                this.afj(((Float)object).floatValue());
                break;
            }
            case 2: {
                this.afi(((Float)object).floatValue());
                break;
            }
            case 3: {
                this.aaf((SFColorRGBA)object);
                break;
            }
            case 4: {
                this.aam((SFColorRGBA)object);
                break;
            }
            default: {
                nhv.aav((int)4, (String)((Object)((Object)this)).getClass().getName(), (String)("getPropertyValue() : Unknown PropertyID = " + n));
                assert (false);
                break;
            }
        }
    }
}

