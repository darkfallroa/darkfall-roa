// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColor;
import spenefett.util.SFVector3;

public abstract class dwf
extends duz {
    protected static final int zvt = 1;
    protected static final int zvu = 2;
    protected static final int zvv = 3;
    protected static final int zvw = 4;
    protected static final int zvx = 5;
    protected static final int zvy = 6;
    protected SFColor zvz = new SFColor();
    protected SFColor zwa = new SFColor();
    protected SFColor zwb = new SFColor();
    protected boolean zwc = true;
    protected boolean zwd = true;
    protected boolean zwe = false;

    public void aaa(SFColor sFColor) {
        this.zvz = sFColor;
        this.znf |= 2;
    }

    public SFColor jwj() {
        return this.zwa;
    }

    public void aab(SFColor sFColor) {
        this.zwa = sFColor;
        this.znf |= 4;
    }

    public SFColor jwk() {
        return this.zwb;
    }

    public void aac(SFColor sFColor) {
        this.zwb = sFColor;
        this.znf |= 8;
    }

    public boolean jwl() {
        return this.zwc;
    }

    public void atz(boolean bl) {
        this.zwc = bl;
        this.znf |= 0x10;
    }

    public boolean isOn() {
        return this.zwd;
    }

    public void setOn(boolean bl) {
        this.zwd = bl;
        this.znf |= 0x20;
    }

    public boolean jwm() {
        return this.zwe;
    }

    public void aua(boolean bl) {
        this.zwe = bl;
        this.znf |= 0x40;
    }

    public SFColor jwn() {
        return this.zvz;
    }

    protected void jvg() {
    }

    protected void aaa(mim mim2) {
        if ((this.znf & 2) != 0) {
            mim2.dqd(mim2.rek() | 8);
            mim2.aid(new SFVector3(this.zvz.R, this.zvz.G, this.zvz.B));
        }
        if ((this.znf & 4) != 0) {
            mim2.dqd(mim2.rek() | 0x10);
            mim2.aie(new SFVector3(this.zwa.R, this.zwa.G, this.zwa.B));
        }
        if ((this.znf & 8) != 0) {
            mim2.dqd(mim2.rek() | 0x20);
            mim2.aif(new SFVector3(this.zwb.R, this.zwb.G, this.zwb.B));
        }
        if ((this.znf & 0x10) != 0) {
            // empty if block
        }
        if ((this.znf & 0x20) != 0) {
            mim2.dqd(mim2.rek() | 0x2000);
            mim2.setOn(this.zwd);
        }
        if ((this.znf & 0x40) != 0) {
            // empty if block
        }
    }

    @Override
    public void cleanUp() {
        mip mip2 = (mip)this.MessageDelegator.aae(1539);
        mip2.avf(false);
        mip2.bjk(false);
        mip2.blu(this.GUID);
        mip2.bhx(this.GUID);
        mip2.dqe(mip.bkxr);
        this.MessageDelegator.aaa(mip2);
    }
}

