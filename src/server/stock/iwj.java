// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class iwj {
    public int bu = 0;
    public csb jkn = null;
    public ayz jko = null;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFFunctionInfo: MessageTag=");
        stringBuilder.append(this.bu);
        stringBuilder.append(" SourceObject=");
        stringBuilder.append(this.jko.SourceObjectGUID);
        stringBuilder.append(" TargetObject=");
        stringBuilder.append(this.jko.TargetObjectGUID);
        return stringBuilder.toString();
    }
}

