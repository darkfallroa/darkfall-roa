// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.movementstate;

import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIAirMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.util.SFVector3;

public class SFAIAirMovementState {
    private static final float inq = 10.0f;
    public static final float inr = 80.0f;
    public static final float ins = 15.0f;
    public static final float inu = 50.0f;
    public static final float inv = -15.0f;
    public static final float inw = 150.0f;
    public static final float inx = 130.0f;
    public static final float iny = 100.0f;
    public static final float inz = 85.0f;
    public static final float ioa = 50.0f;
    public static final float iob = 10.0f;
    public static final float ioc = -10.0f;
    public static final float iod = 0.0f;
    public static final float ioe = 35.0f;
    public static final float iof = 25.0f;
    public static final float iog = 20.0f;
    public static final float ioh = 10.0f;
    public static final float ioi = 160.0f;
    private nfj[] ioj = new nfj[]{new nfj()};
    private SFAIMonster ikg;
    private float iok;
    private float iol;
    private boolean iom;
    private boolean ion;
    private final SFVector3 ioo;
    private float iop;
    private float ioq;
    private float ior;
    private float ios;
    private boolean iot;
    private double iou;

    public SFAIAirMovementState(SFAIMonster sFAIMonster) {
        this.ikg = sFAIMonster;
        this.ioj[0].jrv = 0;
        this.ioj[0].Position = null;
        this.ioo = new SFVector3(0.0f, 0.0f, 0.0f);
        this.ioq = 50.0f;
        this.ior = 100.0f;
        this.ios = 25.0f;
        this.iop = 0.0f;
        this.aaa(SFAIAirMovementState$PairDirection.RANDOM);
        this.iot = false;
        this.iou = -1.0;
    }

    private void dby() {
        bct.aaa(this.ioj, this.ikg.ctb(), this.ikg.getMessageDelegator(), this.ikg.getGUID());
    }

    public void agm(boolean bl) {
        if (!this.dca()) {
            this.agn(bl);
            this.dby();
        } else if (this.ikg.getPosition().distanceLength(this.ioj[0].Position) < 10.0f) {
            this.dcb();
        }
    }

    public SFVector3 dbz() {
        SFVector3 sFVector3 = this.ioo.createCopy();
        sFVector3.y += this.ioq * (1.0f + 0.2f * this.iol);
        return sFVector3;
    }

    public boolean dca() {
        return this.ioj[0].Position != null;
    }

    public void aaa(SFAIAirMovementState$PairDirection sFAIAirMovementState$PairDirection) {
        this.iok = (float)(2.0 * SFAIConstants.dkv() * Math.PI);
        this.iol = SFAIConstants.dkw();
        this.ion = false;
        if (sFAIAirMovementState$PairDirection == SFAIAirMovementState$PairDirection.DIRECT) {
            this.ion = true;
        }
        if (sFAIAirMovementState$PairDirection == SFAIAirMovementState$PairDirection.OPPOSITE) {
            this.iom = true;
        }
        if (sFAIAirMovementState$PairDirection == SFAIAirMovementState$PairDirection.SIMILAR) {
            this.iom = false;
        }
        if (sFAIAirMovementState$PairDirection == SFAIAirMovementState$PairDirection.RANDOM) {
            this.iom = !(SFAIConstants.dkv() > 0.5);
        }
    }

