// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ceq {
    public int gpe = -1;
    public cdi orn = null;

    public ceq fss() {
        ceq ceq2 = new ceq();
        ceq2.gpe = this.gpe;
        return ceq2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLayerSlotNode: LayerSlotNumber=");
        stringBuilder.append(this.gpe);
        if (this.orn != null) {
            stringBuilder.append(" Item=");
            stringBuilder.append(this.orn.getGUID());
        }
        return stringBuilder.toString();
    }
}

