// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dwk
extends duz
implements bbj {
    public static final int zyj = 1;
    public static final int zyk = 2;
    public static final int zyl = 3;
    public static final int zym = 4;
    public static final int zyn = 5;
    public static final int zyo = 6;
    public static final int zyp = 7;
    public static final int zyq = 8;
    public static final int zyr = 9;
    public static final int zys = 10;
    public static final int zyt = 11;
    public static final int zyu = 12;
    public static final int zyv = 13;
    public static final int zyw = 14;
    public static final int zyx = 15;
    public static final int zyy = 16;
    public static final int zyz = 17;
    public static final int zza = 18;
    public static final int zzb = 19;
    public static final int zzc = 20;
    public static final int zzd = 21;
    public static final int zze = 22;
    public static final int zzf = 23;
    public static final int zzg = 24;
    public static final int zzh = 25;
    public static final int zzi = 26;
    public static final int zzj = 27;
    public static final int zzk = 28;
    public static final int zzl = 29;
    private String TextureName;
    private SFVector3 Position;
    private nir Rotation;
    private float zzm;
    private float zzn;
    private float zzo;
    private float zzp;
    private float zzq;
    private float zzr;
    private float zzs;
    private float zzt;
    private float zzu;
    private float zzv;
    private float zzw;
    private float zzx;
    private float zzy;
    private float zzz;
    private float aaaa;
    private float aaab;
    private float aaac;
    private float aaad;
    private float aaae;
    private float aaaf;
    private float aaag;
    private float aaah;
    private nmh aaai;
    private nmh aaaj;
    private int NumParticles;
    private SFVector3 avv;
    private SFGUID aaak = null;

    public dwk() {
        this.ObjectType = 47;
        this.TextureName = "particle_4.tga";
        this.zzm = 6.0f;
        this.zzn = 2.0f;
        this.zzo = 0.95f;
        this.zzp = 4.0f;
        this.zzq = 8.0f;
        this.zzr = 0.0f;
        this.zzs = 200.0f;
        this.zzt = 2.0f;
        this.zzu = 1.0f;
        this.zzv = 1.67f;
        this.zzw = 0.4f;
        this.zzx = 1.33f;
        this.zzy = 0.0f;
        this.zzz = 6.0f;
        this.aaaa = 0.6f;
        this.aaab = 20.21f;
        this.aaac = 0.0f;
        this.aaad = 1.93f;
        this.aaae = 10.0f;
        this.aaaf = 0.73f;
        this.aaag = 0.1f;
        this.aaah = 0.2f;
        this.NumParticles = 200;
        this.aaai = new nmh(1.0f, 1.0f, 1.0f, 1.0f);
        this.aaaj = new nmh(0.2f, 0.2f, 0.1f, 0.0f);
        this.avv = new SFVector3(0.0f, 0.0f, 0.0f);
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

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
        this.znf |= 2;
    }

    @Override
    public SFVector3 getPosition() {
        return this.Position;
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        this.znf |= 4;
    }

    public float jxj() {
        return this.zzm;
    }

    public void aqi(float f) {
        this.zzm = f;
        this.znf |= 8;
    }

    public float jxk() {
        return this.zzn;
    }

    public void aqj(float f) {
        this.zzn = f;
        this.znf |= 0x10;
    }

    public float jxl() {
        return this.zzo;
    }

    public void aqk(float f) {
        this.zzo = f;
        this.znf |= 0x20;
    }

    public float jxm() {
        return this.zzp;
    }

    public void aql(float f) {
        this.zzp = f;
        this.znf |= 0x40;
    }

    public float jxn() {
        return this.zzq;
    }

    public void aqm(float f) {
        this.zzq = f;
        this.znf |= 0x80;
    }

    public float jxo() {
        return this.zzr;
    }

    public void aqn(float f) {
        this.zzr = f;
        this.znf |= 0x100;
    }

    public float jxp() {
        return this.zzs;
    }

    public void aqo(float f) {
        this.zzs = f;
        this.znf |= 0x200;
    }

    public float jxq() {
        return this.zzt;
    }

    public void aqp(float f) {
        this.zzt = f;
        this.znf |= 0x400;
        nhv.aav(0, "SFWorldTri1ParticleSystemObject", "setWind_heading() New WindHeading is: " + f);
    }

    public float jxr() {
        return this.zzu;
    }

    public void aqq(float f) {
        this.zzu = f;
        this.znf |= 0x800;
    }

    public float jxs() {
        return this.zzv;
    }

    public void aqr(float f) {
        this.zzv = f;
        this.znf |= 0x1000;
    }

    public float jxt() {
        return this.zzw;
    }

    public void aqs(float f) {
        this.zzw = f;
        this.znf |= 0x2000;
    }

    public float jxu() {
        return this.zzx;
    }

    public void aqt(float f) {
        this.zzx = f;
        this.znf |= 0x4000;
    }

    public float jxv() {
        return this.zzy;
    }

    public void aqu(float f) {
        this.zzy = f;
        this.znf |= 0x8000;
    }

    public float jxw() {
        return this.zzz;
    }

    public void aqv(float f) {
        this.zzz = f;
        this.znf |= 0x10000;
    }

    public float jxx() {
        return this.aaaa;
    }

    public void aqw(float f) {
        this.aaaa = f;
        this.znf |= 0x20000;
    }

    public float jxy() {
        return this.aaab;
    }

    public void aqx(float f) {
        this.aaab = f;
        this.znf |= 0x40000;
    }

    public float jxz() {
        return this.aaac;
    }

    public void aqy(float f) {
        this.aaac = f;
        this.znf |= 0x80000;
    }

    public float jya() {
        return this.aaad;
    }

    public void aqz(float f) {
        this.aaad = f;
        this.znf |= 0x100000;
    }

    public float jyb() {
        return this.aaae;
    }

    public void ara(float f) {
        this.aaae = f;
        this.znf |= 0x200000;
    }

    public float jyc() {
        return this.aaaf;
    }

    public void arb(float f) {
        this.aaaf = f;
        this.znf |= 0x400000;
    }

    public float jyd() {
        return this.aaag;
    }

    public void arc(float f) {
        this.aaag = f;
        this.znf |= 0x800000;
    }

    public float jye() {
        return this.aaah;
    }

    public void ard(float f) {
        this.aaah = f;
        this.znf |= 0x1000000;
    }

    public SFColorRGBA getStartColor() {
        return new SFColorRGBA(this.aaai.x, this.aaai.y, this.aaai.z, this.aaai.btms);
    }

    public void setStartColor(SFColorRGBA sFColorRGBA) {
        this.aaai.x = sFColorRGBA.r;
        this.aaai.y = sFColorRGBA.g;
        this.aaai.z = sFColorRGBA.b;
        this.aaai.btms = sFColorRGBA.a;
        this.znf |= 0x2000000;
    }

    public SFColorRGBA getEndColor() {
        return new SFColorRGBA(this.aaaj.getX(), this.aaaj.getY(), this.aaaj.getZ(), this.aaaj.qan());
    }

    public void setEndColor(SFColorRGBA sFColorRGBA) {
        this.aaaj.x = sFColorRGBA.r;
        this.aaaj.y = sFColorRGBA.g;
        this.aaaj.z = sFColorRGBA.b;
        this.aaaj.btms = sFColorRGBA.a;
        this.znf |= 0x4000000;
    }

    public int getNumParticles() {
        return this.NumParticles;
    }

    public void setNumParticles(int n) {
        this.NumParticles = n;
        this.znf |= 0x8000000;
    }

    public SFVector3 jhn() {
        return this.avv;
    }

    public void afs(SFVector3 sFVector3) {
        this.avv = sFVector3;
        this.znf |= 0x10000000;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            if (this.MessageDelegator != null) {
                this.aaak = this.MessageDelegator.kbu();
                this.cfm(1);
                this.Initialized = true;
            } else {
                nhv.aav(4, "SFWorldTri1ParticleSystemObject", "initialize() Could not initialize. MessageDelegator was null!");
            }
        }
    }

    @Override
    public void cleanUp() {
        if (this.MessageDelegator != null) {
            this.cfm(2);
        } else {
            nhv.aav(4, "SFWorldTri1ParticleSystemObject", "cleanUp() Could not cleanUp. MessageDelegator was null!");
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 6658) {
            this.aaa((gfe)sFMessageBase);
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

    private void aaa(gfe gfe2) {
        int n = gfe2.lif();
        nhv.aav(0, "SFWorldTri1ParticleSystemObject", "receiveModifyParticleSystemMessage() Received SFModifyTri1ParticleSystemMessage for GUID [" + String.valueOf(this.GUID) + "] and ModifyType[" + n + "]");
        if (n == 2) {
            this.MessageDelegator.aoi(this.GUID);
            return;
        }
        if ((n & 0x2000000) != 0) {
            this.setEndColor(gfe2.getEndColor());
        }
        if ((n & 0x100) != 0) {
            this.aqo(gfe2.jxp());
        }
        if ((n & 0x40) != 0) {
            this.aqm(gfe2.jxn());
        }
        if ((n & 0x20000) != 0) {
            this.aqx(gfe2.jxy());
        }
        if ((n & 0x4000) != 0) {
            this.aqu(gfe2.jxv());
        }
        if ((n & 0x8000) != 0) {
            this.aqv(gfe2.jxw());
        }
        if ((n & 0x10000) != 0) {
            this.aqw(gfe2.jxx());
        }
        if ((n & 8) != 0) {
            this.aqk(gfe2.jxl());
        }
        if ((n & 0x10) != 0) {
            this.aqj(gfe2.jxk());
        }
        if ((n & 4) != 0) {
            this.aqi(gfe2.jxj());
        }
        if ((n & 0x100000) != 0) {
            this.ara(gfe2.jyb());
        }
        if ((n & 0x800000) != 0) {
            this.ard(gfe2.jye());
        }
        if ((n & 0x40000) != 0) {
            this.aqy(gfe2.jxz());
        }
        if ((n & 0x80000) != 0) {
            this.aqz(gfe2.jya());
        }
        if ((n & 0x400000) != 0) {
            this.arc(gfe2.jyd());
        }
        if ((n & 0x200000) != 0) {
            this.arb(gfe2.jyc());
        }
        if ((n & 0x4000000) != 0) {
            this.setNumParticles(gfe2.getNumParticles());
        }
        if ((n & 0x10000000) != 0) {
            this.afs(gfe2.jhn());
        }
        if ((n & 0x1000000) != 0) {
            this.setStartColor(gfe2.getStartColor());
        }
        if ((n & 0x80) != 0) {
            this.aqn(gfe2.jxo());
        }
        if ((n & 0x20) != 0) {
            this.aql(gfe2.jxm());
        }
        if ((n & 0x8000000) != 0) {
            this.setTextureName(gfe2.getTextureName());
        }
        if ((n & 0x2000) != 0) {
            this.aqt(gfe2.jxu());
        }
        if ((n & 0x200) != 0) {
            this.aqp(gfe2.jxq());
        }
        if ((n & 0x400) != 0) {
            this.aqq(gfe2.jxr());
        }
        if ((n & 0x800) != 0) {
            this.aqr(gfe2.jxs());
        }
        if ((n & 0x1000) != 0) {
            this.aqs(gfe2.jxt());
        }
        this.cfm(n);
    }

    protected void cfm(int n) {
        mju mju2 = (mju)this.MessageDelegator.aae(2562);
        mju2.cqz(n);
        mju2.bic(this.ple);
        mju2.blu(this.GUID);
        if (n == 1) {
            mju2.bjk(true);
            if (this.ple != null) {
                mju2.ayg(false);
            } else {
                mju2.ayg(true);
            }
        }
        if ((this.znf & 2) != 0) {
            mju2.cqz(mju2.lif() | 0x8000000);
            mju2.setTextureName(this.TextureName);
        }
        if ((this.znf & 4) != 0) {
            // empty if block
        }
        if ((this.znf & 8) != 0) {
            mju2.cqz(mju2.lif() | 4);
            mju2.aqi(this.zzm);
        }
        if ((this.znf & 0x10) != 0) {
            mju2.cqz(mju2.lif() | 0x10);
            mju2.aqj(this.zzn);
        }
        if ((this.znf & 0x20) != 0) {
            mju2.cqz(mju2.lif() | 8);
            mju2.aqk(this.zzo);
        }
        if ((this.znf & 0x40) != 0) {
            mju2.cqz(mju2.lif() | 0x20);
            mju2.aql(this.zzp);
        }
        if ((this.znf & 0x80) != 0) {
            mju2.cqz(mju2.lif() | 0x40);
            mju2.aqm(this.zzq);
        }
        if ((this.znf & 0x100) != 0) {
            mju2.cqz(mju2.lif() | 0x80);
            mju2.aqn(this.zzr);
        }
        if ((this.znf & 0x200) != 0) {
            mju2.cqz(mju2.lif() | 0x100);
            mju2.aqo(this.zzs);
        }
        if ((this.znf & 0x400) != 0) {
            mju2.cqz(mju2.lif() | 0x200);
            mju2.aqp(this.zzt);
        }
        if ((this.znf & 0x800) != 0) {
            mju2.cqz(mju2.lif() | 0x400);
            mju2.aqq(this.zzu);
        }
        if ((this.znf & 0x1000) != 0) {
            mju2.cqz(mju2.lif() | 0x800);
            mju2.aqr(this.zzv);
        }
        if ((this.znf & 0x2000) != 0) {
            mju2.cqz(mju2.lif() | 0x1000);
            mju2.aqs(this.zzw);
        }
        if ((this.znf & 0x4000) != 0) {
            mju2.cqz(mju2.lif() | 0x2000);
            mju2.aqt(this.zzx);
        }
        if ((this.znf & 0x8000) != 0) {
            mju2.cqz(mju2.lif() | 0x4000);
            mju2.aqu(this.zzy);
        }
        if ((this.znf & 0x10000) != 0) {
            mju2.cqz(mju2.lif() | 0x8000);
            mju2.aqv(this.zzz);
        }
        if ((this.znf & 0x20000) != 0) {
            mju2.cqz(mju2.lif() | 0x10000);
            mju2.aqw(this.aaaa);
        }
        if ((this.znf & 0x40000) != 0) {
            mju2.cqz(mju2.lif() | 0x20000);
            mju2.aqx(this.aaab);
        }
        if ((this.znf & 0x80000) != 0) {
            mju2.cqz(mju2.lif() | 0x40000);
            mju2.aqy(this.aaac);
        }
        if ((this.znf & 0x100000) != 0) {
            mju2.cqz(mju2.lif() | 0x80000);
            mju2.aqz(this.aaad);
        }
        if ((this.znf & 0x200000) != 0) {
            mju2.cqz(mju2.lif() | 0x100000);
            mju2.ara(this.aaae);
        }
        if ((this.znf & 0x400000) != 0) {
            mju2.cqz(mju2.lif() | 0x200000);
            mju2.arb(this.aaaf);
        }
        if ((this.znf & 0x800000) != 0) {
            mju2.cqz(mju2.lif() | 0x400000);
            mju2.arc(this.aaag);
        }
        if ((this.znf & 0x1000000) != 0) {
            mju2.cqz(mju2.lif() | 0x800000);
            mju2.ard(this.aaah);
        }
        if ((this.znf & 0x2000000) != 0) {
            mju2.cqz(mju2.lif() | 0x1000000);
            mju2.aad(this.aaai);
        }
        if ((this.znf & 0x4000000) != 0) {
            mju2.cqz(mju2.lif() | 0x2000000);
            mju2.aae(this.aaaj);
        }
        if ((this.znf & 0x8000000) != 0) {
            mju2.cqz(mju2.lif() | 0x4000000);
            mju2.setNumParticles(this.NumParticles);
        }
        if ((this.znf & 0x10000000) != 0) {
            mju2.cqz(mju2.lif() | 0x10000000);
            mju2.afs(this.avv);
        }
        nhv.aav(0, "SFWorldTri1ParticleSystemObject", "sendTri1ParticleSystemRequest() Modifying Tri1ParticleSystemObject " + String.valueOf(this.GUID) + " and ModifyType [" + n + "]");
        this.MessageDelegator.aaa(mju2);
        this.znf = 0;
    }
}

