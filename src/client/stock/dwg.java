// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFVector3;

public class dwg
extends dwf
implements bbj {
    protected static final int zwf = 7;
    protected static final int zwg = 8;
    protected static final int zwh = 9;
    protected static final int zwi = 10;
    protected SFVector3 Position = new SFVector3();
    protected SFVector3 zwj = new SFVector3();
    protected float Range = 500.0f;
    protected float zwk = 1.0f;

    public dwg() {
        this.ObjectType = 8;
    }

    @Override
    public SFVector3 getPosition() {
        return this.Position;
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        this.znf |= 0x80;
    }

    public SFVector3 jwo() {
        return this.zwj;
    }

    public void agm(SFVector3 sFVector3) {
        this.zwj = sFVector3;
        this.znf |= 0x100;
    }

    public float getRange() {
        return this.Range;
    }

    public void setRange(float f) {
        this.Range = f;
        this.znf |= 0x200;
    }

    public float jwp() {
        return this.zwk;
    }

    public void apx(float f) {
        this.zwk = f;
        this.znf |= 0x400;
    }

    @Override
    public SFVector3 cob() {
        return null;
    }

    @Override
    public void aab(SFVector3 sFVector3) {
    }

    @Override
    public nir getRotation() {
        return null;
    }

    @Override
    public void setRotation(nir nir2) {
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
            mij2.dqc(mij.bkwu);
            mij2.aid(new SFVector3(this.zvz.R, this.zvz.G, this.zvz.B));
            mij2.aie(new SFVector3(this.zwa.R, this.zwa.G, this.zwa.B));
            mij2.aif(new SFVector3(this.zwb.R, this.zwb.G, this.zwb.B));
            mij2.setOn(this.zwd);
            mij2.agm(this.zwj);
            mij2.setRange(this.Range);
            mij2.apx(this.zwk);
            mij2.setPosition(this.Position);
            this.MessageDelegator.aaa(mij2);
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        mim mim2 = (mim)this.MessageDelegator.aae(1538);
        mim2.dqd(8196);
        mim2.bhx(this.ple);
        mim2.blu(this.GUID);
        mim2.setOn(false);
        this.MessageDelegator.aaa(mim2);
        nhv.aav(4, this.getClass().getName(), "CleanUp() called.  Set Light OFF. NOT DELETED!");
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
        }
        this.jvy();
    }

    @Override
    protected void jvg() {
        had had2 = (had)this.MessageDelegator.aap(8966, this.GUID, this.GUID);
        had2.setPosition(this.Position);
        had2.agm(this.zwj);
        had2.setRange(this.Range);
        had2.apx(this.zwk);
        this.MessageDelegator.abg(had2);
    }

    @Override
    protected void aaa(mim mim2) {
        super.aaa(mim2);
        if ((this.znf & 0x80) != 0) {
            mim2.dqd(mim2.rek() | 0x80);
            mim2.setPosition(this.Position);
        }
        if ((this.znf & 0x100) != 0) {
            mim2.dqd(mim2.rek() | 0x200);
            mim2.agm(this.zwj);
        }
        if ((this.znf & 0x200) != 0) {
            mim2.dqd(mim2.rek() | 0x100);
            mim2.setRange(this.Range);
        }
        if ((this.znf & 0x400) != 0) {
            mim2.dqd(mim2.rek() | 0x400);
            mim2.apx(this.zwk);
        }
    }

    protected void jvy() {
        mim mim2 = (mim)this.MessageDelegator.aae(1538);
        mim2.dqd(4);
        mim2.bhx(this.ple);
        mim2.blu(this.GUID);
        mim2.bjk(false);
        this.aaa(mim2);
        this.MessageDelegator.aaa(mim2);
        this.znf = 0;
    }
}

