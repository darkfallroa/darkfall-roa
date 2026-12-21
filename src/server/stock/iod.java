// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class iod {
    private static final boolean Xi = false;
    private final bga dTF;
    private boolean Xg = false;
    private boolean jai = false;
    private float jaj = 0.0f;
    private float jak = 0.0f;
    private float jal = 0.0f;
    private SFVector3 jam = null;
    private double jan = -1.0;
    private static final double jao = 0.5;

    public iod(bga bga2) {
        this.dTF = bga2;
    }

    public boolean pU() {
        return this.Xg;
    }

    public boolean LJ() {
        return this.jai;
    }

    public float LH() {
        return this.jal;
    }

    public void bHS() {
        SFVector3 sFVector3 = this.dTF.pY().bu().getPosition();
        if (this.jaj <= sFVector3.getY()) {
            this.jaj = sFVector3.getY();
        }
    }

    public void bI(int n2, int n3) {
        switch (n3) {
            case 1: 
            case 5: {
                this.jai = true;
                this.jam = this.dTF.pY().bu().getPosition();
                this.jaj = this.jam.getY();
                this.jak = 0.0f;
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                switch (n2) {
                    case 1: 
                    case 5: {
                        this.bHS();
                        this.bHT();
                        this.resetProperties();
                    }
                }
                break;
            }
            case 4: {
                if (!this.jai) break;
                this.resetProperties();
                break;
            }
            default: {
                return;
            }
        }
    }

    public void jg() {
        this.Xg = true;
    }

    public void di(float f2) {
        this.jal = f2;
        if (this.jai && this.jak < f2) {
            this.jak = f2;
        }
    }

    public void resetProperties() {
        this.Xg = false;
        this.jai = false;
        this.jaj = 0.0f;
        this.jak = 0.0f;
        this.jal = 0.0f;
        this.jam = null;
    }

    private void bHT() {
        SFVector3 sFVector3 = this.dTF.pY().bu().Js();
        float f2 = this.jaj - sFVector3.getY();
        if (f2 <= 0.0f) {
            return;
        }
        if (this.jak <= 0.0f) {
            return;
        }
        boolean bl2 = this.dTF.LI().bXT();
        azt azt2 = this.dTF.pg();
        if (this.dTF.pY() instanceof drx) {
            drx drx2 = (drx)this.dTF.pY();
            assert (drx2.getMessageDelegator() != null);
            if (this.jan + 0.5 > drx2.getMessageDelegator().yx().TotalTime) {
                return;
            }
            this.jan = drx2.getMessageDelegator().yx().TotalTime;
            if (bl2) {
                drx2.a(f2, this.jak, azt2.brU);
            } else {
                drx2.b(f2, this.jak, azt2.brT);
            }
        } else if (this.dTF.pY() instanceof jnb) {
            jnb jnb2 = (jnb)this.dTF.pY();
            assert (jnb2.getMessageDelegator() != null);
            if (this.jan + 0.5 > jnb2.getMessageDelegator().yx().TotalTime) {
                return;
            }
            this.jan = jnb2.getMessageDelegator().yx().TotalTime;
            if (bl2) {
                jnb2.a(f2, this.jak, azt2.brU);
            } else {
                jnb2.b(f2, this.jak, azt2.brT);
            }
        } else if (this.dTF.pY() instanceof ber) {
            ber ber2 = (ber)this.dTF.pY();
            assert (ber2.getMessageDelegator() != null);
            if (this.jan + 0.5 > ber2.getMessageDelegator().yx().TotalTime) {
                return;
            }
            this.jan = ber2.getMessageDelegator().yx().TotalTime;
            if (bl2) {
                ber2.a(f2, this.jak, azt2.brU);
            } else {
                ber2.b(f2, this.jak, azt2.brT);
            }
        } else {
            return;
        }
    }
}

