// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerAttackInfo$ValidTargets;
import spenefett.util.SFGamelogicInfo;

public class SFAIGuardTowerAttackInfo {
    private final int jbp;
    private float Magnitude;
    private final float jbq;
    private final int jbr;
    private final SFAIGuardTowerAttackInfo$ValidTargets jbs;

    public SFAIGuardTowerAttackInfo(String string, String string2, float f, float f2, SFAIGuardTowerAttackInfo$ValidTargets sFAIGuardTowerAttackInfo$ValidTargets) {
        this.jbp = SFGamelogicInfo.sbv().arm(string);
        this.jbr = (Integer)SFGamelogicInfo.scb().get(string2);
        this.Magnitude = f;
        this.jbq = f2;
        this.jbs = sFAIGuardTowerAttackInfo$ValidTargets;
    }

    public int dll() {
        return this.jbp;
    }

    public float cfg() {
        return this.Magnitude;
    }

    public void acc(float f) {
        this.Magnitude = f;
    }

    public float dlm() {
        return this.jbq;
    }

    public int dln() {
        return this.jbr;
    }

    public SFAIGuardTowerAttackInfo$ValidTargets dlo() {
        return this.jbs;
    }
}

