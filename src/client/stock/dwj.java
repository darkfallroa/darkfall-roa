// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class dwj
extends duz
implements bbj {
    public static final int zxb = 1;
    public static final int zxc = 2;
    public static final int zxd = 3;
    public static final int zxe = 4;
    public static final int zxf = 5;
    public static final int zxg = 6;
    public static final int zxh = 7;
    public static final int zxi = 8;
    public static final int zxj = 9;
    public static final int zxk = 10;
    public static final int zxl = 11;
    public static final int zxm = 12;
    public static final int zxn = 13;
    public static final int zxo = 14;
    public static final int zxp = 15;
    public static final int zxq = 16;
    public static final int zxr = 17;
    public static final int zxs = 18;
    public static final int zxt = 19;
    protected SFVector3 Position = new SFVector3();
    protected nir Rotation = new nir();
    protected SFVector3 zxu = new SFVector3(0.0f, -9.0f, 0.0f);
    protected SFVector3 zxv = new SFVector3(2.0f, 8.0f, 2.0f);
    protected SFColorRGBA zxw = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    protected SFColorRGBA zxx = new SFColorRGBA(0.1f, 0.1f, 0.1f, 0.1f);
    protected float zxy = 500.0f;
    protected float zxz = 500.0f;
    protected float zya = 1.2f;
    protected float zyb = 0.0f;
    protected float zyc = 0.0f;
    protected float zyd = 1.0f;
    protected float zpm = 2.0f;
    protected boolean ConstantSize = true;
    protected int zye = 5;
    protected int zyf = 100;
    protected String TextureName = "partikkel2.bmp";
    protected boolean zyg = false;
    protected float zyh = (float)Math.PI;
    protected float zyi = (float)Math.PI * 2;

    public dwj() {
        this.ObjectType = 36;
    }

    @Override
    public SFVector3 getPosition() {
        return this.Position;
    }

    @Override
    public SFVector3 cob() {
        if (this.Rotation == null) {
            return null;
        }
        return this.Rotation.shq();
    }

    @Override
    public void aab(SFVector3 sFVector3) {
        if (this.Rotation == null) {
            this.Rotation = new nir(sFVector3);
        } else {
            this.Rotation.akb(sFVector3);
        }
    }

    @Override
    public nir getRotation() {
        return this.Rotation;
    }

    @Override
    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        this.znf |= 2;
    }

    public SFVector3 jwt() {
        return this.zxu;
    }

    public void agn(SFVector3 sFVector3) {
        this.zxu = sFVector3;
        this.znf |= 4;
    }

    public SFVector3 jwu() {
        return this.zxv;
    }

    public void ago(SFVector3 sFVector3) {
        this.zxv = sFVector3;
        this.znf |= 8;
    }

    public SFColorRGBA jwv() {
        return this.zxw;
    }

    public void aay(SFColorRGBA sFColorRGBA) {
        this.zxw = sFColorRGBA;
        this.znf |= 0x10;
    }

    public SFColorRGBA jww() {
        return this.zxx;
    }

    public void aaz(SFColorRGBA sFColorRGBA) {
        this.zxx = sFColorRGBA;
        this.znf |= 0x20;
    }

    public float jwx() {
        return this.zxy;
    }

    public void aqa(float f) {
        this.zxy = f;
        this.znf |= 0x40;
    }

    public float jwy() {
        return this.zxz;
    }

    public void aqb(float f) {
        this.zxz = f;
        this.znf |= 0x80;
    }

    public float jwz() {
        return this.zya;
    }

    public void aqc(float f) {
        this.zya = f;
        this.znf |= 0x100;
    }

    public float jxa() {
        return this.zyb;
    }

    public void aqd(float f) {
        this.zyb = f;
        this.znf |= 0x200;
    }

    public float jxb() {
        return this.zyc;
    }

    public void aqe(float f) {
        this.zyc = f;
        this.znf |= 0x400;
    }

    public float jxc() {
        return this.zyd;
    }

    public void aqf(float f) {
        this.zyd = f;
        this.znf |= 0x800;
    }

    public float jxd() {
        return this.zpm;
    }

    public void apn(float f) {
        this.zpm = f;
        this.znf |= 0x1000;
    }

    public boolean isConstantSize() {
        return this.ConstantSize;
    }

    public void setConstantSize(boolean bl) {
        this.ConstantSize = bl;
        this.znf |= 0x2000;
    }

    public int jxe() {
        return this.zye;
    }

    public void cfi(int n) {
        this.zye = n;
        this.znf |= 0x4000;
    }

    public int jxf() {
        return this.zyf;
    }

    public void cfj(int n) {
        this.zyf = n;
        this.znf |= 0x8000;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
        this.znf |= 0x10000;
    }

    public boolean jxg() {
        return this.zyg;
    }

    public void auc(boolean bl) {
        this.zyg = bl;
        this.znf |= 0x20000;
    }

    public float jxh() {
        return this.zyh;
    }

    public void aqg(float f) {
        this.zyh = f;
        this.znf |= 0x40000;
    }

    public float jxi() {
        return this.zyi;
    }

    public void aqh(float f) {
        this.zyi = f;
        this.znf |= 0x80000;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.cfl(1);
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        if (this.MessageDelegator != null) {
            this.cfl(2);
        } else {
            nhv.aav(4, "SFWorldParticleSystemObject", "cleanUp() Could not cleanup since MessageDelegator was null!");
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 6657) {
            this.aaa((gfd)sFMessageBase);
        } else {
            super.receiveMessage(sFMessageBase);
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 5888) {
            this.bdt(sFResponseBase.gau());
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    protected void aaa(gfd gfd2) {
        int n = gfd2.lid();
        nhv.aav(0, "SFWorldParticleSystemObject", "handleModifyParticleSystemMessage() Received SFModifyParticleSystemMessage for object " + String.valueOf(gfd2.bsf()) + ". ModifyType=" + n);
        if (gfd2.lid() == 2) {
            this.MessageDelegator.aoi(this.GUID);
            return;
        }
        if ((gfd2.lid() & 0x400) != 0) {
            this.setConstantSize(gfd2.isConstantSize());
        }
        if ((gfd2.lid() & 0x100) != 0) {
            this.aay(gfd2.jwv());
        }
        if ((gfd2.lid() & 0x200) != 0) {
            this.aaz(gfd2.jww());
        }
        if ((gfd2.lid() & 0x20000) != 0) {
            this.apn(gfd2.jxd());
        }
        if ((gfd2.lid() & 0x10) != 0) {
            this.agn(gfd2.jwt());
        }
        if ((gfd2.lid() & 0x20) != 0) {
            this.cfj(gfd2.jxf());
        }
        if ((gfd2.lid() & 0x1000) != 0) {
            this.aqb(gfd2.jwy());
        }
        if ((gfd2.lid() & 0x2000) != 0) {
            this.aqc(gfd2.jwz());
        }
        if ((gfd2.lid() & 0x40000) != 0) {
            this.cfi(gfd2.jxe());
        }
        if ((gfd2.lid() & 0x800) != 0) {
            this.aqa(gfd2.jwx());
        }
        if ((gfd2.lid() & 4) != 0) {
            this.setPosition(gfd2.getPosition());
        }
        if ((gfd2.lid() & 0x4000) != 0) {
            this.aqd(gfd2.jxa());
        }
        if ((gfd2.lid() & 0x8000) != 0) {
            this.aqe(gfd2.jxb());
        }
        if ((gfd2.lid() & 0x10000) != 0) {
            this.aqf(gfd2.jxc());
        }
        if ((gfd2.lid() & 0x80) != 0) {
            this.ago(gfd2.jwu());
        }
        if ((gfd2.lid() & 8) != 0) {
            this.setTextureName(gfd2.getTextureName());
        }
        if ((gfd2.lid() & 0x80000) != 0) {
            this.auc(gfd2.jxg());
        }
        if ((gfd2.lid() & 0x100000) != 0) {
            this.aqg(gfd2.jxh());
        }
        if ((gfd2.lid() & 0x200000) != 0) {
            this.aqh(gfd2.jxi());
        }
        this.cfl(gfd2.lid());
    }

    private void cfk(int n) {
    }

    protected void aaa(haf haf2) {
        hab hab2 = (hab)this.MessageDelegator.aap(8964, this.GUID, haf2.aej());
        hab2.setPosition(this.Position);
        hab2.agn(this.zxu);
        hab2.ago(this.zxv);
        hab2.aay(this.zxw);
        hab2.aaz(this.zxx);
        hab2.aqa(this.zxy);
        hab2.aqb(this.zxz);
        hab2.aqc(this.zya);
        hab2.aqd(this.zyb);
        hab2.aqe(this.zyc);
        hab2.aqf(this.zyd);
        hab2.apn(this.zpm);
        hab2.setConstantSize(this.ConstantSize);
        hab2.cfi(this.zye);
        hab2.cfj(this.zyf);
        hab2.setTextureName(this.TextureName);
        hab2.auc(this.zyg);
        hab2.aqg(this.zyh);
        hab2.aqh(this.zyi);
        this.MessageDelegator.abg(hab2);
    }

    protected void cfl(int n) {
        mjt mjt2 = (mjt)this.MessageDelegator.aae(2561);
        mjt2.cqx(n);
        mjt2.bic(this.ple);
        mjt2.blu(this.GUID);
        if (n == 1) {
            mjt2.bjk(true);
            if (this.ple != null) {
                mjt2.ayg(false);
            } else {
                mjt2.ayg(true);
            }
        }
        if ((this.znf & 2) != 0) {
            mjt2.cqx(mjt2.lid() | 4);
            mjt2.setPosition(this.Position);
        }
        if ((this.znf & 4) != 0) {
            mjt2.cqx(mjt2.lid() | 0x10);
            mjt2.agn(this.zxu);
        }
        if ((this.znf & 8) != 0) {
            mjt2.cqx(mjt2.lid() | 0x80);
            mjt2.ago(this.zxv);
        }
        if ((this.znf & 0x10) != 0) {
            mjt2.cqx(mjt2.lid() | 0x100);
            mjt2.aay(this.zxw);
        }
        if ((this.znf & 0x20) != 0) {
            mjt2.cqx(mjt2.lid() | 0x200);
            mjt2.aaz(this.zxx);
        }
        if ((this.znf & 0x40) != 0) {
            mjt2.cqx(mjt2.lid() | 0x800);
            mjt2.aqa(this.zxy);
        }
        if ((this.znf & 0x80) != 0) {
            mjt2.cqx(mjt2.lid() | 0x1000);
            mjt2.aqb(this.zxz);
        }
        if ((this.znf & 0x100) != 0) {
            mjt2.cqx(mjt2.lid() | 0x2000);
            mjt2.aqc(this.zya);
        }
        if ((this.znf & 0x200) != 0) {
            mjt2.cqx(mjt2.lid() | 0x4000);
            mjt2.aqd(this.zyb);
        }
        if ((this.znf & 0x400) != 0) {
            mjt2.cqx(mjt2.lid() | 0x8000);
            mjt2.aqe(this.zyc);
        }
        if ((this.znf & 0x800) != 0) {
            mjt2.cqx(mjt2.lid() | 0x10000);
            mjt2.aqf(this.zyd);
        }
        if ((this.znf & 0x1000) != 0) {
            mjt2.cqx(mjt2.lid() | 0x20000);
            mjt2.apn(this.zpm);
        }
        if ((this.znf & 0x2000) != 0) {
            mjt2.cqx(mjt2.lid() | 0x400);
            mjt2.setConstantSize(this.ConstantSize);
        }
        if ((this.znf & 0x4000) != 0) {
            mjt2.cqx(mjt2.lid() | 0x40000);
            mjt2.cfi(this.zye);
        }
        if ((this.znf & 0x8000) != 0) {
            mjt2.cqx(mjt2.lid() | 0x20);
            mjt2.cfj(this.zyf);
        }
        if ((this.znf & 0x10000) != 0) {
            mjt2.cqx(mjt2.lid() | 8);
            mjt2.setTextureName(this.TextureName);
        }
        if ((this.znf & 0x20000) != 0) {
            mjt2.cqx(mjt2.lid() | 0x80000);
            mjt2.auc(this.zyg);
        }
        if ((this.znf & 0x40000) != 0) {
            mjt2.cqx(mjt2.lid() | 0x100000);
            mjt2.aqg(this.zyh);
        }
        if ((this.znf & 0x80000) != 0) {
            mjt2.cqx(mjt2.lid() | 0x200000);
            mjt2.aqh(this.zyi);
        }
        nhv.aav(0, "SFWorldParticleSystemObject", "sendParticleSystemRequest() Modifying ParticleSystemObject " + String.valueOf(this.GUID) + " and ModifyType [" + n + "]");
        this.MessageDelegator.aaa(mjt2);
        this.znf = 0;
    }
}

