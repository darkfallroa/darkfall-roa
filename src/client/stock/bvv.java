// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class bvv {
    public int nhn = 0;
    public bvx nho = null;
    public foo nhp = null;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFFunctionInfo: MessageTag=");
        stringBuilder.append(this.nhn);
        stringBuilder.append(" SourceObject=");
        stringBuilder.append(this.nhp.SourceObjectGUID);
        stringBuilder.append(" TargetObject=");
        stringBuilder.append(this.nhp.TargetObjectGUID);
        return stringBuilder.toString();
    }
}

