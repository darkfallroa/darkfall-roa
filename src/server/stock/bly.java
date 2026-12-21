// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class bly
extends lze {
    private jae[] cDY = null;

    public jae[] Sv() {
        return this.cDY;
    }

    public void a(jae[] jaeArray) {
        this.cDY = jaeArray;
    }

    @Override
    public int Sw() {
        return this.cDY.length;
    }

    public final SFVector3 de(float f2) {
        float f3;
        int n2;
        int n3;
        int n4 = this.Sw();
        assert (n4 > 0);
        if (n4 == 1) {
            return this.cDY[0].amJ();
        }
        if (!this.csn()) {
            if (f2 < 0.0f) {
                return this.cDY[0].amJ();
            }
            if (f2 > this.getDuration()) {
                return this.cDY[n4 - 1].amJ();
            }
        }
        if ((n3 = (n2 = this.kn(f3 = izc.q(f2, 0.0f, this.getDuration()))) + 1) >= n4) {
            n3 = 0;
        }
        float f4 = this.a(n2, this.cDY[n2].bmM(), this.cDY[n3].bmN(), f3);
        float f5 = f4 * f4;
        float f6 = f5 * f4;
        SFVector3 sFVector3 = this.cDY[n2].amJ();
        SFVector3 sFVector32 = this.cDY[n3].amJ();
        SFVector3 sFVector33 = this.cDY[n2].bNa();
        SFVector3 sFVector34 = this.cDY[n3].bMZ();
        SFVector3 sFVector35 = null;
        SFVector3 sFVector36 = new SFVector3(sFVector3);
        sFVector36.multiply(2.0f * f6 - 3.0f * f5 + 1.0f);
        sFVector35 = new SFVector3(sFVector33);
        sFVector35.multiply(f6 - 2.0f * f5 + f4);
        sFVector36.add(sFVector35);
        sFVector35 = new SFVector3(sFVector32);
        sFVector35.multiply(-2.0f * f6 + 3.0f * f5);
        sFVector36.add(sFVector35);
        sFVector35 = new SFVector3(sFVector34);
        sFVector35.multiply(f6 - f5);
        sFVector36.add(sFVector35);
        return sFVector36;
    }

    @Override
    public final void Sx() {
        SFVector3 sFVector3;
        Object object;
        Object object2;
        jae jae2;
        int n2 = this.Sw();
        if (n2 < 2) {
            return;
        }
        if (n2 == 2) {
            jae jae3 = this.cDY[0];
            jae jae4 = this.cDY[1];
            SFVector3 sFVector32 = new SFVector3(jae4.amJ());
            sFVector32.subtract(jae3.amJ());
            sFVector32.multiply(1.0f - jae3.bmJ());
            jae3.cv(sFVector32);
            sFVector32 = new SFVector3(jae4.amJ());
            sFVector32.subtract(jae3.amJ());
            sFVector32.multiply(1.0f - jae4.bmJ());
            jae4.cu(sFVector32);
            return;
        }
        for (int i2 = 1; i2 < n2 - 1; ++i2) {
            jae2 = this.cDY[i2 - 1];
            object2 = this.cDY[i2];
            object = this.cDY[i2 + 1];
            sFVector3 = new SFVector3(((jae)object2).amJ());
            sFVector3.subtract(jae2.amJ());
            sFVector3.multiply(1.0f + ((haa)object2).bmL());
            SFVector3 sFVector33 = new SFVector3(((jae)object).amJ());
            sFVector33.subtract(((jae)object2).amJ());
            sFVector33.multiply(1.0f - ((haa)object2).bmL());
            SFVector3 sFVector34 = new SFVector3(sFVector33);
            sFVector34.subtract(sFVector3);
            SFVector3 sFVector35 = new SFVector3(sFVector34);
            sFVector35.multiply(0.5f + 0.5f * ((haa)object2).bmK());
            sFVector35.add(sFVector3);
            sFVector35.multiply(1.0f - ((haa)object2).bmJ());
            ((jae)object2).cu(sFVector35);
            sFVector35 = new SFVector3(sFVector34);
            sFVector35.multiply(0.5f - 0.5f * ((haa)object2).bmK());
            sFVector35.add(sFVector3);
            sFVector35.multiply(1.0f - ((haa)object2).bmJ());
            ((jae)object2).cv(sFVector35);
        }
        jae jae5 = this.cDY[0];
        jae2 = this.cDY[1];
        object2 = new SFVector3(jae2.amJ());
        ((SFVector3)object2).subtract(jae5.amJ());
        ((SFVector3)object2).multiply(1.5f);
        object = new SFVector3(jae2.bMZ());
        ((SFVector3)object).multiply(0.5f);
        ((SFVector3)object2).subtract((SFVector3)object);
        ((SFVector3)object2).multiply(1.0f - jae5.bmJ());
        jae5.cv((SFVector3)object2);
        int n3 = n2 - 1;
        jae2 = this.cDY[n3];
        object2 = this.cDY[n3 - 1];
        object = new SFVector3(jae2.amJ());
        ((SFVector3)object).subtract(((jae)object2).amJ());
        ((SFVector3)object).multiply(1.5f);
        sFVector3 = new SFVector3(((jae)object2).bNa());
        sFVector3.multiply(0.5f);
        ((SFVector3)object).subtract(sFVector3);
        ((SFVector3)object).multiply(1.0f - jae2.bmJ());
        jae2.cu((SFVector3)object);
    }

    @Override
    public lze Sy() {
        bly bly2 = new bly();
        this.a(bly2);
        return bly2;
    }

    @Override
    protected void a(lze lze2) {
        assert (this.cDY != null);
        super.a(lze2);
        bly bly2 = (bly)lze2;
        jae[] jaeArray = new jae[this.cDY.length];
        for (int i2 = 0; i2 < this.cDY.length; ++i2) {
            jaeArray[i2] = (jae)this.cDY[i2].axu();
        }
        bly2.a(jaeArray);
    }
}

