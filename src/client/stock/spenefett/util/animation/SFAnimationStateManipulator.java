// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util.animation;

import spenefett.util.animation.SFAnimationStateManipulator$AnimStateTypes;

public class SFAnimationStateManipulator
implements Comparable {
    public SFAnimationStateManipulator$AnimStateTypes buhu;
    public float blvq = 1.0f;
    public int buhd;
    public double buhv;
    public boolean aits;
    public float Speed;
    public boolean buhw;
    public boolean buhl;
    public float buhx;
    public int buhi;
    public String SetName;
    public float Length;

    public String toString() {
        return "StartTime = " + this.buhv + ", Animation State [" + this.SetName + "] , ID =" + this.buhd + ", StateType = " + String.valueOf((Object)this.buhu);
    }

    public int compareTo(Object object) {
        if (object instanceof SFAnimationStateManipulator) {
            SFAnimationStateManipulator sFAnimationStateManipulator = (SFAnimationStateManipulator)object;
            if (this.buhv < sFAnimationStateManipulator.buhv) {
                return 1;
            }
            if (this.buhv == sFAnimationStateManipulator.buhv) {
                return 0;
            }
            return -1;
        }
        throw new IllegalArgumentException("Can't compare to this object (" + this.getClass().getSimpleName() + ") to [" + object.getClass().getSimpleName() + "]");
    }

    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (object instanceof SFAnimationStateManipulator) {
            SFAnimationStateManipulator sFAnimationStateManipulator = (SFAnimationStateManipulator)object;
            return this.buhv == sFAnimationStateManipulator.buhv;
        }
        throw new IllegalArgumentException("Can't compare to this object (" + this.getClass().getSimpleName() + ") to [" + object.getClass().getSimpleName() + "]");
    }
}

