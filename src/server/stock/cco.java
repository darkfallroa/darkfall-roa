// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIAirMovementState$PairDirection;
import spenefett.util.SFVector3;

public class cco {
    private static final float cAD = 10.0f;
    public static final float dxV = 80.0f;
    public static final float dxW = 15.0f;
    public static final float dxX = 50.0f;
    public static final float dxY = -15.0f;
    public static final float dxZ = 150.0f;
    public static final float cAE = 130.0f;
    public static final float cAF = 100.0f;
    public static final float cAG = 85.0f;
    public static final float dya = 50.0f;
    public static final float cAH = 10.0f;
    public static final float cAI = -10.0f;
    public static final float cAJ = 0.0f;
    public static final float dyb = 35.0f;
    public static final float dyc = 25.0f;
    public static final float dyd = 20.0f;
    public static final float dye = 10.0f;
    public static final float cAN = 160.0f;
    private ldt[] dyf = new ldt[]{new ldt()};
    private lzi WU;
    private float cAS;
    private float cAT;
    private boolean cAU;
    private boolean dyg;
    private final SFVector3 cAX;
    private float cAY;
    private float dyh;
    private float cBa;
    private float cBb;
    private boolean dyi;
    private double dyj;

    public cco(lzi lzi2) {
        this.WU = lzi2;
        this.dyf[0].kq = 0;
        this.dyf[0].Position = null;
        this.cAX = new SFVector3(0.0f, 0.0f, 0.0f);
        this.dyh = 50.0f;
        this.cBa = 100.0f;
        this.cBb = 25.0f;
        this.cAY = 0.0f;
        this.a(SFAIAirMovementState$PairDirection.RANDOM);
        this.dyi = false;
        this.dyj = -1.0;
    }

    private void Fq() {
        kam.a(this.dyf, this.WU.ctj(), this.WU.getMessageDelegator(), this.WU.getGUID());
    }

    public void ei(boolean bl2) {
        if (!this.abG()) {
            this.ej(bl2);
            this.Fq();
        } else if (this.WU.getPosition().distanceLength(this.dyf[0].Position) < 10.0f) {
            this.Qx();
        }
    }

    public SFVector3 abF() {
        SFVector3 sFVector3 = this.cAX.createCopy();
        sFVector3.y += this.dyh * (1.0f + 0.2f * this.cAT);
        return sFVector3;
    }

    public boolean abG() {
        return this.dyf[0].Position != null;
    }

    public void a(SFAIAirMovementState$PairDirection sFAIAirMovementState$PairDirection) {
        this.cAS = (float)(2.0 * hpf.btR() * Math.PI);
        this.cAT = hpf.btS();
        this.dyg = false;
        if (sFAIAirMovementState$PairDirection == SFAIAirMovementState$PairDirection.DIRECT) {
            this.dyg = true;
        }
        if (sFAIAirMovementState$PairDirection == SFAIAirMovementState$PairDirection.OPPOSITE) {
            this.cAU = true;
        }
        if (sFAIAirMovementState$PairDirection == SFAIAirMovementState$PairDirection.SIMILAR) {
            this.cAU = false;
        }
        if (sFAIAirMovementState$PairDirection == SFAIAirMovementState$PairDirection.RANDOM) {
            this.cAU = !(hpf.btR() > 0.5);
        }
    }

