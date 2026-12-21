// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class asd {
    public int glg = 0;
    public float glh = 0.0f;
    public int gli = 0;
    public boolean glj = false;

    public asd bzi() {
        asd asd2 = new asd();
        asd2.glg = this.glg;
        asd2.glh = this.glh;
        asd2.gli = this.gli;
        asd2.glj = this.glj;
        return asd2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAnimationData: AnimationState='");
        stringBuilder.append(nnk.dzk(this.glg));
        stringBuilder.append("' AnimationDuration=");
        stringBuilder.append(this.glh);
        stringBuilder.append("' StopAnimation=");
        stringBuilder.append(this.glj);
        if (this.gli > 0) {
            stringBuilder.append(" TimeSliceNumber=");
            stringBuilder.append(this.gli);
        }
        return stringBuilder.toString();
    }
}

