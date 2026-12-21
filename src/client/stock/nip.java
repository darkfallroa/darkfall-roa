// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class nip {
    public final int btmc;
    public final boolean btmd;
    public final int btme;
    public final int btmf;
    public final int btmg;
    public final float btmh;
    public final float btmi;
    public final float btmj;
    public final float btmk;
    public int gli = 0;
    public boolean cjwu = false;

    public nip(int n, int n2, int n3, int n4, float f, float f2, float f3, float f4, boolean bl) {
        this.btmc = n;
        this.btme = n2;
        this.btmf = n3;
        this.btmg = n4;
        this.btmh = f;
        this.btmi = f2;
        this.btmj = f3;
        this.btmk = f4;
        this.btmd = bl;
    }

    public nip(nip nip2, int n, boolean bl) {
        this.btmc = n;
        this.gli = nip2.gli;
        this.btme = nip2.btme;
        this.btmf = nip2.btmf;
        this.btmg = nip2.btmg;
        this.btmh = nip2.btmh;
        this.btmi = nip2.btmi;
        this.btmj = nip2.btmj;
        this.btmk = nip2.btmk;
        this.btmd = bl;
    }

    public nip(int n, nmm nmm2, nir nir2, boolean bl) {
        this.btmc = n;
        this.btme = nmm2.bann;
        this.btmf = nmm2.axxb;
        this.btmg = nmm2.buef;
        this.btmh = nir2.x;
        this.btmi = nir2.y;
        this.btmj = nir2.z;
        this.btmk = nir2.btms;
        this.btmd = bl;
    }

    public nip(int n, SFVector3 sFVector3, nir nir2, boolean bl) {
        this.btmc = n;
        this.btme = (int)(65536.0f * sFVector3.x);
        this.btmf = (int)(65536.0f * sFVector3.y);
        this.btmg = (int)(65536.0f * sFVector3.z);
        this.btmh = nir2.x;
        this.btmi = nir2.y;
        this.btmj = nir2.z;
        this.btmk = nir2.btms;
        this.btmd = bl;
    }

    public SFVector3 shh() {
        return new SFVector3((float)this.btme / 65536.0f, (float)this.btmf / 65536.0f, (float)this.btmg / 65536.0f);
    }

    public nmm shi() {
        return new nmm(this.btme, this.btmf, this.btmg);
    }

    public nir shj() {
        return new nir(this.btmh, this.btmi, this.btmj, this.btmk);
    }

    public nip() {
        this.btmc = 0;
        this.btmd = false;
        this.gli = 0;
        this.btmg = 0;
        this.btmf = 0;
        this.btme = 0;
        this.btmk = 0.0f;
        this.btmj = 0.0f;
        this.btmi = 0.0f;
        this.btmh = 0.0f;
    }

    public String toString() {
        return "PhysicsStepNumber=" + this.btmc + ", px=" + this.btme + ", py=" + this.btmf + ", pz=" + this.btmg + ", rx=" + this.btmh + ", ry=" + this.btmi + ", rz=" + this.btmj + ", rw=" + this.btmk + ", ObjectStopped=" + this.btmd + ", TimeSliceNumber=" + this.gli;
    }

    public String fdv() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPositionalData: Position=");
        stringBuilder.append(new SFVector3(this.btme, this.btmf, this.btmg));
        stringBuilder.append(" Rotation=");
        stringBuilder.append(new nir(this.btmh, this.btmi, this.btmj, this.btmk));
        stringBuilder.append(" PhysicsStepNumber=");
        stringBuilder.append(this.btmc);
        stringBuilder.append(" ObjectStopped=");
        stringBuilder.append(this.btmd);
        return stringBuilder.toString();
    }
}

