// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.movementstate;

import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.movementstate.SFAIWaterMovementState$PairDirection;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.util.SFVector3;

public class SFAIWaterMovementState {
    private static final float ipv = 1.5f;
    private static final float ipw = 3.0f;
    public static final float ipx = 30.0f;
    public static final float ipy = 20.0f;
    public static final float ipz = 10.0f;
    public static final float iqa = 5.0f;
    public static final float iqb = -5.0f;
    public static final float iqc = 0.0f;
    public static final float iqd = 1.0f;
    private static final float iqe = 5.0f;
    public static final float iqf = 20.0f;
    public static final float iqg = 40.0f;
    public static final float iqh = 10.0f;
    public static final float iqi = 8.0f;
    public static final float iqj = 6.0f;
    public static final float iqk = 5.0f;
    private SFAIMonster ikg;
    private float iok;
    private float iol;
    private boolean iom;
    private final float iql = SFAIConstants.cdyf;
    private final float iqm = this.iql - 8.0f;
    private float iqn = this.iql;
    private final SFVector3 iqo;
    private float iop;
    private float iqp;
    private float ior;
    private float ios;
    private boolean iqq;
    private nfj[] iqr = new nfj[]{new nfj()};

    public SFAIWaterMovementState(SFAIMonster sFAIMonster) {
        this.ikg = sFAIMonster;
        this.iqr[0].jrv = 0;
        this.iqr[0].Position = null;
        this.iqo = new SFVector3(0.0f, 0.0f, 0.0f);
        this.iqp = 20.0f;
        this.ior = 20.0f;
        this.ios = 8.0f;
        this.iop = 0.0f;
        this.aaa(SFAIWaterMovementState$PairDirection.RANDOM);
    }

    private void dby() {
        if (this.iqr[0] == null) {
            return;
        }
        bct.aaa(this.iqr, this.ikg.ctb(), this.ikg.getMessageDelegator(), this.ikg.getGUID());
        ++this.iqr[0].jrv;
        this.iqq = true;
    }

    public SFVector3 ddo() {
        SFVector3 sFVector3 = this.iqo.createCopy();
        sFVector3.y += this.iqp * (1.0f + 0.2f * this.iol);
        return sFVector3;
    }

    public void agr(boolean bl) {
        this.iqn = bl ? this.iqm : this.iql;
    }

    public void aaa(SFAIWaterMovementState$PairDirection sFAIWaterMovementState$PairDirection) {
        this.iok = (float)(2.0 * SFAIConstants.dkv() * Math.PI);
        this.iol = SFAIConstants.dkw();
        if (sFAIWaterMovementState$PairDirection == SFAIWaterMovementState$PairDirection.OPPOSITE) {
            this.iom = true;
        }
        if (sFAIWaterMovementState$PairDirection == SFAIWaterMovementState$PairDirection.SIMILAR) {
            this.iom = false;
        }
        if (sFAIWaterMovementState$PairDirection == SFAIWaterMovementState$PairDirection.RANDOM) {
            this.iom = !(SFAIConstants.dkv() > 0.5);
        }
    }

    public void ddp() {
        SFVector3 sFVector3 = this.iqo.createCopy();
        SFVector3 sFVector32 = this.iqo.createCopy();
        SFVector3 sFVector33 = new SFVector3(0.0f, 1.0f, 0.0f);
        float f = this.ios * (1.2f - 0.4f * this.iol);
        float f2 = this.iqp * (1.1f - 0.2f * this.iol);
        float f3 = this.ior * (1.1f - 0.2f * this.iol);
        this.iqp += this.iop;
        sFVector3.x = (float)((double)sFVector3.x + (double)f3 * Math.cos(this.iok));
        sFVector3.z = (float)((double)sFVector3.z + (double)f3 * Math.sin(this.iok));
        sFVector32.x = (float)((double)sFVector32.x + (double)f3 * Math.cos((double)this.iok + Math.PI));
        sFVector32.z = (float)((double)sFVector32.z + (double)f3 * Math.sin((double)this.iok + Math.PI));
        SFVector3 sFVector34 = SFVector3.cross(sFVector3, sFVector33);
        SFVector3 sFVector35 = SFVector3.cross(sFVector32, sFVector33);
        sFVector34.normalize();
        sFVector35.normalize();
        if (!this.iom) {
            sFVector35 = sFVector34;
        }
        sFVector3.y += f2;
        sFVector32.y += f2;
        float f4 = this.ikg.getPosition().distanceLength(sFVector3);
        float f5 = this.ikg.getPosition().distanceLength(sFVector32);
        this.iqr[0].Speed = f;
        if (f5 > f4) {
            this.iqr[0].Direction = sFVector35;
            this.iqr[0].Position = sFVector32;
        } else {
            this.iqr[0].Direction = sFVector34;
            this.iqr[0].Position = sFVector3;
        }
        this.ddq();
    }

    private void ddq() {
        float f;
        float f2 = this.ikg.cts().aaf(this.ikg.getPosition(), this.iqr[0].Position) + 5.0f;
        if (f2 > this.iqr[0].Position.y) {
            this.iqr[0].Position.y = f2;
        }
        if ((f = this.ikg.ctq().dof() - 1.5f) < 0.0f) {
            f = 0.0f;
        }
        if (this.iqr[0].Position.y > this.iqn - f) {
            this.iqr[0].Position.y = this.iqn - f;
        }
    }

    public boolean aab(SFVector3 sFVector3, float f, float f2, float f3, float f4) {
        this.iqo.copyFrom(sFVector3);
        float f5 = this.ikg.cts().aan(this.iqo, 30.0f);
        if (f5 > this.iqo.y) {
            this.iqo.y = f5;
        }
        if (f5 + 5.0f > this.iqn) {
            return false;
        }
        this.ior = f;
        this.iqp = f2;
        this.ios = f3;
        this.iop = f4;
        return true;
    }

    public void dcb() {
        bct.aaa(this.ikg.ctb(), this.ikg.getMessageDelegator(), this.ikg.getGUID());
        this.iqr[0].Position = null;
        this.iqr[0].Direction = null;
        this.iqq = false;
    }

    public boolean ddr() {
        return false;
    }

    public void dds() {
        if (!this.iqq) {
            if (!this.ddr()) {
                this.ddp();
            }
            this.dby();
        } else {
            if (this.ikg.getPosition().distanceLength(this.iqr[0].Position) < 3.0f) {
                this.dcb();
            }
            if (this.iqr[0].Position != null && this.iqr[0].Position.y > this.iqn) {
                this.dcb();
            }
        }
    }

    public void cww() {
        this.ikg = null;
        this.iqr = null;
    }
}

