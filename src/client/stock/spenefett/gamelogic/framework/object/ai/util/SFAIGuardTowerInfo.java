// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

import java.util.Set;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerAttackInfo;
import spenefett.gamelogic.framework.object.ai.util.SFAIGuardTowerInfo$SFGuardTowerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class SFAIGuardTowerInfo {
    private static final int[] jbu = new int[]{SFResourceConstants.uel};
    private static final int[] jbv = new int[]{SFResourceConstants.uen, SFResourceConstants.uep, SFResourceConstants.uem};
    private static final int[] jbw = new int[]{SFResourceConstants.ueq, SFResourceConstants.ueo};
    private final Set jbx = ner.rzl();
    private float jby;
    private int jbz;
    private int Race;
    private float Radius;
    private SFAIGuardTowerInfo$SFGuardTowerTypes jca;

    public void aab(SFAIGuardTowerAttackInfo sFAIGuardTowerAttackInfo) {
        this.jbx.add(sFAIGuardTowerAttackInfo);
    }

    public int asq(int n) {
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucs) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.uci)) {
            int[] nArray;
            for (int n2 : nArray = this.dlv()) {
                if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
                return this.Race;
            }
            return n;
        }
        return SFResourceConstants.ucn;
    }

    public Set dlq() {
        return this.jbx;
    }

    public float dlr() {
        return this.jby;
    }

    public String dls() {
        return SFGamelogicInfo.sby().dww(this.jbz);
    }

    public int dlt() {
        return this.jbz;
    }

    public SFAIGuardTowerInfo$SFGuardTowerTypes dlu() {
        return this.jca;
    }

    public int getRace() {
        return this.Race;
    }

    public SFRaceAlliance bbc() {
        if (this.Race == SFResourceConstants.uen || this.Race == SFResourceConstants.uep || this.Race == SFResourceConstants.uem) {
            return SFRaceAlliance.HUMAN;
        }
        if (this.Race == SFResourceConstants.ueq || this.Race == SFResourceConstants.ueo) {
            return SFRaceAlliance.WOLF;
        }
        if (this.Race == SFResourceConstants.uel) {
            return SFRaceAlliance.ALFAR;
        }
        return SFRaceAlliance.UNKNOWN;
    }

    public float getRadius() {
        return this.Radius;
    }

    public boolean ari(int n) {
        return n != this.Race;
    }

    public void aez(float f) {
        if ((double)f <= 0.0) {
            SFAIConstants.jaj.bro("Global rate of fire cannot be less or equal to 0.0, it will be set to 1.0");
            this.jby = 1.0f;
            return;
        }
        this.jby = f;
    }

    public void asr(int n) {
        this.jbz = n;
    }

    public void aaa(SFAIGuardTowerInfo$SFGuardTowerTypes sFAIGuardTowerInfo$SFGuardTowerTypes) {
        this.jca = sFAIGuardTowerInfo$SFGuardTowerTypes;
    }

    public void setRace(int n) {
        this.Race = n;
    }

    public void setRadius(float f) {
        this.Radius = f;
    }

    private int[] dlv() {
        if (this.Race == SFResourceConstants.uen || this.Race == SFResourceConstants.uep || this.Race == SFResourceConstants.uem) {
            return jbv;
        }
        if (this.Race == SFResourceConstants.ueq || this.Race == SFResourceConstants.ueo) {
            return jbw;
        }
        if (this.Race == SFResourceConstants.uel) {
            return jbu;
        }
        assert (false) : "This tower has not a racial identity";
        return new int[0];
    }
}

