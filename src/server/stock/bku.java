// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIWaterMovementState$PairDirection;
import spenefett.util.SFVector3;

public class bku {
    private static final float cAC = 1.5f;
    private static final float cAD = 3.0f;
    public static final float cAE = 30.0f;
    public static final float cAF = 20.0f;
    public static final float cAG = 10.0f;
    public static final float cAH = 5.0f;
    public static final float cAI = -5.0f;
    public static final float cAJ = 0.0f;
    public static final float cAK = 1.0f;
    private static final float cAL = 5.0f;
    public static final float cAM = 20.0f;
    public static final float cAN = 40.0f;
    public static final float cAO = 10.0f;
    public static final float cAP = 8.0f;
    public static final float cAQ = 6.0f;
    public static final float cAR = 5.0f;
    private lzi WU;
    private float cAS;
    private float cAT;
    private boolean cAU;
    private final float cAV = 214.5f;
    private final float cAW = 206.5f;
    private float MD = 214.5f;
    private final SFVector3 cAX;
    private float cAY;
    private float cAZ;
    private float cBa;
    private float cBb;
    private boolean isMoving;
    private ldt[] cBc = new ldt[]{new ldt()};

    public bku(lzi lzi2) {
        this.WU = lzi2;
        this.cBc[0].kq = 0;
        this.cBc[0].Position = null;
        this.cAX = new SFVector3(0.0f, 0.0f, 0.0f);
        this.cAZ = 20.0f;
        this.cBa = 20.0f;
        this.cBb = 8.0f;
        this.cAY = 0.0f;
        this.a(SFAIWaterMovementState$PairDirection.RANDOM);
    }

    private void Fq() {
        if (this.cBc[0] == null) {
            return;
        }
        kam.a(this.cBc, this.WU.ctj(), this.WU.getMessageDelegator(), this.WU.getGUID());
        ++this.cBc[0].kq;
        this.isMoving = true;
    }

    public SFVector3 Qu() {
        SFVector3 sFVector3 = this.cAX.createCopy();
        sFVector3.y += this.cAZ * (1.0f + 0.2f * this.cAT);
        return sFVector3;
    }

    public void cY(boolean bl2) {
        this.MD = bl2 ? 206.5f : 214.5f;
    }

    public void a(SFAIWaterMovementState$PairDirection sFAIWaterMovementState$PairDirection) {
        this.cAS = (float)(2.0 * hpf.btR() * Math.PI);
        this.cAT = hpf.btS();
        if (sFAIWaterMovementState$PairDirection == SFAIWaterMovementState$PairDirection.OPPOSITE) {
            this.cAU = true;
        }
        if (sFAIWaterMovementState$PairDirection == SFAIWaterMovementState$PairDirection.SIMILAR) {
            this.cAU = false;
        }
        if (sFAIWaterMovementState$PairDirection == SFAIWaterMovementState$PairDirection.RANDOM) {
            this.cAU = !(hpf.btR() > 0.5);
        }
    }

    public void Qv() {
        SFVector3 sFVector3 = this.cAX.createCopy();
        SFVector3 sFVector32 = this.cAX.createCopy();
        SFVector3 sFVector33 = new SFVector3(0.0f, 1.0f, 0.0f);
        float f2 = this.cBb * (1.2f - 0.4f * this.cAT);
        float f3 = this.cAZ * (1.1f - 0.2f * this.cAT);
        float f4 = this.cBa * (1.1f - 0.2f * this.cAT);
        this.cAZ += this.cAY;
        sFVector3.x = (float)((double)sFVector3.x + (double)f4 * Math.cos(this.cAS));
        sFVector3.z = (float)((double)sFVector3.z + (double)f4 * Math.sin(this.cAS));
        sFVector32.x = (float)((double)sFVector32.x + (double)f4 * Math.cos((double)this.cAS + Math.PI));
        sFVector32.z = (float)((double)sFVector32.z + (double)f4 * Math.sin((double)this.cAS + Math.PI));
        SFVector3 sFVector34 = SFVector3.cross(sFVector3, sFVector33);
        SFVector3 sFVector35 = SFVector3.cross(sFVector32, sFVector33);
        sFVector34.normalize();
        sFVector35.normalize();
        if (!this.cAU) {
            sFVector35 = sFVector34;
        }
        sFVector3.y += f3;
        sFVector32.y += f3;
        float f5 = this.WU.getPosition().distanceLength(sFVector3);
        float f6 = this.WU.getPosition().distanceLength(sFVector32);
        this.cBc[0].Speed = f2;
        if (f6 > f5) {
            this.cBc[0].Direction = sFVector35;
            this.cBc[0].Position = sFVector32;
        } else {
            this.cBc[0].Direction = sFVector34;
            this.cBc[0].Position = sFVector3;
        }
        this.Qw();
    }

    private void Qw() {
        float f2;
        float f3 = this.WU.ctu().h(this.WU.getPosition(), this.cBc[0].Position) + 5.0f;
        if (f3 > this.cBc[0].Position.y) {
            this.cBc[0].Position.y = f3;
        }
        if ((f2 = this.WU.cts().bZA() - 1.5f) < 0.0f) {
            f2 = 0.0f;
        }
        if (this.cBc[0].Position.y > this.MD - f2) {
            this.cBc[0].Position.y = this.MD - f2;
        }
    }

    public boolean a(SFVector3 sFVector3, float f2, float f3, float f4, float f5) {
        this.cAX.copyFrom(sFVector3);
        float f6 = this.WU.ctu().g(this.cAX, 30.0f);
        if (f6 > this.cAX.y) {
            this.cAX.y = f6;
        }
        if (f6 + 5.0f > this.MD) {
            return false;
        }
        this.cBa = f2;
        this.cAZ = f3;
        this.cBb = f4;
        this.cAY = f5;
        return true;
    }

    public void Qx() {
        kam.d(this.WU.ctj(), this.WU.getMessageDelegator(), this.WU.getGUID());
        this.cBc[0].Position = null;
        this.cBc[0].Direction = null;
        this.isMoving = false;
    }

    public boolean Qy() {
        return false;
    }

    public void Qz() {
        if (!this.isMoving) {
            if (!this.Qy()) {
                this.Qv();
            }
            this.Fq();
        } else {
            if (this.WU.getPosition().distanceLength(this.cBc[0].Position) < 3.0f) {
                this.Qx();
            }
            if (this.cBc[0].Position != null && this.cBc[0].Position.y > this.MD) {
                this.Qx();
            }
        }
    }

    public void terminate() {
        this.WU = null;
        this.cBc = null;
    }
}

