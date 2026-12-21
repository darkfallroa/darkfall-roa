// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class bjs
extends lzg
implements bnz {
    public static final int aoD = 1;
    public static final int cwg = 2;
    public static final int cwh = 3;
    public static final int cwi = 4;
    public static final int cwj = 5;
    public static final int cwk = 6;
    public static final int cwl = 7;
    public static final int MINSIZE = 8;
    public static final int cwm = 9;
    public static final int cwn = 10;
    public static final int cwo = 11;
    public static final int cwp = 12;
    public static final int cwq = 13;
    public static final int cwr = 14;
    public static final int cws = 15;
    public static final int aXX = 16;
    public static final int cwt = 17;
    public static final int cwu = 18;
    public static final int cwv = 19;
    protected SFVector3 Position = new SFVector3();
    protected jei Rotation = new jei();
    protected SFVector3 cww = new SFVector3(0.0f, -9.0f, 0.0f);
    protected SFVector3 cwx = new SFVector3(2.0f, 8.0f, 2.0f);
    protected SFColorRGBA cwy = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    protected SFColorRGBA cwz = new SFColorRGBA(0.1f, 0.1f, 0.1f, 0.1f);
    protected float cwA = 500.0f;
    protected float cwB = 500.0f;
    protected float cwC = 1.2f;
    protected float cwD = 0.0f;
    protected float cwE = 0.0f;
    protected float cwF = 1.0f;
    protected float aAE = 2.0f;
    protected boolean ConstantSize = true;
    protected int cwG = 5;
    protected int cwH = 100;
    protected String TextureName = "partikkel2.bmp";
    protected boolean cwI = false;
    protected float cwJ = (float)Math.PI;
    protected float cwK = (float)Math.PI * 2;

    public bjs() {
        this.ObjectType = 36;
    }

    @Override
    public SFVector3 getPosition() {
        return this.Position;
    }

    @Override
    public SFVector3 uX() {
        if (this.Rotation == null) {
            return null;
        }
        return this.Rotation.bPb();
    }

    @Override
    public void x(SFVector3 sFVector3) {
        if (this.Rotation == null) {
            this.Rotation = new jei(sFVector3);
        } else {
            this.Rotation.cw(sFVector3);
        }
    }

    @Override
    public jei getRotation() {
        return this.Rotation;
    }

    @Override
    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        this.ge |= 2;
    }

    public SFVector3 Oz() {
        return this.cww;
    }

    public void U(SFVector3 sFVector3) {
        this.cww = sFVector3;
        this.ge |= 4;
    }

    public SFVector3 OA() {
        return this.cwx;
    }

    public void V(SFVector3 sFVector3) {
        this.cwx = sFVector3;
        this.ge |= 8;
    }

    public SFColorRGBA OB() {
        return this.cwy;
    }

    public void q(SFColorRGBA sFColorRGBA) {
        this.cwy = sFColorRGBA;
        this.ge |= 0x10;
    }

    public SFColorRGBA OC() {
        return this.cwz;
    }

    public void r(SFColorRGBA sFColorRGBA) {
        this.cwz = sFColorRGBA;
        this.ge |= 0x20;
    }

    public float OD() {
        return this.cwA;
    }

    public void cB(float f2) {
        this.cwA = f2;
        this.ge |= 0x40;
    }

    public float OE() {
        return this.cwB;
    }

    public void cC(float f2) {
        this.cwB = f2;
        this.ge |= 0x80;
    }

    public float OF() {
        return this.cwC;
    }

    public void cD(float f2) {
        this.cwC = f2;
        this.ge |= 0x100;
    }

    public float OG() {
        return this.cwD;
    }

    public void cE(float f2) {
        this.cwD = f2;
        this.ge |= 0x200;
    }

    public float OH() {
        return this.cwE;
    }

    public void cF(float f2) {
        this.cwE = f2;
        this.ge |= 0x400;
    }

    public float OI() {
        return this.cwF;
    }

    public void cG(float f2) {
        this.cwF = f2;
        this.ge |= 0x800;
    }

    public float OJ() {
        return this.aAE;
    }

    public void aS(float f2) {
        this.aAE = f2;
        this.ge |= 0x1000;
    }

    public boolean isConstantSize() {
        return this.ConstantSize;
    }

    public void setConstantSize(boolean bl2) {
        this.ConstantSize = bl2;
        this.ge |= 0x2000;
    }

    public int OK() {
        return this.cwG;
    }

    public void ib(int n2) {
        this.cwG = n2;
        this.ge |= 0x4000;
    }

    public int OL() {
        return this.cwH;
    }

    public void ic(int n2) {
        this.cwH = n2;
        this.ge |= 0x8000;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
        this.ge |= 0x10000;
    }

    public boolean OM() {
        return this.cwI;
    }

    public void cS(boolean bl2) {
        this.cwI = bl2;
        this.ge |= 0x20000;
    }

    public float ON() {
        return this.cwJ;
    }

    public void cH(float f2) {
        this.cwJ = f2;
        this.ge |= 0x40000;
    }

    public float OO() {
        return this.cwK;
    }

    public void cI(float f2) {
        this.cwK = f2;
        this.ge |= 0x80000;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.ie(1);
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        if (this.MessageDelegator != null) {
            this.ie(2);
        } else {
            dkh.c(4, "SFWorldParticleSystemObject", "cleanUp() Could not cleanup since MessageDelegator was null!");
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.caC() == 6657) {
            this.a((fpi)sFMessageBase);
        } else {
            super.receiveMessage(sFMessageBase);
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 5888) {
            this.fT(sFResponseBase.Jr());
        } else {
            super.receiveResponse(sFResponseBase);
        }
    }

    protected void a(fpi fpi2) {
        int n2 = fpi2.acR();
        dkh.c(0, "SFWorldParticleSystemObject", "handleModifyParticleSystemMessage() Received SFModifyParticleSystemMessage for object " + fpi2.aj() + ". ModifyType=" + n2);
        if (fpi2.acR() == 2) {
            this.MessageDelegator.bv(this.GUID);
            return;
        }
        if ((fpi2.acR() & 0x400) != 0) {
            this.setConstantSize(fpi2.isConstantSize());
        }
        if ((fpi2.acR() & 0x100) != 0) {
            this.q(fpi2.OB());
        }
        if ((fpi2.acR() & 0x200) != 0) {
            this.r(fpi2.OC());
        }
        if ((fpi2.acR() & 0x20000) != 0) {
            this.aS(fpi2.OJ());
        }
        if ((fpi2.acR() & 0x10) != 0) {
            this.U(fpi2.Oz());
        }
        if ((fpi2.acR() & 0x20) != 0) {
            this.ic(fpi2.OL());
        }
        if ((fpi2.acR() & 0x1000) != 0) {
            this.cC(fpi2.OE());
        }
        if ((fpi2.acR() & 0x2000) != 0) {
            this.cD(fpi2.OF());
        }
        if ((fpi2.acR() & 0x40000) != 0) {
            this.ib(fpi2.OK());
        }
        if ((fpi2.acR() & 0x800) != 0) {
            this.cB(fpi2.OD());
        }
        if ((fpi2.acR() & 4) != 0) {
            this.setPosition(fpi2.getPosition());
        }
        if ((fpi2.acR() & 0x4000) != 0) {
            this.cE(fpi2.OG());
        }
        if ((fpi2.acR() & 0x8000) != 0) {
            this.cF(fpi2.OH());
        }
        if ((fpi2.acR() & 0x10000) != 0) {
            this.cG(fpi2.OI());
        }
        if ((fpi2.acR() & 0x80) != 0) {
            this.V(fpi2.OA());
        }
        if ((fpi2.acR() & 8) != 0) {
            this.setTextureName(fpi2.getTextureName());
        }
        if ((fpi2.acR() & 0x80000) != 0) {
            this.cS(fpi2.OM());
        }
        if ((fpi2.acR() & 0x100000) != 0) {
            this.cH(fpi2.ON());
        }
        if ((fpi2.acR() & 0x200000) != 0) {
            this.cI(fpi2.OO());
        }
        this.ie(fpi2.acR());
    }

    private void id(int n2) {
    }

    protected void a(dzi dzi2) {
        ldi ldi2 = (ldi)this.MessageDelegator.a(8964, this.GUID, dzi2.cC());
        ldi2.setPosition(this.Position);
        ldi2.U(this.cww);
        ldi2.V(this.cwx);
        ldi2.q(this.cwy);
        ldi2.r(this.cwz);
        ldi2.cB(this.cwA);
        ldi2.cC(this.cwB);
        ldi2.cD(this.cwC);
        ldi2.cE(this.cwD);
        ldi2.cF(this.cwE);
        ldi2.cG(this.cwF);
        ldi2.aS(this.aAE);
        ldi2.setConstantSize(this.ConstantSize);
        ldi2.ib(this.cwG);
        ldi2.ic(this.cwH);
        ldi2.setTextureName(this.TextureName);
        ldi2.cS(this.cwI);
        ldi2.cH(this.cwJ);
        ldi2.cI(this.cwK);
        this.MessageDelegator.y(ldi2);
    }

    protected void ie(int n2) {
        ces ces2 = (ces)this.MessageDelegator.ef(2561);
        ces2.lf(n2);
        ces2.lo(this.ckF);
        ces2.i(this.GUID);
        if (n2 == 1) {
            ces2.ey(true);
            if (this.ckF != null) {
                ces2.b(false);
            } else {
                ces2.b(true);
            }
        }
        if ((this.ge & 2) != 0) {
            ces2.lf(ces2.acR() | 4);
            ces2.setPosition(this.Position);
        }
        if ((this.ge & 4) != 0) {
            ces2.lf(ces2.acR() | 0x10);
            ces2.U(this.cww);
        }
        if ((this.ge & 8) != 0) {
            ces2.lf(ces2.acR() | 0x80);
            ces2.V(this.cwx);
        }
        if ((this.ge & 0x10) != 0) {
            ces2.lf(ces2.acR() | 0x100);
            ces2.q(this.cwy);
        }
        if ((this.ge & 0x20) != 0) {
            ces2.lf(ces2.acR() | 0x200);
            ces2.r(this.cwz);
        }
        if ((this.ge & 0x40) != 0) {
            ces2.lf(ces2.acR() | 0x800);
            ces2.cB(this.cwA);
        }
        if ((this.ge & 0x80) != 0) {
            ces2.lf(ces2.acR() | 0x1000);
            ces2.cC(this.cwB);
        }
        if ((this.ge & 0x100) != 0) {
            ces2.lf(ces2.acR() | 0x2000);
            ces2.cD(this.cwC);
        }
        if ((this.ge & 0x200) != 0) {
            ces2.lf(ces2.acR() | 0x4000);
            ces2.cE(this.cwD);
        }
        if ((this.ge & 0x400) != 0) {
            ces2.lf(ces2.acR() | 0x8000);
            ces2.cF(this.cwE);
        }
        if ((this.ge & 0x800) != 0) {
            ces2.lf(ces2.acR() | 0x10000);
            ces2.cG(this.cwF);
        }
        if ((this.ge & 0x1000) != 0) {
            ces2.lf(ces2.acR() | 0x20000);
            ces2.aS(this.aAE);
        }
        if ((this.ge & 0x2000) != 0) {
            ces2.lf(ces2.acR() | 0x400);
            ces2.setConstantSize(this.ConstantSize);
        }
        if ((this.ge & 0x4000) != 0) {
            ces2.lf(ces2.acR() | 0x40000);
            ces2.ib(this.cwG);
        }
        if ((this.ge & 0x8000) != 0) {
            ces2.lf(ces2.acR() | 0x20);
            ces2.ic(this.cwH);
        }
        if ((this.ge & 0x10000) != 0) {
            ces2.lf(ces2.acR() | 8);
            ces2.setTextureName(this.TextureName);
        }
        if ((this.ge & 0x20000) != 0) {
            ces2.lf(ces2.acR() | 0x80000);
            ces2.cS(this.cwI);
        }
        if ((this.ge & 0x40000) != 0) {
            ces2.lf(ces2.acR() | 0x100000);
            ces2.cH(this.cwJ);
        }
        if ((this.ge & 0x80000) != 0) {
            ces2.lf(ces2.acR() | 0x200000);
            ces2.cI(this.cwK);
        }
        dkh.c(0, "SFWorldParticleSystemObject", "sendParticleSystemRequest() Modifying ParticleSystemObject " + this.GUID + " and ModifyType [" + n2 + "]");
        this.MessageDelegator.a(ces2);
        this.ge = 0;
    }
}

