// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;

public class dwe
extends dwf {
    private SFColorRGBA zvj = null;
    private SFColorRGBA zvk = null;
    private SFColorRGBA zvl = null;
    private SFColorRGBA zvm = null;
    private SFColorRGBA zvn = null;
    private float LerpFrequency = 0.0f;
    private SFColorRGBA zvo = null;
    private SFColorRGBA zvp = null;
    private SFColorRGBA zvq = null;
    private SFColorRGBA zvr = null;

    public dwe() {
        this.ObjectType = 69;
        brk.aad(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_LIGHT_MANAGER);
        this.zvj = new SFColorRGBA(0.5f, 0.5f, 0.5f);
        this.zvk = new SFColorRGBA(1.0f, 0.0f, 0.0f);
        this.zvl = new SFColorRGBA(0.0f, 1.0f, 0.0f);
        this.zvn = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f);
        this.zvm = new SFColorRGBA(0.0f, 0.0f, 0.0f, 1.0f);
        this.LerpFrequency = 0.2f;
    }

    public SFColorRGBA jvz() {
        return this.zvj;
    }

    public void aap(SFColorRGBA sFColorRGBA) {
        this.zvj = sFColorRGBA;
        if (this.zvj != null) {
            this.znf |= 2;
        }
    }

    public SFColorRGBA jwa() {
        return this.zvk;
    }

    public void aaq(SFColorRGBA sFColorRGBA) {
        this.zvk = sFColorRGBA;
        if (this.zvk != null) {
            this.znf |= 4;
        }
    }

    public SFColorRGBA jwb() {
        return this.zvl;
    }

    public void aar(SFColorRGBA sFColorRGBA) {
        this.zvl = sFColorRGBA;
        if (this.zvl != null) {
            this.znf |= 8;
        }
    }

    public SFColorRGBA jwc() {
        return this.zvm;
    }

    public void aas(SFColorRGBA sFColorRGBA) {
        this.zvm = sFColorRGBA;
        if (this.zvm != null) {
            this.znf |= 0x10;
        }
    }

    public SFColorRGBA jwd() {
        return this.zvn;
    }

    public void aat(SFColorRGBA sFColorRGBA) {
        this.zvn = sFColorRGBA;
        if (this.zvn != null) {
            this.znf |= 0x20;
        }
    }

    public float getLerpFrequency() {
        return this.LerpFrequency;
    }

    public void setLerpFrequency(float f) {
        this.LerpFrequency = f;
        this.znf |= 0x40;
    }

    public SFColorRGBA jwe() {
        return this.zvo;
    }

    public void aau(SFColorRGBA sFColorRGBA) {
        this.zvo = sFColorRGBA;
        if (this.zvo != null) {
            this.znf |= 0x80;
        }
    }

    public SFColorRGBA jwf() {
        return this.zvp;
    }

    public void aav(SFColorRGBA sFColorRGBA) {
        this.zvp = sFColorRGBA;
        if (this.zvp != null) {
            this.znf |= 0x100;
        }
    }

    public SFColorRGBA jwg() {
        return this.zvq;
    }

    public void aaw(SFColorRGBA sFColorRGBA) {
        this.zvq = sFColorRGBA;
        if (this.zvq != null) {
            this.znf |= 0x200;
        }
    }

    public SFColorRGBA jwh() {
        return this.zvr;
    }

    public void aax(SFColorRGBA sFColorRGBA) {
        this.zvr = sFColorRGBA;
        if (this.zvr != null) {
            this.znf |= 0x400;
        }
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.jwi();
            this.Initialized = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1539: {
                this.aaa((fyv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fyv fyv2) {
        int n = fyv2.lfz();
        if (n <= 0) {
            nhv.aav(5, "SFLightManagerSetupObject", "handleLightManagerSetupMessage() LightManagerSetupRequestType is invalid.");
            return;
        }
        if ((n & fyv.ainy) > 0) {
            this.aap(fyv2.jvz());
        }
        if ((n & fyv.ainz) > 0) {
            this.aaq(fyv2.jwa());
        }
        if ((n & fyv.aioa) > 0) {
            this.aar(fyv2.jwb());
        }
        if ((n & fyv.aiob) > 0) {
            this.aas(fyv2.jwc());
        }
        if ((n & fyv.aioc) > 0) {
            this.aat(fyv2.jwd());
        }
        if ((n & fyv.aiod) > 0) {
            this.setLerpFrequency(fyv2.getLerpFrequency());
        }
        if ((n & fyv.aioe) > 0) {
            this.aau(fyv2.jwe());
        }
        if ((n & fyv.aiof) > 0) {
            this.aav(fyv2.jwf());
        }
        if ((n & fyv.aiog) > 0) {
            this.aaw(fyv2.jwg());
        }
        if ((n & fyv.aioh) > 0) {
            this.aax(fyv2.jwh());
        }
    }

    @Override
    public void aaa(asq[] asqArray, boolean bl) {
        for (int i = 0; i < asqArray.length; ++i) {
            this.aaa(asqArray[i]);
        }
        if (bl) {
            this.jwi();
        }
    }

    protected void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 1: {
                this.aap(((asi)asq2).glo);
                break;
            }
            case 2: {
                this.aaq(((asi)asq2).glo);
                break;
            }
            case 3: {
                this.aar(((asi)asq2).glo);
                break;
            }
            case 4: {
                this.aas(((asi)asq2).glo);
                break;
            }
            case 5: {
                this.aat(((asi)asq2).glo);
                break;
            }
            case 6: {
                this.setLerpFrequency(((ask)asq2).cxp);
                break;
            }
            case 7: {
                this.aau(((asi)asq2).glo);
                break;
            }
            case 8: {
                this.aav(((asi)asq2).glo);
                break;
            }
            case 9: {
                this.aaw(((asi)asq2).glo);
                break;
            }
            case 10: {
                this.aax(((asi)asq2).glo);
                break;
            }
            default: {
                nhv.aav(5, "SFLightManagerSetupObject", "handlePropertyUpdate() Invalid PropertyID provided: " + asq2.dhv);
                assert (false);
                break;
            }
        }
    }

    private void jwi() {
        if (this.ServerObject & !SFDarkfallConfig.bpli) {
            return;
        }
        mik mik2 = (mik)this.MessageDelegator.aae(1540);
        mik2.blu(this.GUID);
        mik2.bhx(this.GUID);
        if ((this.znf & 4) > 0) {
            mik2.cpr(mik2.lfz() | mik.ainy);
            mik2.aap(this.zvj);
        }
        if ((this.znf & 4) > 0) {
            mik2.cpr(mik2.lfz() | mik.ainz);
            mik2.aaq(this.zvk);
        }
        if ((this.znf & 8) > 0) {
            mik2.cpr(mik2.lfz() | mik.aioa);
            mik2.aar(this.zvl);
        }
        if ((this.znf & 0x10) > 0) {
            mik2.cpr(mik2.lfz() | mik.aiob);
            mik2.aas(this.zvm);
        }
        if ((this.znf & 0x20) > 0) {
            mik2.cpr(mik2.lfz() | mik.aioc);
            mik2.aat(this.zvn);
        }
        if ((this.znf & 0x40) > 0) {
            mik2.cpr(mik2.lfz() | mik.aiod);
            mik2.setLerpFrequency(this.LerpFrequency);
        }
        if ((this.znf & 0x80) > 0) {
            mik2.cpr(mik2.lfz() | mik.aioe);
            mik2.aau(this.zvo);
        }
        if ((this.znf & 0x100) > 0) {
            mik2.cpr(mik2.lfz() | mik.aiof);
            mik2.aav(this.zvp);
        }
        if ((this.znf & 0x200) > 0) {
            mik2.cpr(mik2.lfz() | mik.aiog);
            mik2.aaw(this.zvq);
        }
        if ((this.znf & 0x400) > 0) {
            mik2.cpr(mik2.lfz() | mik.aioh);
            mik2.aax(this.zvr);
        }
        this.MessageDelegator.aaa(mik2);
    }
}

