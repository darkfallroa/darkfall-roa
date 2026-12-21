// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kgb {
    public int cRt = -1;
    public buk kqF = null;

    public kgb cam() {
        kgb kgb2 = new kgb();
        kgb2.cRt = this.cRt;
        return kgb2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLayerSlotNode: LayerSlotNumber=");
        stringBuilder.append(this.cRt);
        if (this.kqF != null) {
            stringBuilder.append(" Item=");
            stringBuilder.append(this.kqF.getGUID());
        }
        return stringBuilder.toString();
    }
}

