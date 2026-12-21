// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class lfb {
    private final float kWB = 0.05f;
    private final double kWC = 0.08;
    private final double kWD = 1.0;
    private double kWE = 1.5707963267948966;
    private double kWF = 2.0;
    private double kWG = 7.0;
    private double kWH;
    private SFGUID cmv;
    private SFGUID GUID;
    private final eqw fbu;
    private SFVector3 kWI = new SFVector3();
    private SFVector3 Position;
    private float dsl;
    private float kWJ;
    private boolean aHj;
    private final t kWK = new t(12, 4);
    private final t kWL = new t(60, 20);
    private final t kWM = new t(60, 20);
    private exv MessageDelegator;
    private int vS;

    public SFVector3 getPosition() {
        return this.Position;
    }

    public float aas() {
        return this.dsl;
    }

    public void bT(double d2) {
        this.kWF = d2;
    }

    public void oC(boolean bl2) {
        this.aHj = bl2;
    }

    public void bU(double d2) {
        this.kWG = d2;
    }

    public void bV(double d2) {
        this.kWE = d2;
    }

    public boolean ckK() {
        return this.MessageDelegator == null || this.GUID == null || this.cmv == null;
    }

    public void a(exv exv2, SFGUID sFGUID, SFGUID sFGUID2) {
        this.MessageDelegator = exv2;
        this.GUID = sFGUID;
        this.cmv = sFGUID2;
    }

    public lfb(SFVector3 sFVector3, float f2, eqw eqw2) {
        this.fbu = eqw2;
        this.vS = 0;
        this.Position = sFVector3.createCopy();
        this.dsl = f2;
        this.kWH = 0.0;
    }

    private void cW(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return;
        }
        if (this.fbu == null) {
            return;
        }
        float f2 = this.fbu.aHp();
        SFVector3 sFVector32 = sFVector3.createCopy();
        sFVector32.x = (float)((double)sFVector32.x - (double)f2 * Math.sin(this.dsl));
        sFVector32.z = (float)((double)sFVector32.z - (double)f2 * Math.cos(this.dsl));
        sFVector32.y = this.fbu.aU(sFVector32);
        if (sFVector32.y == -3.4028235E38f || sFVector3.y == -3.4028235E38f) {
            return;
        }
        sFVector32.subtract(sFVector3);
        sFVector32.normalize();
        this.kWJ = 0.8f * (float)this.kWM.b(this.vS, Math.asin(sFVector32.y));
    }

    private void cX(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return;
        }
        if (this.fbu == null) {
            return;
        }
        float f2 = this.fbu.aU(sFVector3);
        if (f2 == -3.4028235E38f) {
            return;
        }
        sFVector3.y = f2;
    }

    private void bW(double d2) {
        if (d2 > 0.08 * this.kWH) {
            d2 = 0.08 * this.kWH;
        }
        this.Position.x = (float)((double)this.Position.x - d2 * Math.sin(this.dsl));
        this.Position.z = (float)((double)this.Position.z - d2 * Math.cos(this.dsl));
        float f2 = this.Position.y;
        this.cX(this.Position);
        this.Position.y = 0.05f + (float)this.kWK.b(this.vS, this.Position.y);
    }

    private void oD(boolean bl2) {
        this.kWH = this.kWF;
        if (bl2) {
            this.kWH = this.kWG;
        }
        double d2 = Math.max(0.0, Math.cos(this.kWJ));
        this.kWH = Math.max(this.kWF / 4.0, d2 * this.kWH);
        this.kWH = this.kWL.b(this.vS, this.kWH);
    }

    private boolean jT(float f2) {
        boolean bl2 = false;
        float f3 = (float)(0.08 * this.kWE);
        float f4 = f2 - this.dsl;
        while ((double)f4 > Math.PI) {
            f4 = (float)((double)f4 - Math.PI * 2);
        }
        while ((double)f4 < -Math.PI) {
            f4 = (float)((double)f4 + Math.PI * 2);
        }
        if ((double)Math.abs(f4) >= 0.7853981633974483) {
            bl2 = true;
        }
        if (f4 > f3) {
            f4 = f3;
        }
        if (f4 < -f3) {
            f4 = -f3;
        }
        this.dsl += f4;
        while ((double)this.dsl > Math.PI) {
            this.dsl = (float)((double)this.dsl - Math.PI * 2);
        }
        while ((double)this.dsl < -Math.PI) {
            this.dsl = (float)((double)this.dsl + Math.PI * 2);
        }
        return bl2;
    }

    public boolean bX(double d2) {
        int n2 = dgt.ab(d2) + 10;
        if (this.vS == 0) {
            this.vS = n2;
        }
        if (this.vS < n2 - 1) {
            this.vS += 2;
            return true;
        }
        return false;
    }

    public boolean a(SFVector2 sFVector2, boolean bl2) {
        if (sFVector2 == null) {
            return false;
        }
        this.kWI.x = sFVector2.x - this.Position.x;
        this.kWI.y = 0.0f;
        this.kWI.z = sFVector2.y - this.Position.z;
        double d2 = this.kWI.length();
        this.oD(bl2);
        boolean bl3 = this.jT(hpf.cg(this.kWI));
        this.bW(d2);
        double d3 = 1.0;
        if (bl3) {
            d3 = Math.max(d3, 0.1 + this.kWH / this.kWE);
        }
        this.cW(this.Position);
        return d2 < d3;
    }

    public void ckL() {
        if (this.cmv == null) {
            return;
        }
        if (this.MessageDelegator == null) {
            return;
        }
        if (this.GUID == null) {
            return;
        }
        bmi bmi2 = (bmi)this.MessageDelegator.a(1039, this.GUID, this.cmv);
        bmi2.aDQ = 3;
        bmi2.Position = this.Position.createCopy();
        float f2 = 0.0f;
        if (this.aHj) {
            f2 = izc.r(this.kWJ, -0.7853982f, 0.7853982f);
        }
        bmi2.Rotation = new jei(f2, this.dsl, 0.0f);
        bmi2.vS = this.vS;
        this.MessageDelegator.y(bmi2);
    }
}

