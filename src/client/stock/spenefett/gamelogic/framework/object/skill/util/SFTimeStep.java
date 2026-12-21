// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill.util;

import spenefett.gamelogic.framework.object.skill.util.SFTimeStep$CheckTypes;

public class SFTimeStep {
    public final float xud;
    public final float xue;
    public final float xuf;
    public final SFTimeStep$CheckTypes xug;

    public SFTimeStep(float f, float f2, float f3, SFTimeStep$CheckTypes sFTimeStep$CheckTypes) {
        this.xud = f;
        this.xue = f2;
        this.xuf = f3;
        this.xug = sFTimeStep$CheckTypes;
    }

    public boolean anb(float f) {
        switch (this.xug.ordinal()) {
            case 0: {
                return this.xud < f && f < this.xue;
            }
            case 1: {
                return this.xud < f && f <= this.xue;
            }
            case 2: {
                return this.xud <= f && f < this.xue;
            }
            case 3: {
                return this.xud <= f && f <= this.xue;
            }
        }
        return false;
    }
}

