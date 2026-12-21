// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class aad {
    public int UL = 0;
    public float abQ = 0.0f;
    public int wb = 0;
    public boolean abR = false;

    public aad ra() {
        aad aad2 = new aad();
        aad2.UL = this.UL;
        aad2.abQ = this.abQ;
        aad2.wb = this.wb;
        aad2.abR = this.abR;
        return aad2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAnimationData: AnimationState='");
        stringBuilder.append(byg.ku(this.UL));
        stringBuilder.append("' AnimationDuration=");
        stringBuilder.append(this.abQ);
        stringBuilder.append("' StopAnimation=");
        stringBuilder.append(this.abR);
        if (this.wb > 0) {
            stringBuilder.append(" TimeSliceNumber=");
            stringBuilder.append(this.wb);
        }
        return stringBuilder.toString();
    }
}

