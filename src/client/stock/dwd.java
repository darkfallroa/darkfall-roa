// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFVector3;

public class dwd
extends dwf {
    protected static final int zvi = 7;
    protected SFVector3 Direction = new SFVector3();

    public dwd() {
        this.ObjectType = 10;
    }

    public SFVector3 jho() {
        return this.Direction;
    }

    public void agl(SFVector3 sFVector3) {
        this.Direction = sFVector3;
        this.znf |= 0x80;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            mij mij2 = (mij)this.MessageDelegator.aae(1537);
            mij2.bjk(false);
            mij2.aid(new SFVector3(this.zvz.R, this.zvz.G, this.zvz.B));
            mij2.aie(new SFVector3(this.zwa.R, this.zwa.G, this.zwa.B));
            mij2.aif(new SFVector3(this.zwb.R, this.zwb.G, this.zwb.B));
            mij2.agl(this.Direction);
            mij2.bhx(this.ple);
            mij2.blu(this.GUID);
            mij2.dqc(mij.bkwv);
            if (this.ple != null) {
                mij2.ayg(false);
            } else {
                mij2.ayg(true);
            }
            this.MessageDelegator.aaa(mij2);
            this.Initialized = true;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 1537) {
            this.aaa((fyy)sFMessageBase);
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
    public void cleanUp() {
        mim mim2 = (mim)this.MessageDelegator.aae(1538);
        mim2.dqd(8193);
        mim2.bhx(this.ple);
        mim2.blu(this.GUID);
        mim2.setOn(false);
        this.MessageDelegator.aaa(mim2);
        nhv.aav(4, "SFDirectionalLightObject", "cleanUp() Setting light OFF. NOT DELETED!");
    }

    protected void jvy() {
        mim mim2 = (mim)this.MessageDelegator.aae(1538);
        mim2.dqd(1);
        mim2.bhx(this.ple);
        mim2.blu(this.GUID);
        mim2.bjk(false);
        this.aaa(mim2);
        if ((this.znf & 0x80) != 0) {
            mim2.dqd(mim2.rek() | 0x40);
            mim2.agl(this.Direction);
        }
        nhv.aav(0, "SFDirectionalLightObject", "sendLightModifyRequest() Sending LightModifyRequest.");
        this.MessageDelegator.aaa(mim2);
        this.znf = 0;
    }

    @Override
    protected void jvg() {
        gzr gzr2 = (gzr)this.MessageDelegator.aap(8961, this.GUID, this.GUID);
        gzr2.agl(this.Direction);
        this.MessageDelegator.abg(gzr2);
    }

    private void aaa(fyy fyy2) {
        int n = fyy2.lgb();
        if ((n & 1) != 0) {
            if ((8 & n) != 0) {
                this.aaa(fyy2.jwn());
            }
            if ((0x10 & n) != 0) {
                this.aab(fyy2.jwj());
            }
            if ((0x20 & n) != 0) {
                this.aac(fyy2.jwk());
            }
            if ((0x40 & n) != 0) {
                this.agl(fyy2.jho());
            }
        }
        this.jvy();
    }
}

