// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dvx
extends dvk
implements cgj {
    public static final int ztu = 1;
    public static final int ztv = 2;
    public static final int ztw = 3;
    public static final int ztx = 4;
    public static final int zty = 5;
    public static final int ztz = 6;
    public static final int zua = 7;
    public static final int zub = 8;
    public static final int zuc = 1;
    public static final int zud = 2;
    public static final int zue = 3;
    public static final int zuf = 4;
    public static final int zug = 5;
    protected SFColorRGBA zuh;
    protected float rvd;
    protected float rve;
    protected float zui = 1.0f;
    protected boolean zuj;
    protected boolean zuk;
    protected int zul = 1;
    protected boolean zum;
    private boolean zun = false;

    public dvx() {
        this.ObjectType = 33;
        this.zpf = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG;
        brk.aad(this.zpf);
        this.jve();
    }

    private void jve() {
        this.zul = 1;
        this.zui = 1.0f;
        this.rvd = 0.03f;
        this.rve = 0.98f;
        this.zuj = true;
        this.zuk = true;
        this.zuh = new SFColorRGBA(0.454f, 0.415f, 0.678f, 1.0f);
    }

    @Override
    public void initialize() {
        if (this.Initialized) {
            nhv.aav(5, this.getClass().getSimpleName(), "initialize() : Alread initialized.");
            return;
        }
        assert (this.MessageDelegator != null) : "MessageDelegator is null.";
        super.initialize();
        if (!this.zpe) {
            return;
        }
        if (SFDarkfallConfig.sam()) {
            if (net.bbr != null && SFDarkfallConfig.bpiz) {
                this.jvf();
            } else {
                nhv.aav(4, this.getClass().getName(), "initialize() : CameraObjectGUID = null. Gonna retry in Tick.");
            }
            return;
        }
        this.asf(net.bbr);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.zun) {
            if (net.bbr != null && SFDarkfallConfig.bpiz) {
                this.jvf();
            }
            return;
        }
        if (this.znf != 0) {
            this.jvh();
        }
    }

    private void jvf() {
        if (this.zun) {
            nhv.aav(4, this.getClass().getSimpleName(), "sendFogInitRequest() : Already sent Fog Init Request. <!>");
            return;
        }
        mig mig2 = (mig)this.MessageDelegator.aae(1794);
        mig2.coa(1);
        mig2.bjk(true);
        mig2.ayg(false);
        mig2.bmg(this.GUID);
        mig2.blu(this.GUID);
        mig2.aae(this.zuh);
        mig2.afl(this.rvd);
        mig2.afk(this.rve);
        mig2.afh(this.zui);
        mig2.atv(this.zuj);
        mig2.atw(this.zuk);
        mig2.cob(this.zul);
        mig2.atx(this.zum);
        if (this.zuj) {
            mig2.bgk(net.bbr);
            mig2.bmh(true);
        }
        this.znf = 0;
        this.MessageDelegator.aaa(mig2);
        this.zun = true;
    }

    @Override
    public void cleanUp() {
        if (this.MessageDelegator != null) {
            mig mig2 = (mig)this.MessageDelegator.aae(1794);
            mig2.bmg(this.GUID);
            mig2.coa(2);
            mig2.blu(this.GUID);
            this.MessageDelegator.aaa(mig2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1793: {
                this.aaa((fls)sFMessageBase);
                break;
            }
            case 12294: {
                this.aaa((get)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(get get2) {
        assert (!SFDarkfallConfig.sam());
        this.jvf();
    }

    private void asf(SFGUID sFGUID) {
        assert (sFGUID != null);
        gep gep2 = (gep)this.MessageDelegator.aap(12292, this.GUID, net.bowd);
        gep2.aake = 1;
        gep2.aakf = sFGUID;
        nhv.aav(0, "SFCameraManager", "sendObserverAddStatusObserverMessage() Sending ObserverAddStatusObserverMessage.");
        this.MessageDelegator.abd(gep2);
    }

    private void aaa(fls fls2) {
        int n = fls2.lbg();
        if ((n & 4) != 0) {
            this.aae(fls2.jvi());
        }
        if ((n & 0x40) != 0) {
            this.afh(fls2.jvl());
        }
        if ((n & 8) != 0) {
            this.afl(fls2.jvj());
        }
        if ((n & 0x10) != 0) {
            this.afk(fls2.jvk());
        }
        if ((n & 0x200) != 0) {
            this.cfe(fls2.lbh());
        }
        if ((n & 0x20) != 0) {
            this.atx(fls2.jvp());
        }
        if ((n & 4) != 0) {
            this.aae(fls2.jvi());
        }
        if ((n & 0x80) != 0) {
            this.atv(fls2.jvm());
        }
        if ((n & 0x100) != 0) {
            this.atw(fls2.jvn());
        }
        this.jvh();
    }

    protected void jvg() {
        haa haa2 = (haa)this.MessageDelegator.aap(8963, this.GUID, this.GUID);
        haa2.aae(this.zuh);
        haa2.afl(this.rvd);
        haa2.afk(this.rve);
        haa2.afh(this.zui);
        haa2.atv(this.zuj);
        haa2.atw(this.zuk);
        haa2.cfe(this.zul);
        haa2.atx(this.zum);
        this.MessageDelegator.abg(haa2);
    }

    private void jvh() {
        if (!this.Initialized) {
            return;
        }
        if (!this.zpe) {
            this.znf = 0;
            return;
        }
        if (!this.zun) {
            this.znf = 0;
            return;
        }
        mig mig2 = (mig)this.MessageDelegator.aae(1794);
        mig2.blu(this.GUID);
        mig2.bmg(this.GUID);
        if ((this.znf & 2) != 0) {
            mig2.coa(mig2.lbg() | 4);
            mig2.aae(this.zuh);
        }
        if ((this.znf & 4) != 0) {
            mig2.coa(mig2.lbg() | 8);
            mig2.afl(this.rvd);
        }
        if ((this.znf & 8) != 0) {
            mig2.coa(mig2.lbg() | 0x10);
            mig2.afk(this.rve);
        }
        if ((this.znf & 0x10) != 0) {
            mig2.coa(mig2.lbg() | 0x40);
            mig2.afh(this.zui);
        }
        if ((this.znf & 0x20) != 0) {
            mig2.coa(mig2.lbg() | 0x80);
            mig2.atv(this.zuj);
        }
        if ((this.znf & 0x40) != 0) {
            mig2.coa(mig2.lbg() | 0x100);
            mig2.atw(this.zuk);
        }
        if ((this.znf & 0x80) != 0) {
            mig2.coa(mig2.lbg() | 0x200);
            mig2.cob(this.zul);
        }
        if ((this.znf & 0x100) != 0) {
            mig2.coa(mig2.lbg() | 0x20);
            mig2.atx(this.zum);
        }
        if (this.zuj) {
            mig2.bgk(net.bbr);
            mig2.bmh(true);
        }
        this.MessageDelegator.aaa(mig2);
        if (this.rvd > 1.0f == this.rve > 1.0f && this.rvd >= this.rve) {
            nhv.aav(5, this.getClass().getSimpleName(), "sendLinearFogRequest() : FogStart is bigger than end. FogStart = " + this.rvd + ", FogEnd = " + this.rve);
        }
        this.znf = 0;
    }

    @Override
    public Object aqk(int n) {
        switch (n) {
            case 1: {
                return new SFColorRGBA(this.zuh);
            }
            case 2: {
                return new Float(this.rvd);
            }
            case 3: {
                return new Float(this.rve);
            }
            case 4: {
                return new Float(this.zui);
            }
            case 5: {
                return this.zuj;
            }
            case 6: {
                return this.zuk;
            }
            case 7: {
                return new Integer(this.zul);
            }
            case 8: {
                return this.zum;
            }
        }
        nhv.aav(4, this.getClass().getName(), "getPropertyValue() : Unknown PropertyID = " + n);
        assert (false);
        return null;
    }

    @Override
    public void aaa(int n, Object object) {
        switch (n) {
            case 1: {
                this.aae((SFColorRGBA)object);
                break;
            }
            case 2: {
                this.afl(((Float)object).floatValue());
                break;
            }
            case 3: {
                this.afk(((Float)object).floatValue());
                break;
            }
            case 4: {
                this.afh(((Float)object).floatValue());
                break;
            }
            case 5: {
                this.atv((Boolean)object);
                break;
            }
            case 6: {
                this.atw(((nek)object).rzh());
                break;
            }
            case 7: {
                this.cfe((Integer)object);
                break;
            }
            case 8: {
                this.atx((Boolean)object);
                break;
            }
            default: {
                nhv.aav(4, this.getClass().getName(), "setPropertyValue() : Unknown PropertyID = " + n);
                assert (false);
                break;
            }
        }
    }

    public SFColorRGBA jvi() {
        return this.zuh;
    }

    public void aae(SFColorRGBA sFColorRGBA) {
        this.zuh = sFColorRGBA;
        this.znf |= 2;
    }

    public float jvj() {
        return this.rvd;
    }

    public void afl(float f) {
        this.rvd = f;
        this.znf |= 4;
        this.jvq();
    }

    public float jvk() {
        return this.rve;
    }

    public void afk(float f) {
        this.rve = f;
        this.znf |= 8;
        this.jvq();
    }

    public float jvl() {
        return this.zui;
    }

    public void afh(float f) {
        this.zui = f;
        this.znf |= 0x10;
    }

    public boolean jvm() {
        return this.zuj;
    }

    public void atv(boolean bl) {
        this.zuj = bl;
        this.znf |= 0x20;
    }

    public boolean jvn() {
        return this.zuk;
    }

    public void atw(boolean bl) {
        this.zuk = bl;
        this.znf |= 0x40;
    }

    public int jvo() {
        return this.zul;
    }

    public void cfe(int n) {
        this.zul = n;
        this.znf |= 0x80;
    }

    public boolean jvp() {
        return this.zum;
    }

    public void atx(boolean bl) {
        this.zum = bl;
        this.znf |= 0x100;
    }

    private void jvq() {
        boolean bl;
        this.rvd = Math.max(this.rvd, 0.0f);
        this.rve = Math.max(this.rve, 0.0f);
        boolean bl2 = this.rvd > 1.0f;
        boolean bl3 = bl = this.rve > 1.0f;
        if (bl2 != bl) {
            return;
        }
        if (bl) {
            if (this.rvd < this.rve) {
                return;
            }
            this.rvd = this.rve - 1.0f;
            if (this.rvd <= 1.0f) {
                this.rvd = 0.0f;
            }
            return;
        }
        if (this.rvd < this.rve) {
            return;
        }
        float f = this.rvd - this.rve;
        this.rvd -= f;
        this.rvd -= 0.05f;
        this.rve += 0.05f;
        this.rvd = nhd.aax(this.rvd, 0.01f, 1.0f);
        this.rve = nhd.aax(this.rve, 0.01f, 1.0f);
        if (this.rvd >= this.rve) assert (false);
    }

    public static Float aaa(float f, float f2, float f3, float f4, float f5) {
        boolean bl;
        boolean bl2 = f > 1.0f;
        boolean bl3 = bl = f2 > 1.0f;
        if (bl2 == bl || f5 <= f4) {
            return null;
        }
        float f6 = f5 - f4;
        float f7 = bl2 ? f : f4 + f6 * f;
        float f8 = bl ? f2 : f4 + f6 * f2;
        float f9 = nhd.lerp(f7, f8, f3);
        if (bl) {
            return Float.valueOf(f9 > 1.0f ? f9 : 0.0f);
        }
        return Float.valueOf(nhd.aax((f9 - f4) / f6, 0.0f, 1.0f));
    }
}

