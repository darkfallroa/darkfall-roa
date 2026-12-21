// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;

public class esk
extends uj {
    private SFColorRGBA dDc = null;
    private SFColorRGBA dDd = null;
    private SFColorRGBA dDe = null;
    private SFColorRGBA dDf = null;
    private SFColorRGBA dDg = null;
    private float LerpFrequency = 0.0f;
    private SFColorRGBA dDh = null;
    private SFColorRGBA dDi = null;
    private SFColorRGBA dDj = null;
    private SFColorRGBA dDk = null;

    public esk() {
        this.ObjectType = 69;
        ejd.c(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_LIGHT_MANAGER);
        this.dDc = new SFColorRGBA(0.5f, 0.5f, 0.5f);
        this.dDd = new SFColorRGBA(1.0f, 0.0f, 0.0f);
        this.dDe = new SFColorRGBA(0.0f, 1.0f, 0.0f);
        this.dDg = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f);
        this.dDf = new SFColorRGBA(0.0f, 0.0f, 0.0f, 1.0f);
        this.LerpFrequency = 0.2f;
    }

    public SFColorRGBA ady() {
        return this.dDc;
    }

    public void v(SFColorRGBA sFColorRGBA) {
        this.dDc = sFColorRGBA;
        if (this.dDc != null) {
            this.ge |= 2;
        }
    }

    public SFColorRGBA adz() {
        return this.dDd;
    }

    public void w(SFColorRGBA sFColorRGBA) {
        this.dDd = sFColorRGBA;
        if (this.dDd != null) {
            this.ge |= 4;
        }
    }

    public SFColorRGBA adA() {
        return this.dDe;
    }

    public void x(SFColorRGBA sFColorRGBA) {
        this.dDe = sFColorRGBA;
        if (this.dDe != null) {
            this.ge |= 8;
        }
    }

    public SFColorRGBA adB() {
        return this.dDf;
    }

    public void y(SFColorRGBA sFColorRGBA) {
        this.dDf = sFColorRGBA;
        if (this.dDf != null) {
            this.ge |= 0x10;
        }
    }

    public SFColorRGBA adC() {
        return this.dDg;
    }

    public void z(SFColorRGBA sFColorRGBA) {
        this.dDg = sFColorRGBA;
        if (this.dDg != null) {
            this.ge |= 0x20;
        }
    }

    public float getLerpFrequency() {
        return this.LerpFrequency;
    }

    public void setLerpFrequency(float f2) {
        this.LerpFrequency = f2;
        this.ge |= 0x40;
    }

    public SFColorRGBA adD() {
        return this.dDh;
    }

    public void A(SFColorRGBA sFColorRGBA) {
        this.dDh = sFColorRGBA;
        if (this.dDh != null) {
            this.ge |= 0x80;
        }
    }

    public SFColorRGBA adE() {
        return this.dDi;
    }

    public void B(SFColorRGBA sFColorRGBA) {
        this.dDi = sFColorRGBA;
        if (this.dDi != null) {
            this.ge |= 0x100;
        }
    }

    public SFColorRGBA adF() {
        return this.dDj;
    }

    public void C(SFColorRGBA sFColorRGBA) {
        this.dDj = sFColorRGBA;
        if (this.dDj != null) {
            this.ge |= 0x200;
        }
    }

    public SFColorRGBA adG() {
        return this.dDk;
    }

    public void D(SFColorRGBA sFColorRGBA) {
        this.dDk = sFColorRGBA;
        if (this.dDk != null) {
            this.ge |= 0x400;
        }
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.aHX();
            this.Initialized = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1539: {
                this.a((cgj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(cgj cgj2) {
        int n2 = cgj2.adx();
        if (n2 <= 0) {
            dkh.c(5, "SFLightManagerSetupObject", "handleLightManagerSetupMessage() LightManagerSetupRequestType is invalid.");
            return;
        }
        if ((n2 & cgj.dCR) > 0) {
            this.v(cgj2.ady());
        }
        if ((n2 & cgj.dCS) > 0) {
            this.w(cgj2.adz());
        }
        if ((n2 & cgj.dCT) > 0) {
            this.x(cgj2.adA());
        }
        if ((n2 & cgj.dCU) > 0) {
            this.y(cgj2.adB());
        }
        if ((n2 & cgj.dCV) > 0) {
            this.z(cgj2.adC());
        }
        if ((n2 & cgj.dCW) > 0) {
            this.setLerpFrequency(cgj2.getLerpFrequency());
        }
        if ((n2 & cgj.dCX) > 0) {
            this.A(cgj2.adD());
        }
        if ((n2 & cgj.dCY) > 0) {
            this.B(cgj2.adE());
        }
        if ((n2 & cgj.dCZ) > 0) {
            this.C(cgj2.adF());
        }
        if ((n2 & cgj.dDa) > 0) {
            this.D(cgj2.adG());
        }
    }

    @Override
    public void a(enm[] enmArray, boolean bl2) {
        for (int i2 = 0; i2 < enmArray.length; ++i2) {
            this.b(enmArray[i2]);
        }
        if (bl2) {
            this.aHX();
        }
    }

    protected void b(enm enm2) {
        switch (enm2.tj) {
            case 1: {
                this.v(((vk)enm2).TY);
                break;
            }
            case 2: {
                this.w(((vk)enm2).TY);
                break;
            }
            case 3: {
                this.x(((vk)enm2).TY);
                break;
            }
            case 4: {
                this.y(((vk)enm2).TY);
                break;
            }
            case 5: {
                this.z(((vk)enm2).TY);
                break;
            }
            case 6: {
                this.setLerpFrequency(((fmq)enm2).ake);
                break;
            }
            case 7: {
                this.A(((vk)enm2).TY);
                break;
            }
            case 8: {
                this.B(((vk)enm2).TY);
                break;
            }
            case 9: {
                this.C(((vk)enm2).TY);
                break;
            }
            case 10: {
                this.D(((vk)enm2).TY);
                break;
            }
            default: {
                dkh.c(5, "SFLightManagerSetupObject", "handlePropertyUpdate() Invalid PropertyID provided: " + enm2.tj);
                assert (false);
                break;
            }
        }
    }

    private void aHX() {
        if (this.ServerObject & !hip.iep) {
            return;
        }
        kyj kyj2 = (kyj)this.MessageDelegator.ef(1540);
        kyj2.i(this.GUID);
        kyj2.gh(this.GUID);
        if ((this.ge & 4) > 0) {
            kyj2.lr(kyj2.adx() | kyj.dCR);
            kyj2.v(this.dDc);
        }
        if ((this.ge & 4) > 0) {
            kyj2.lr(kyj2.adx() | kyj.dCS);
            kyj2.w(this.dDd);
        }
        if ((this.ge & 8) > 0) {
            kyj2.lr(kyj2.adx() | kyj.dCT);
            kyj2.x(this.dDe);
        }
        if ((this.ge & 0x10) > 0) {
            kyj2.lr(kyj2.adx() | kyj.dCU);
            kyj2.y(this.dDf);
        }
        if ((this.ge & 0x20) > 0) {
            kyj2.lr(kyj2.adx() | kyj.dCV);
            kyj2.z(this.dDg);
        }
        if ((this.ge & 0x40) > 0) {
            kyj2.lr(kyj2.adx() | kyj.dCW);
            kyj2.setLerpFrequency(this.LerpFrequency);
        }
        if ((this.ge & 0x80) > 0) {
            kyj2.lr(kyj2.adx() | kyj.dCX);
            kyj2.A(this.dDh);
        }
        if ((this.ge & 0x100) > 0) {
            kyj2.lr(kyj2.adx() | kyj.dCY);
            kyj2.B(this.dDi);
        }
        if ((this.ge & 0x200) > 0) {
            kyj2.lr(kyj2.adx() | kyj.dCZ);
            kyj2.C(this.dDj);
        }
        if ((this.ge & 0x400) > 0) {
            kyj2.lr(kyj2.adx() | kyj.dDa);
            kyj2.D(this.dDk);
        }
        this.MessageDelegator.a(kyj2);
    }
}

