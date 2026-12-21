// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class izm
extends dt
implements lct {
    public static final int jqy = 1;
    public static final int jqz = 2;
    public static final int jqA = 3;
    public static final int jqB = 4;
    public static final int jqC = 5;
    public static final int jqD = 6;
    public static final int jqE = 7;
    public static final int jqF = 8;
    public static final int jqG = 1;
    public static final int jqH = 2;
    public static final int jqI = 3;
    public static final int jqJ = 4;
    public static final int jqK = 5;
    protected SFColorRGBA dex;
    protected float aNF;
    protected float aNG;
    protected float dey = 1.0f;
    protected boolean dez;
    protected boolean deA;
    protected int dML = 1;
    protected boolean aNH;
    private boolean jqL = false;

    public izm() {
        this.ObjectType = 33;
        this.gg = SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_FOG;
        ejd.c(this.gg);
        this.bMI();
    }

    private void bMI() {
        this.dML = 1;
        this.dey = 1.0f;
        this.aNF = 0.03f;
        this.aNG = 0.98f;
        this.dez = true;
        this.deA = true;
        this.dex = new SFColorRGBA(0.454f, 0.415f, 0.678f, 1.0f);
    }

    @Override
    public void initialize() {
        if (this.Initialized) {
            dkh.c(5, this.getClass().getSimpleName(), "initialize() : Alread initialized.");
            return;
        }
        assert (this.MessageDelegator != null) : "MessageDelegator is null.";
        super.initialize();
        if (!this.gf) {
            return;
        }
        if (hip.bqE()) {
            if (bvd.cyr != null && hip.idj) {
                this.bMJ();
            } else {
                dkh.c(4, this.getClass().getName(), "initialize() : CameraObjectGUID = null. Gonna retry in Tick.");
            }
            return;
        }
        this.dY(bvd.cyr);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.jqL) {
            if (bvd.cyr != null && hip.idj) {
                this.bMJ();
            }
            return;
        }
        if (this.ge != 0) {
            this.bMK();
        }
    }

    private void bMJ() {
        if (this.jqL) {
            dkh.c(4, this.getClass().getSimpleName(), "sendFogInitRequest() : Already sent Fog Init Request. <!>");
            return;
        }
        bxs bxs2 = (bxs)this.MessageDelegator.ef(1794);
        bxs2.kd(1);
        bxs2.ey(true);
        bxs2.b(false);
        bxs2.nf(this.GUID);
        bxs2.i(this.GUID);
        bxs2.t(this.dex);
        bxs2.bu(this.aNF);
        bxs2.bv(this.aNG);
        bxs2.dp(this.dey);
        bxs2.dR(this.dez);
        bxs2.dS(this.deA);
        bxs2.ke(this.dML);
        bxs2.bq(this.aNH);
        if (this.dez) {
            bxs2.ba(bvd.cyr);
            bxs2.dT(true);
        }
        this.ge = 0;
        this.MessageDelegator.a(bxs2);
        this.jqL = true;
    }

    @Override
    public void cleanUp() {
        if (this.MessageDelegator != null) {
            bxs bxs2 = (bxs)this.MessageDelegator.ef(1794);
            bxs2.nf(this.GUID);
            bxs2.kd(2);
            bxs2.i(this.GUID);
            this.MessageDelegator.a(bxs2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1793: {
                this.a((gce)sFMessageBase);
                break;
            }
            case 12294: {
                this.a((kae)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(kae kae2) {
        assert (!hip.bqE());
        this.bMJ();
    }

    private void dY(SFGUID sFGUID) {
        assert (sFGUID != null);
        kz kz2 = (kz)this.MessageDelegator.a(12292, this.GUID, bvd.cUM);
        kz2.ri = 1;
        kz2.rj = sFGUID;
        dkh.c(0, "SFCameraManager", "sendObserverAddStatusObserverMessage() Sending ObserverAddStatusObserverMessage.");
        this.MessageDelegator.w(kz2);
    }

    private void a(gce gce2) {
        int n2 = gce2.YK();
        if ((n2 & 4) != 0) {
            this.t(gce2.YM());
        }
        if ((n2 & 0x40) != 0) {
            this.dp(gce2.YH());
        }
        if ((n2 & 8) != 0) {
            this.bu(gce2.Bg());
        }
        if ((n2 & 0x10) != 0) {
            this.bv(gce2.Bh());
        }
        if ((n2 & 0x200) != 0) {
            this.lI(gce2.YL());
        }
        if ((n2 & 0x20) != 0) {
            this.bq(gce2.Bi());
        }
        if ((n2 & 4) != 0) {
            this.t(gce2.YM());
        }
        if ((n2 & 0x80) != 0) {
            this.dR(gce2.YI());
        }
        if ((n2 & 0x100) != 0) {
            this.dS(gce2.YJ());
        }
        this.bMK();
    }

    protected void nT() {
        cmk cmk2 = (cmk)this.MessageDelegator.a(8963, this.GUID, this.GUID);
        cmk2.t(this.dex);
        cmk2.bu(this.aNF);
        cmk2.bv(this.aNG);
        cmk2.dp(this.dey);
        cmk2.dR(this.dez);
        cmk2.dS(this.deA);
        cmk2.lI(this.dML);
        cmk2.bq(this.aNH);
        this.MessageDelegator.y(cmk2);
    }

    private void bMK() {
        if (!this.Initialized) {
            return;
        }
        if (!this.gf) {
            this.ge = 0;
            return;
        }
        if (!this.jqL) {
            this.ge = 0;
            return;
        }
        bxs bxs2 = (bxs)this.MessageDelegator.ef(1794);
        bxs2.i(this.GUID);
        bxs2.nf(this.GUID);
        if ((this.ge & 2) != 0) {
            bxs2.kd(bxs2.YK() | 4);
            bxs2.t(this.dex);
        }
        if ((this.ge & 4) != 0) {
            bxs2.kd(bxs2.YK() | 8);
            bxs2.bu(this.aNF);
        }
        if ((this.ge & 8) != 0) {
            bxs2.kd(bxs2.YK() | 0x10);
            bxs2.bv(this.aNG);
        }
        if ((this.ge & 0x10) != 0) {
            bxs2.kd(bxs2.YK() | 0x40);
            bxs2.dp(this.dey);
        }
        if ((this.ge & 0x20) != 0) {
            bxs2.kd(bxs2.YK() | 0x80);
            bxs2.dR(this.dez);
        }
        if ((this.ge & 0x40) != 0) {
            bxs2.kd(bxs2.YK() | 0x100);
            bxs2.dS(this.deA);
        }
        if ((this.ge & 0x80) != 0) {
            bxs2.kd(bxs2.YK() | 0x200);
            bxs2.ke(this.dML);
        }
        if ((this.ge & 0x100) != 0) {
            bxs2.kd(bxs2.YK() | 0x20);
            bxs2.bq(this.aNH);
        }
        if (this.dez) {
            bxs2.ba(bvd.cyr);
            bxs2.dT(true);
        }
        this.MessageDelegator.a(bxs2);
        if (this.aNF >= this.aNG) {
            dkh.c(5, this.getClass().getSimpleName(), "sendLinearFogRequest() : FogStart is bigger than end. FogStart = " + this.aNF + ", FogEnd = " + this.aNG);
        }
        this.ge = 0;
    }

    @Override
    public Object C(int n2) {
        switch (n2) {
            case 1: {
                return new SFColorRGBA(this.dex);
            }
            case 2: {
                return new Float(this.aNF);
            }
            case 3: {
                return new Float(this.aNG);
            }
            case 4: {
                return new Float(this.dey);
            }
            case 5: {
                return this.dez;
            }
            case 6: {
                return this.deA;
            }
            case 7: {
                return new Integer(this.dML);
            }
            case 8: {
                return this.aNH;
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
                this.t((SFColorRGBA)object);
                break;
            }
            case 2: {
                this.bu(((Float)object).floatValue());
                break;
            }
            case 3: {
                this.bv(((Float)object).floatValue());
                break;
            }
            case 4: {
                this.dp(((Float)object).floatValue());
                break;
            }
            case 5: {
                this.dR((Boolean)object);
                break;
            }
            case 6: {
                this.dS(((hnz)object).booleanValue());
                break;
            }
            case 7: {
                this.lI((Integer)object);
                break;
            }
            case 8: {
                this.bq(((hnz)object).booleanValue());
                break;
            }
            default: {
                dkh.c(4, this.getClass().getName(), "setPropertyValue() : Unknown PropertyID = " + n2);
                assert (false);
                break;
            }
        }
    }

    public SFColorRGBA YM() {
        return this.dex;
    }

    public void t(SFColorRGBA sFColorRGBA) {
        this.dex = sFColorRGBA;
        this.ge |= 2;
    }

    public float Bg() {
        return this.aNF;
    }

    public void bu(float f2) {
        this.aNF = f2;
        this.ge |= 4;
        this.bML();
    }

    public float Bh() {
        return this.aNG;
    }

    public void bv(float f2) {
        this.aNG = f2;
        this.ge |= 8;
        this.bML();
    }

    public float YH() {
        return this.dey;
    }

    public void dp(float f2) {
        this.dey = f2;
        this.ge |= 0x10;
    }

    public boolean YI() {
        return this.dez;
    }

    public void dR(boolean bl2) {
        this.dez = bl2;
        this.ge |= 0x20;
    }

    public boolean YJ() {
        return this.deA;
    }

    public void dS(boolean bl2) {
        this.deA = bl2;
        this.ge |= 0x40;
    }

    public int ahf() {
        return this.dML;
    }

    public void lI(int n2) {
        this.dML = n2;
        this.ge |= 0x80;
    }

    public boolean Bi() {
        return this.aNH;
    }

    public void bq(boolean bl2) {
        this.aNH = bl2;
        this.ge |= 0x100;
    }

    private void bML() {
        this.aNF = izc.r(this.aNF, 0.0f, 1.0f);
        this.aNG = izc.r(this.aNG, 0.0f, 1.0f);
        if (this.aNF < this.aNG) {
            return;
        }
        float f2 = this.aNF - this.aNG;
        this.aNF -= f2;
        this.aNF -= 0.05f;
        this.aNG += 0.05f;
        this.aNF = izc.r(this.aNF, 0.01f, 1.0f);
        this.aNG = izc.r(this.aNG, 0.01f, 1.0f);
        if (this.aNF >= this.aNG) assert (false);
    }
}

