// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mq {
    public final int vS;
    public final boolean vT;
    public final int vU;
    public final int vV;
    public final int vW;
    public final float vX;
    public final float vY;
    public final float vZ;
    public final float wa;
    public int wb = 0;

    public mq(int n2, int n3, int n4, int n5, float f2, float f3, float f4, float f5, boolean bl2) {
        this.vS = n2;
        this.vU = n3;
        this.vV = n4;
        this.vW = n5;
        this.vX = f2;
        this.vY = f3;
        this.vZ = f4;
        this.wa = f5;
        this.vT = bl2;
    }

    public mq(mq mq2, int n2, boolean bl2) {
        this.vS = n2;
        this.wb = mq2.wb;
        this.vU = mq2.vU;
        this.vV = mq2.vV;
        this.vW = mq2.vW;
        this.vX = mq2.vX;
        this.vY = mq2.vY;
        this.vZ = mq2.vZ;
        this.wa = mq2.wa;
        this.vT = bl2;
    }

    public mq(int n2, eog eog2, jei jei2, boolean bl2) {
        this.vS = n2;
        this.vU = eog2.x;
        this.vV = eog2.y;
        this.vW = eog2.fur;
        this.vX = jei2.x;
        this.vY = jei2.y;
        this.vZ = jei2.z;
        this.wa = jei2.jxk;
        this.vT = bl2;
    }

    public mq(int n2, SFVector3 sFVector3, jei jei2, boolean bl2) {
        this.vS = n2;
        this.vU = (int)(65536.0f * sFVector3.x);
        this.vV = (int)(65536.0f * sFVector3.y);
        this.vW = (int)(65536.0f * sFVector3.z);
        this.vX = jei2.x;
        this.vY = jei2.y;
        this.vZ = jei2.z;
        this.wa = jei2.jxk;
        this.vT = bl2;
    }

    public SFVector3 jH() {
        return new SFVector3((float)this.vU / 65536.0f, (float)this.vV / 65536.0f, (float)this.vW / 65536.0f);
    }

    public eog jI() {
        return new eog(this.vU, this.vV, this.vW);
    }

    public jei jJ() {
        return new jei(this.vX, this.vY, this.vZ, this.wa);
    }

    public mq() {
        this.vS = 0;
        this.vT = false;
        this.wb = 0;
        this.vW = 0;
        this.vV = 0;
        this.vU = 0;
        this.wa = 0.0f;
        this.vZ = 0.0f;
        this.vY = 0.0f;
        this.vX = 0.0f;
    }

    public String toString() {
        return "PhysicsStepNumber=" + this.vS + ", px=" + this.vU + ", py=" + this.vV + ", pz=" + this.vW + ", rx=" + this.vX + ", ry=" + this.vY + ", rz=" + this.vZ + ", rw=" + this.wa + ", ObjectStopped=" + this.vT + ", TimeSliceNumber=" + this.wb;
    }

    public String jK() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPositionalData: Position=");
        stringBuilder.append(new SFVector3(this.vU, this.vV, this.vW));
        stringBuilder.append(" Rotation=");
        stringBuilder.append(new jei(this.vX, this.vY, this.vZ, this.wa));
        stringBuilder.append(" PhysicsStepNumber=");
        stringBuilder.append(this.vS);
        stringBuilder.append(" ObjectStopped=");
        stringBuilder.append(this.vT);
        return stringBuilder.toString();
    }
}