    public void agn(boolean bl) {
        float f;
        SFVector3 sFVector3;
        SFVector3 sFVector32;
        SFVector3 sFVector33 = this.ioo.createCopy();
        SFVector3 sFVector34 = this.ioo.createCopy();
        SFVector3 sFVector35 = new SFVector3(0.0f, 1.0f, 0.0f);
        float f2 = this.ios * (1.0f - 0.2f * this.iol);
        float f3 = this.ioq * (1.0f + 0.2f * this.iol);
        float f4 = this.ior * (1.0f - 0.2f * this.iol);
        this.ioq += this.iop;
        sFVector33.x = (float)((double)sFVector33.x + (double)f4 * Math.cos(this.iok));
        sFVector33.z = (float)((double)sFVector33.z + (double)f4 * Math.sin(this.iok));
        sFVector34.x = (float)((double)sFVector34.x + (double)f4 * Math.cos((double)this.iok + Math.PI));
        sFVector34.z = (float)((double)sFVector34.z + (double)f4 * Math.sin((double)this.iok + Math.PI));
        if (this.ion) {
            sFVector32 = SFVector3.subtract(sFVector33, this.ikg.getPosition());
            sFVector3 = SFVector3.subtract(sFVector34, this.ikg.getPosition());
            sFVector32.normalize();
            sFVector3.normalize();
        } else {
            SFVector3 sFVector36 = SFVector3.subtract(sFVector33, this.ioo);
            SFVector3 sFVector37 = SFVector3.subtract(sFVector34, this.ioo);
            sFVector36.normalize();
            sFVector37.normalize();
            sFVector32 = SFVector3.cross(sFVector36, sFVector35);
            sFVector3 = SFVector3.cross(sFVector37, sFVector35);
            sFVector32.normalize();
            sFVector3.normalize();
            if (!this.iom) {
                sFVector3 = sFVector32;
            }
        }
        sFVector33.y += f3;
        sFVector34.y += f3;
        float f5 = this.ikg.getPosition().distanceLength(sFVector33);
        float f6 = this.ikg.getPosition().distanceLength(sFVector34);
        this.ioj[0].Speed = f2;
        if (f6 > f5) {
            this.ioj[0].Direction = sFVector3;
            this.ioj[0].Position = sFVector34;
        } else {
            this.ioj[0].Direction = sFVector32;
            this.ioj[0].Position = sFVector33;
        }
        if (bl && this.ikg.cts() != null && (f = this.ikg.cts().aaf(this.ikg.getPosition(), this.ioj[0].Position) + 15.0f) > this.ioj[0].Position.y) {
            this.ioj[0].Position.y = f;
        }
    }

    public void aaa(SFVector3 sFVector3, float f, float f2, float f3, float f4) {
        float f5;
        if (sFVector3 == null) {
            return;
        }
        this.ioo.copyFrom(sFVector3);
        if (this.ikg.cts() != null && (f5 = this.ikg.cts().aan(this.ioo, 130.0f)) > -3.4028235E38f) {
            this.ioo.y = f5;
        }
        this.ior = f;
        this.ioq = f2;
        this.ios = f3;
        this.iop = f4;
    }

    public void dcb() {
        bct.aaa(this.ikg.ctb(), this.ikg.getMessageDelegator(), this.ikg.getGUID());
        this.ioj[0].Position = null;
        this.ioj[0].Direction = null;
    }

    public void cww() {
        this.ikg = null;
        this.ioj = null;
    }

    public void dcc() {
        this.ikg.arj(590188);
        this.iot = false;
    }

    public void dcd() {
        this.ikg.arj(590189);
        this.iot = false;
    }

    public void dce() {
        this.ikg.arj(590275);
        this.iot = false;
    }

    public void dcf() {
        this.ikg.arj(590276);
        this.iot = false;
    }

    public void aaa(SFVector3 sFVector3, float f, int n) {
        if (sFVector3 == null) {
            return;
        }
        bcv.aaa(sFVector3, f, n, this.ikg.ctc(), this.ikg.getMessageDelegator(), this.ikg.getGUID());
    }

    public void umz() {
        if (this.iou < 0.0) {
            this.iou = this.ikg.ctu().TotalTime;
        }
        if (this.ikg.ctu().TotalTime < this.iou + 5.0) {
            return;
        }
        this.iou = this.ikg.ctu().TotalTime;
        this.ikg.arj(590185);
    }

    public void dcg() {
        boolean bl;
        if (this.ioj[0].Position == null) {
            return;
        }
        if (this.iou < 0.0) {
            this.iou = this.ikg.ctu().TotalTime;
        }
        if (this.ikg.ctu().TotalTime < this.iou + 5.0) {
            return;
        }
        this.iou = this.ikg.ctu().TotalTime;
        boolean bl2 = bl = this.ioj[0].Position.y < this.ikg.getPosition().y;
        if (Math.random() < 0.2) {
            bl = false;
        }
        if (bl == this.iot) {
            return;
        }
        this.iot = bl;
        if (this.iot) {
            this.ikg.arj(590187);
        } else {
            this.ikg.arj(590185);
        }
    }
}

