// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class arf
extends lzg
implements bnz {
    public static final int aXX = 1;
    public static final int aoD = 2;
    public static final int aXY = 3;
    public static final int aXZ = 4;
    public static final int aYa = 5;
    public static final int aYb = 6;
    public static final int aYc = 7;
    public static final int aYd = 8;
    public static final int aYe = 9;
    public static final int aYf = 10;
    public static final int aYg = 11;
    public static final int aYh = 12;
    public static final int aYi = 13;
    public static final int aYj = 14;
    public static final int aYk = 15;
    public static final int aYl = 16;
    public static final int aYm = 17;
    public static final int aYn = 18;
    public static final int aYo = 19;
    public static final int aYp = 20;
    public static final int aYq = 21;
    public static final int aYr = 22;
    public static final int aYs = 23;
    public static final int aYt = 24;
    public static final int aYu = 25;
    public static final int aYv = 26;
    public static final int aYw = 27;
    public static final int aYx = 28;
    public static final int aYy = 29;
    private String TextureName;
    private SFVector3 Position;
    private jei Rotation;
    private float Gu;
    private float Gv;
    private float Gw;
    private float Gx;
    private float Gy;
    private float Gz;
    private float GA;
    private float GB;
    private float GC;
    private float GD;
    private float GE;
    private float GF;
    private float GG;
    private float GH;
    private float GI;
    private float GJ;
    private float GK;
    private float GL;
    private float GM;
    private float GN;
    private float GO;
    private float GP;
    private lkp GQ;
    private lkp GR;
    private int NumParticles;
    private SFVector3 GS;
    private SFGUID aYz = null;

    public arf() {
        this.ObjectType = 47;
        this.TextureName = "particle_4.tga";
        this.Gu = 6.0f;
        this.Gv = 2.0f;
        this.Gw = 0.95f;
        this.Gx = 4.0f;
        this.Gy = 8.0f;
        this.Gz = 0.0f;
        this.GA = 200.0f;
        this.GB = 2.0f;
        this.GC = 1.0f;
        this.GD = 1.67f;
        this.GE = 0.4f;
        this.GF = 1.33f;
        this.GG = 0.0f;
        this.GH = 6.0f;
        this.GI = 0.6f;
        this.GJ = 20.21f;
        this.GK = 0.0f;
        this.GL = 1.93f;
        this.GM = 10.0f;
        this.GN = 0.73f;
        this.GO = 0.1f;
        this.GP = 0.2f;
        this.NumParticles = 200;
        this.GQ = new lkp(1.0f, 1.0f, 1.0f, 1.0f);
        this.GR = new lkp(0.2f, 0.2f, 0.1f, 0.0f);
        this.GS = new SFVector3(0.0f, 0.0f, 0.0f);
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

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
        this.ge |= 2;
    }

    @Override
    public SFVector3 getPosition() {
        return this.Position;
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        this.ge |= 4;
    }

    public float kc() {
        return this.Gu;
    }

    public void N(float f2) {
        this.Gu = f2;
        this.ge |= 8;
    }

    public float kd() {
        return this.Gv;
    }

    public void O(float f2) {
        this.Gv = f2;
        this.ge |= 0x10;
    }

    public float ke() {
        return this.Gw;
    }

    public void P(float f2) {
        this.Gw = f2;
        this.ge |= 0x20;
    }

    public float kf() {
        return this.Gx;
    }

    public void Q(float f2) {
        this.Gx = f2;
        this.ge |= 0x40;
    }

    public float kg() {
        return this.Gy;
    }

    public void R(float f2) {
        this.Gy = f2;
        this.ge |= 0x80;
    }

    public float kh() {
        return this.Gz;
    }

    public void S(float f2) {
        this.Gz = f2;
        this.ge |= 0x100;
    }

    public float ki() {
        return this.GA;
    }

    public void T(float f2) {
        this.GA = f2;
        this.ge |= 0x200;
    }

    public float kj() {
        return this.GB;
    }

    public void U(float f2) {
        this.GB = f2;
        this.ge |= 0x400;
        dkh.c(0, "SFWorldTri1ParticleSystemObject", "setWind_heading() New WindHeading is: " + f2);
    }

    public float kk() {
        return this.GC;
    }

    public void V(float f2) {
        this.GC = f2;
        this.ge |= 0x800;
    }

    public float kl() {
        return this.GD;
    }

    public void W(float f2) {
        this.GD = f2;
        this.ge |= 0x1000;
    }

    public float km() {
        return this.GE;
    }

    public void X(float f2) {
        this.GE = f2;
        this.ge |= 0x2000;
    }

    public float kn() {
        return this.GF;
    }

    public void Y(float f2) {
        this.GF = f2;
        this.ge |= 0x4000;
    }

    public float ko() {
        return this.GG;
    }

    public void Z(float f2) {
        this.GG = f2;
        this.ge |= 0x8000;
    }

    public float kp() {
        return this.GH;
    }

    public void aa(float f2) {
        this.GH = f2;
        this.ge |= 0x10000;
    }

    public float kq() {
        return this.GI;
    }

    public void ab(float f2) {
        this.GI = f2;
        this.ge |= 0x20000;
    }

    public float kr() {
        return this.GJ;
    }

    public void ac(float f2) {
        this.GJ = f2;
        this.ge |= 0x40000;
    }

    public float ks() {
        return this.GK;
    }

    public void ad(float f2) {
        this.GK = f2;
        this.ge |= 0x80000;
    }

    public float kt() {
        return this.GL;
    }

    public void ae(float f2) {
        this.GL = f2;
        this.ge |= 0x100000;
    }

    public float ku() {
        return this.GM;
    }

    public void af(float f2) {
        this.GM = f2;
        this.ge |= 0x200000;
    }

    public float kv() {
        return this.GN;
    }

    public void ag(float f2) {
        this.GN = f2;
        this.ge |= 0x400000;
    }

    public float kw() {
        return this.GO;
    }

    public void ah(float f2) {
        this.GO = f2;
        this.ge |= 0x800000;
    }

    public float kx() {
        return this.GP;
    }

    public void ai(float f2) {
        this.GP = f2;
        this.ge |= 0x1000000;
    }

    public SFColorRGBA getStartColor() {
        return new SFColorRGBA(this.GQ.x, this.GQ.y, this.GQ.z, this.GQ.jxk);
    }

    public void setStartColor(SFColorRGBA sFColorRGBA) {
        this.GQ.x = sFColorRGBA.r;
        this.GQ.y = sFColorRGBA.g;
        this.GQ.z = sFColorRGBA.b;
        this.GQ.jxk = sFColorRGBA.a;
        this.ge |= 0x2000000;
    }

    public SFColorRGBA getEndColor() {
        return new SFColorRGBA(this.GR.getX(), this.GR.getY(), this.GR.getZ(), this.GR.bCS());
    }

    public void setEndColor(SFColorRGBA sFColorRGBA) {
        this.GR.x = sFColorRGBA.r;
        this.GR.y = sFColorRGBA.g;
        this.GR.z = sFColorRGBA.b;
        this.GR.jxk = sFColorRGBA.a;
        this.ge |= 0x4000000;
    }

    public int getNumParticles() {
        return this.NumParticles;
    }

    public void setNumParticles(int n2) {
        this.NumParticles = n2;
        this.ge |= 0x8000000;
    }

    public SFVector3 kA() {
        return this.GS;
    }

    public void r(SFVector3 sFVector3) {
        this.GS = sFVector3;
        this.ge |= 0x10000000;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            if (this.MessageDelegator != null) {
                this.aYz = this.MessageDelegator.DT();
                this.fw(1);
                this.Initialized = true;
            } else {
                dkh.c(4, "SFWorldTri1ParticleSystemObject", "initialize() Could not initialize. MessageDelegator was null!");
            }
        }
    }

    @Override
    public void cleanUp() {
        if (this.MessageDelegator != null) {
            this.fw(2);
        } else {
            dkh.c(4, "SFWorldTri1ParticleSystemObject", "cleanUp() Could not cleanUp. MessageDelegator was null!");
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.caC() == 6658) {
            this.a((jqi)sFMessageBase);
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

    private void a(jqi jqi2) {
        int n2 = jqi2.kb();
        dkh.c(0, "SFWorldTri1ParticleSystemObject", "receiveModifyParticleSystemMessage() Received SFModifyTri1ParticleSystemMessage for GUID [" + this.GUID + "] and ModifyType[" + n2 + "]");
        if (n2 == 2) {
            this.MessageDelegator.bv(this.GUID);
            return;
        }
        if ((n2 & 0x2000000) != 0) {
            this.setEndColor(jqi2.getEndColor());
        }
        if ((n2 & 0x100) != 0) {
            this.T(jqi2.ki());
        }
        if ((n2 & 0x40) != 0) {
            this.R(jqi2.kg());
        }
        if ((n2 & 0x20000) != 0) {
            this.ac(jqi2.kr());
        }
        if ((n2 & 0x4000) != 0) {
            this.Z(jqi2.ko());
        }
        if ((n2 & 0x8000) != 0) {
            this.aa(jqi2.kp());
        }
        if ((n2 & 0x10000) != 0) {
            this.ab(jqi2.kq());
        }
        if ((n2 & 8) != 0) {
            this.P(jqi2.ke());
        }
        if ((n2 & 0x10) != 0) {
            this.O(jqi2.kd());
        }
        if ((n2 & 4) != 0) {
            this.N(jqi2.kc());
        }
        if ((n2 & 0x100000) != 0) {
            this.af(jqi2.ku());
        }
        if ((n2 & 0x800000) != 0) {
            this.ai(jqi2.kx());
        }
        if ((n2 & 0x40000) != 0) {
            this.ad(jqi2.ks());
        }
        if ((n2 & 0x80000) != 0) {
            this.ae(jqi2.kt());
        }
        if ((n2 & 0x400000) != 0) {
            this.ah(jqi2.kw());
        }
        if ((n2 & 0x200000) != 0) {
            this.ag(jqi2.kv());
        }
        if ((n2 & 0x4000000) != 0) {
            this.setNumParticles(jqi2.getNumParticles());
        }
        if ((n2 & 0x10000000) != 0) {
            this.r(jqi2.kA());
        }
        if ((n2 & 0x1000000) != 0) {
            this.setStartColor(jqi2.getStartColor());
        }
        if ((n2 & 0x80) != 0) {
            this.S(jqi2.kh());
        }
        if ((n2 & 0x20) != 0) {
            this.Q(jqi2.kf());
        }
        if ((n2 & 0x8000000) != 0) {
            this.setTextureName(jqi2.getTextureName());
        }
        if ((n2 & 0x2000) != 0) {
            this.Y(jqi2.kn());
        }
        if ((n2 & 0x200) != 0) {
            this.U(jqi2.kj());
        }
        if ((n2 & 0x400) != 0) {
            this.V(jqi2.kk());
        }
        if ((n2 & 0x800) != 0) {
            this.W(jqi2.kl());
        }
        if ((n2 & 0x1000) != 0) {
            this.X(jqi2.km());
        }
        this.fw(n2);
    }

    protected void fw(int n2) {
        nf nf2 = (nf)this.MessageDelegator.ef(2562);
        nf2.bu(n2);
        nf2.lo(this.ckF);
        nf2.i(this.GUID);
        if (n2 == 1) {
            nf2.ey(true);
            if (this.ckF != null) {
                nf2.b(false);
            } else {
                nf2.b(true);
            }
        }
        if ((this.ge & 2) != 0) {
            nf2.bu(nf2.kb() | 0x8000000);
            nf2.setTextureName(this.TextureName);
        }
        if ((this.ge & 4) != 0) {
            // empty if block
        }
        if ((this.ge & 8) != 0) {
            nf2.bu(nf2.kb() | 4);
            nf2.N(this.Gu);
        }
        if ((this.ge & 0x10) != 0) {
            nf2.bu(nf2.kb() | 0x10);
            nf2.O(this.Gv);
        }
        if ((this.ge & 0x20) != 0) {
            nf2.bu(nf2.kb() | 8);
            nf2.P(this.Gw);
        }
        if ((this.ge & 0x40) != 0) {
            nf2.bu(nf2.kb() | 0x20);
            nf2.Q(this.Gx);
        }
        if ((this.ge & 0x80) != 0) {
            nf2.bu(nf2.kb() | 0x40);
            nf2.R(this.Gy);
        }
        if ((this.ge & 0x100) != 0) {
            nf2.bu(nf2.kb() | 0x80);
            nf2.S(this.Gz);
        }
        if ((this.ge & 0x200) != 0) {
            nf2.bu(nf2.kb() | 0x100);
            nf2.T(this.GA);
        }
        if ((this.ge & 0x400) != 0) {
            nf2.bu(nf2.kb() | 0x200);
            nf2.U(this.GB);
        }
        if ((this.ge & 0x800) != 0) {
            nf2.bu(nf2.kb() | 0x400);
            nf2.V(this.GC);
        }
        if ((this.ge & 0x1000) != 0) {
            nf2.bu(nf2.kb() | 0x800);
            nf2.W(this.GD);
        }
        if ((this.ge & 0x2000) != 0) {
            nf2.bu(nf2.kb() | 0x1000);
            nf2.X(this.GE);
        }
        if ((this.ge & 0x4000) != 0) {
            nf2.bu(nf2.kb() | 0x2000);
            nf2.Y(this.GF);
        }
        if ((this.ge & 0x8000) != 0) {
            nf2.bu(nf2.kb() | 0x4000);
            nf2.Z(this.GG);
        }
        if ((this.ge & 0x10000) != 0) {
            nf2.bu(nf2.kb() | 0x8000);
            nf2.aa(this.GH);
        }
        if ((this.ge & 0x20000) != 0) {
            nf2.bu(nf2.kb() | 0x10000);
            nf2.ab(this.GI);
        }
        if ((this.ge & 0x40000) != 0) {
            nf2.bu(nf2.kb() | 0x20000);
            nf2.ac(this.GJ);
        }
        if ((this.ge & 0x80000) != 0) {
            nf2.bu(nf2.kb() | 0x40000);
            nf2.ad(this.GK);
        }
        if ((this.ge & 0x100000) != 0) {
            nf2.bu(nf2.kb() | 0x80000);
            nf2.ae(this.GL);
        }
        if ((this.ge & 0x200000) != 0) {
            nf2.bu(nf2.kb() | 0x100000);
            nf2.af(this.GM);
        }
        if ((this.ge & 0x400000) != 0) {
            nf2.bu(nf2.kb() | 0x200000);
            nf2.ag(this.GN);
        }
        if ((this.ge & 0x800000) != 0) {
            nf2.bu(nf2.kb() | 0x400000);
            nf2.ah(this.GO);
        }
        if ((this.ge & 0x1000000) != 0) {
            nf2.bu(nf2.kb() | 0x800000);
            nf2.ai(this.GP);
        }
        if ((this.ge & 0x2000000) != 0) {
            nf2.bu(nf2.kb() | 0x1000000);
            nf2.c(this.GQ);
        }
        if ((this.ge & 0x4000000) != 0) {
            nf2.bu(nf2.kb() | 0x2000000);
            nf2.d(this.GR);
        }
        if ((this.ge & 0x8000000) != 0) {
            nf2.bu(nf2.kb() | 0x4000000);
            nf2.setNumParticles(this.NumParticles);
        }
        if ((this.ge & 0x10000000) != 0) {
            nf2.bu(nf2.kb() | 0x10000000);
            nf2.r(this.GS);
        }
        dkh.c(0, "SFWorldTri1ParticleSystemObject", "sendTri1ParticleSystemRequest() Modifying Tri1ParticleSystemObject " + this.GUID + " and ModifyType [" + n2 + "]");
        this.MessageDelegator.a(nf2);
        this.ge = 0;
    }
}

