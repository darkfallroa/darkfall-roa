// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.tactics;

import spenefett.gamelogic.framework.object.ai.monster.SFAIMonster;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAIDiggerIdleTactic$SFAITeleportState;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic$SFAITacticType;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.SFAIGenericPhysicalObjectAnimator;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFVector3;

public class SFAIDiggerIdleTactic
extends SFAITactic {
    private final SFAIGenericPhysicalObjectAnimator iqw;
    private final double iqx;
    private boolean iqy;
    private SFVector3 ego;
    private SFAIDiggerIdleTactic$SFAITeleportState iqz;

    public SFAIDiggerIdleTactic(SFAIMonster sFAIMonster, SFAITactic$SFAITacticType sFAITactic$SFAITacticType, boolean bl) {
        this.ikg = sFAIMonster;
        this.isw = sFAITactic$SFAITacticType;
        this.ist = 4.0;
        this.iqx = this.ikg.ctu().TotalTime;
        this.iqy = false;
        if (!bl && this.ikg.cug()) {
            this.ikg.arj(65908);
            int n = (int)(this.ikg.getGUID().getGUID() + (long)(31 * SFResourceConstants.udi));
            this.ikg.ark(n);
            bfu.dlj().aaa(n, SFResourceConstants.udi, this.ikg.getPosition().createCopy(), this.ikg.getRotation().shs());
            this.iqw = new SFAIGenericPhysicalObjectAnimator(n, 4.0, 0.0, -0.3f, -2.5f);
            this.iqw.ack(1.0);
        } else {
            this.iqw = null;
        }
        this.ikg.arl(2);
    }

    private SFVector3 dea() {
        if (this.ikg.cte().cbw() == null) {
            return null;
        }
        SFVector3 sFVector3 = this.ikg.cte().cbw().createCopy();
        float f = (float)(Math.PI * 2 * SFAIConstants.dkv());
        float f2 = 1.0f + SFAIConstants.dkw();
        sFVector3.x = (float)((double)sFVector3.x + (double)f2 * Math.cos(f));
        sFVector3.y += 1.0f;
        sFVector3.z = (float)((double)sFVector3.z + (double)f2 * Math.sin(f));
        return sFVector3;
    }

    void deb() {
        this.ikg.aaa("Digger teleport random", null, -1, false);
        this.iqz = SFAIDiggerIdleTactic$SFAITeleportState.COMPLETED;
    }

    void ace(SFVector3 sFVector3) {
        this.ikg.aaa("Digger teleport on target", sFVector3, -1, false);
        this.iqz = SFAIDiggerIdleTactic$SFAITeleportState.COMPLETED;
    }

    @Override
    public boolean aac(SFVector3 sFVector3, boolean bl) {
        if (this.iqz != SFAIDiggerIdleTactic$SFAITeleportState.WAITING) {
            return false;
        }
        if (this.ego == null) {
            return false;
        }
        if (!this.ego.equals(sFVector3)) {
            return false;
        }
        if (bl) {
            this.ace(this.ego);
        } else {
            this.deb();
        }
        return true;
    }

    @Override
    public boolean ddu() {
        if (this.iqw != null) {
            this.iqw.aad(this.ikg.getPosition(), true);
        }
        if (this.ikg.cuf()) {
            if (this.ikg.ctu().TotalTime < this.iqx + 0.8) {
                return this.dfo();
            }
            if (!this.iqy) {
                this.ikg.arj(65908);
                this.iqy = true;
            }
        }
        if (this.ikg.ctu().TotalTime < this.iqx + 2.5) {
            return true;
        }
        this.ikg.cvf();
        this.ikg.cvl();
        if (this.ikg.ctu().TotalTime < this.iqx + 3.0) {
            return true;
        }
        if (this.iqz == SFAIDiggerIdleTactic$SFAITeleportState.READY) {
            this.ego = this.dea();
            if (!this.ikg.aby(this.ego)) {
                this.deb();
            } else {
                this.iqz = SFAIDiggerIdleTactic$SFAITeleportState.WAITING;
            }
        }
        return this.dfo();
    }

    @Override
    public SFVector3 ddv() {
        return null;
    }

    @Override
    public void initialize() {
        this.ikg.aaa(false, null);
        this.dfv();
        this.iqz = SFAIDiggerIdleTactic$SFAITeleportState.READY;
    }

    @Override
    public String ddw() {
        return "DIGGER IDLE";
    }

    @Override
    public boolean ddy() {
        return true;
    }
}

