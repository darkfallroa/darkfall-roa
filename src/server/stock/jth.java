// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.animation.SFAnimationStateManipulator$AnimStateTypes;

public class jth
implements Comparable {
    public SFAnimationStateManipulator$AnimStateTypes jQh;
    public float iQI = 1.0f;
    public int lW;
    public double jQi;
    public boolean amM;
    public float Speed;
    public boolean jQj;
    public boolean me;
    public float jQk;
    public int mb;
    public String SetName;
    public float Length;

    public String toString() {
        return "StartTime = " + this.jQi + ", Animation State [" + this.SetName + "] , ID =" + this.lW + ", StateType = " + (Object)((Object)this.jQh);
    }

    public int compareTo(Object object) {
        if (object instanceof jth) {
            jth jth2 = (jth)object;
            if (this.jQi < jth2.jQi) {
                return 1;
            }
            if (this.jQi == jth2.jQi) {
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
        if (object instanceof jth) {
            jth jth2 = (jth)object;
            return this.jQi == jth2.jQi;
        }
        throw new IllegalArgumentException("Can't compare to this object (" + this.getClass().getSimpleName() + ") to [" + object.getClass().getSimpleName() + "]");
    }
}

