// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFVector3;

public class dwi
extends dwg {
    private static final int zww = 1;
    private static final int zwx = 2;
    private static final int zwy = 3;
    protected SFVector3 Direction = new SFVector3(0.0f, 1.0f, 0.0f);
    protected float zwz = 0.5f;
    protected float zxa = 0.7853982f;

    public dwi() {
        this.ObjectType = 9;
    }

    public SFVector3 jho() {
        return this.Direction;
    }

    public void agl(SFVector3 sFVector3) {
        this.Direction = sFVector3;
        this.znf |= 2;
    }

    public float jwr() {
        return this.zwz;
    }

    public void apy(float f) {
        this.zwz = f;
        this.znf |= 4;
    }

    public float jws() {
        return this.zxa;
    }

    public void apz(float f) {
        this.zxa = f;
        this.znf |= 8;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            mij mij2 = (mij)this.MessageDelegator.aae(1537);
            mij2.bjk(true);
            if (this.ple != null) {
                mij2.ayg(false);
            } else {
                mij2.ayg(true);
            }
            mij2.bhx(this.ple);
            mij2.blu(this.GUID);
            mij2.dqc(mij.bkwt);
            mij2.aid(new SFVector3(this.zvz.R, this.zvz.G, this.zvz.B));
            mij2.aie(new SFVector3(this.zwa.R, this.zwa.G, this.zwa.B));
            mij2.aif(new SFVector3(this.zwb.R, this.zwb.G, this.zwb.B));
            mij2.agm(this.zwj);
            mij2.setRange(this.Range);
            mij2.apx(this.zwk);
            mij2.setPosition(this.Position);
            mij2.agl(this.Direction);
            mij2.apy(this.zwz);
            mij2.apz(this.zxa);
            this.MessageDelegator.aaa(mij2);
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        mim mim2 = (mim)this.MessageDelegator.aae(1538);
        mim2.dqd(8194);
        mim2.bhx(this.ple);
        mim2.blu(this.GUID);
        mim2.setOn(false);
        this.MessageDelegator.aaa(mim2);
        nhv.aav(4, "SFSpotLightObject", "cleanUp() Setting light OFF. NOT DELETED!");
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 1537) {
            this.aab((fyy)sFMessageBase);
        } else {
            super.receiveMessage(sFMessageBase);
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 1536) {
            this.bdt(sFResponseBase.gau());
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    @Override
    protected void aab(fyy fyy2) {
        int n = fyy2.lgb();
        if ((n & 4) != 0) {
            if ((8 & n) != 0) {
                this.aaa(fyy2.jwn());
            }
            if ((0x10 & n) != 0) {
                this.aab(fyy2.jwj());
            }
            if ((0x20 & n) != 0) {
                this.aac(fyy2.jwk());
            }
            if ((0x200 & n) != 0) {
                this.agm(fyy2.jwo());
            }
            if ((0x400 & n) != 0) {
                this.apx(fyy2.jwp());
            }
            if ((0x80 & n) != 0) {
                this.setPosition(fyy2.getPosition());
            }
            if ((0x100 & n) != 0) {
                this.setRange(fyy2.getRange());
            }
            if ((0x40 & n) != 0) {
                this.agl(fyy2.jho());
            }
            if ((0x1000 & n) != 0) {
                this.apz(fyy2.jws());
            }
            if ((0x800 & n) != 0) {
                this.apy(fyy2.jwr());
            }
        }
        this.jvy();
    }

    @Override
    protected void jvg() {
        hae hae2 = (hae)this.MessageDelegator.aap(8967, this.GUID, this.GUID);
        hae2.agl(this.Direction);
        hae2.apy(this.zwz);
        hae2.apz(this.zxa);
        this.MessageDelegator.abg(hae2);
    }

    @Override
    protected void jvy() {
        mim mim2 = (mim)this.MessageDelegator.aae(1538);
        mim2.dqd(2);
        mim2.bhx(this.ple);
        mim2.blu(this.GUID);
        mim2.bjk(false);
        this.aaa(mim2);
        if ((this.znf & 2) != 0) {
            mim2.dqd(mim2.rek() | 0x40);
            mim2.agl(this.Direction);
        }
        if ((this.znf & 4) != 0) {
            mim2.dqd(mim2.rek() | 0x800);
            mim2.apy(this.zwz);
        }
        if ((this.znf & 8) != 0) {
            mim2.dqd(mim2.rek() | 0x1000);
            mim2.apz(this.zxa);
        }
        nhv.aav(0, "SFSpotLightObject", "sendLightModifyRequest() Sending LightModifyRequest.");
        this.MessageDelegator.aaa(mim2);
        this.znf = 0;
    }
}

