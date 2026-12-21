// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ikp {
    public int JK = 0;
    public int aOE = 0;
    public int JL = 0;
    public boolean iVa = false;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFOperationParameters: Mode='");
        stringBuilder.append(bwm.jL(this.JK));
        stringBuilder.append("' PreviousModeValue='");
        stringBuilder.append(bwm.N(this.JK, this.aOE));
        stringBuilder.append("' NewModeValue='");
        stringBuilder.append(bwm.N(this.JK, this.JL));
        stringBuilder.append("' ForwardUpdate=");
        stringBuilder.append(this.iVa);
        return stringBuilder.toString();
    }
}

