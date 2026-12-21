// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.tactics;

import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAIPetTacticBase$FallState;
import spenefett.gamelogic.framework.object.ai.monster.tactics.SFAITactic;
import spenefett.util.SFVector3;

public abstract class SFAIPetTacticBase
extends SFAITactic {
    protected static final double cdfp = 10.0;
    protected static final double cdfq = 2.0;
    protected static final float cdfr = 1.6f;
    protected static final float cdfs = 1.5f;
    protected double ccjm = 0.0;
    protected double sjz = 0.0;
    protected float cdft = Float.MAX_VALUE;
    protected boolean cdfu = false;
    private int cdfv = 0;
    private int cdfw = 0;
    private double ciqu = 0.0;
    private boolean ciqv = false;
    private int ciqw = 0;

    protected final void una() {
        this.ccjm = 0.0;
        this.cdft = Float.MAX_VALUE;
    }

    protected final void aad(float f, double d) {
        if (this.ccjm == 0.0) {
            this.ccjm = d;
        }
        if (f < this.cdft - 0.5f || f <= 2.5f) {
            this.cdft = f;
            this.ccjm = d;
        }
    }

    protected final boolean bcp(float f) {
        return f > 40.0f;
    }

    protected final boolean aae(float f, double d) {
        return d - this.ccjm > 6.0 && f > 5.0f;
    }

    protected final boolean aaa(SFVector3 sFVector3, SFVector3 sFVector32, String string) {
        if (sFVector32 == null || this.ikg.ifr == null) {
            return false;
        }
        return false;
    }

    protected final SFAIPetTacticBase$FallState aaa(SFVector3 sFVector3, SFVector3 sFVector32, double d, String string) {
        if (this.ciqv) {
            return SFAIPetTacticBase$FallState.GIVE_UP;
        }
        if (sFVector3 == null || sFVector32 == null) {
            return SFAIPetTacticBase$FallState.NONE;
        }
        if (sFVector3.y - sFVector32.y <= 10.0f) {
            return SFAIPetTacticBase$FallState.NONE;
        }
        if (this.ciqu > 0.0 && d - this.ciqu < 2.0) {
            return SFAIPetTacticBase$FallState.NONE;
        }
        this.ciqu = d;
        ++this.cdfw;
        if (this.cdfw > 3) {
            this.ciqv = true;
            nhv.aav(5, string, "execute() pet " + String.valueOf(this.ikg.ctc()) + " fell through the world " + this.cdfw + " times (self=" + String.valueOf(sFVector32) + " owner=" + String.valueOf(sFVector3) + "); giving up and removing it.");
            this.ikg.ahf("Pet keeps falling through the world");
            return SFAIPetTacticBase$FallState.GIVE_UP;
        }
        nhv.aav(3, string, "execute() pet " + String.valueOf(this.ikg.ctc()) + " fell through the world (drop=" + (sFVector3.y - sFVector32.y) + "m, rescue " + this.cdfw + "/3); returning it to heel.");
        return SFAIPetTacticBase$FallState.RESCUE;
    }

    protected final boolean aad(double d, boolean bl) {
        double d2 = bl ? 10.0 : 2.0;
        return this.sjz > 0.0 && d - this.sjz < d2;
    }

    protected final void aaa(String string, boolean bl, boolean bl2, float f, SFVector3 sFVector3, double d) {
        if (this.cdfv >= 5) {
            return;
        }
        ++this.cdfv;
        nhv.aav(3, string, "execute() teleporting pet " + String.valueOf(this.ikg.ctc()) + " reason=" + (bl ? "fell-through" : (bl2 ? "far" : "stuck")) + " dist=" + f + " self=" + String.valueOf(this.ikg.getPosition()) + " owner=" + String.valueOf(sFVector3) + " sinceProgress=" + (d - this.ccjm) + "s" + (this.cdfv == 5 ? " (further teleports for this pet will not be logged)" : ""));
    }

    protected final SFVector3 alj(SFVector3 sFVector3) {
        SFVector3 sFVector32 = qbt.aat(sFVector3, this.ikg.cte().cyk());
        if (sFVector32 != null) {
            return sFVector32;
        }
        return sFVector3.createCopy();
    }

    protected final void ajw(double d) {
        this.sjz = d;
        this.cdft = Float.MAX_VALUE;
        this.ccjm = d;
        this.cdfu = true;
    }

    @Override
    public SFVector3 ddv() {
        return this.ikg.cte().cbw();
    }

    @Override
    public boolean ddy() {
        return false;
    }
}