    public void ej(boolean bl2) {
        float f2;
        SFVector3 sFVector3;
        SFVector3 sFVector32;
        SFVector3 sFVector33 = this.cAX.createCopy();
        SFVector3 sFVector34 = this.cAX.createCopy();
        SFVector3 sFVector35 = new SFVector3(0.0f, 1.0f, 0.0f);
        float f3 = this.cBb * (1.0f - 0.2f * this.cAT);
        float f4 = this.dyh * (1.0f + 0.2f * this.cAT);
        float f5 = this.cBa * (1.0f - 0.2f * this.cAT);
        this.dyh += this.cAY;
        sFVector33.x = (float)((double)sFVector33.x + (double)f5 * Math.cos(this.cAS));
        sFVector33.z = (float)((double)sFVector33.z + (double)f5 * Math.sin(this.cAS));
        sFVector34.x = (float)((double)sFVector34.x + (double)f5 * Math.cos((double)this.cAS + Math.PI));
        sFVector34.z = (float)((double)sFVector34.z + (double)f5 * Math.sin((double)this.cAS + Math.PI));
        if (this.dyg) {
            sFVector32 = SFVector3.subtract(sFVector33, this.WU.getPosition());
            sFVector3 = SFVector3.subtract(sFVector34, this.WU.getPosition());
            sFVector32.normalize();
            sFVector3.normalize();
        } else {
            SFVector3 sFVector36 = SFVector3.subtract(sFVector33, this.cAX);
            SFVector3 sFVector37 = SFVector3.subtract(sFVector34, this.cAX);
            sFVector36.normalize();
            sFVector37.normalize();
            sFVector32 = SFVector3.cross(sFVector36, sFVector35);
            sFVector3 = SFVector3.cross(sFVector37, sFVector35);
            sFVector32.normalize();
            sFVector3.normalize();
            if (!this.cAU) {
                sFVector3 = sFVector32;
            }
        }
        sFVector33.y += f4;
        sFVector34.y += f4;
        float f6 = this.WU.getPosition().distanceLength(sFVector33);
        float f7 = this.WU.getPosition().distanceLength(sFVector34);
        this.dyf[0].Speed = f3;
        if (f7 > f6) {
            this.dyf[0].Direction = sFVector3;
            this.dyf[0].Position = sFVector34;
        } else {
            this.dyf[0].Direction = sFVector32;
            this.dyf[0].Position = sFVector33;
        }
        if (bl2 && (f2 = this.WU.ctu().h(this.WU.getPosition(), this.dyf[0].Position) + 15.0f) > this.dyf[0].Position.y) {
            this.dyf[0].Position.y = f2;
        }
    }

    public void b(SFVector3 sFVector3, float f2, float f3, float f4, float f5) {
        if (sFVector3 == null) {
            return;
        }
        this.cAX.copyFrom(sFVector3);
        float f6 = this.WU.ctu().g(this.cAX, 130.0f);
        if (f6 > -3.4028235E38f) {
            this.cAX.y = f6;
        }
        this.cBa = f2;
        this.dyh = f3;
        this.cBb = f4;
        this.cAY = f5;
    }

    public void Qx() {
        kam.d(this.WU.ctj(), this.WU.getMessageDelegator(), this.WU.getGUID());
        this.dyf[0].Position = null;
        this.dyf[0].Direction = null;
    }

    public void terminate() {
        this.WU = null;
        this.dyf = null;
    }

    public void abH() {
        this.WU.hl(590188);
        this.dyi = false;
    }

    public void abI() {
        this.WU.hl(590189);
        this.dyi = false;
    }

    public void abJ() {
        this.WU.hl(590275);
        this.dyi = false;
    }

    public void abK() {
        this.WU.hl(590276);
        this.dyi = false;
    }

    public void abL() {
        boolean bl2;
        if (this.dyf[0].Position == null) {
            return;
        }
        if (this.dyj < 0.0) {
            this.dyj = this.WU.ayN().TotalTime;
        }
        if (this.WU.ayN().TotalTime < this.dyj + 5.0) {
            return;
        }
        this.dyj = this.WU.ayN().TotalTime;
        boolean bl3 = bl2 = this.dyf[0].Position.y < this.WU.getPosition().y;
        if (Math.random() < 0.2) {
            bl2 = false;
        }
        if (bl2 == this.dyi) {
            return;
        }
        this.dyi = bl2;
        if (this.dyi) {
            this.WU.hl(590187);
        } else {
            this.WU.hl(590185);
        }
    }
}

