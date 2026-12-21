// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class igf {
    public int ID;
    public String bD;
    public int ResourceType;
    public SFVector3 Position;
    public boolean dCB;

    public igf bDK() {
        igf igf2 = new igf();
        igf2.ID = this.ID;
        igf2.bD = this.bD;
        igf2.ResourceType = this.ResourceType;
        igf2.Position = this.Position.createCopy();
        igf2.dCB = this.dCB;
        return igf2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ID=");
        stringBuilder.append(this.ID);
        stringBuilder.append(" ResourceType=");
        stringBuilder.append(this.ResourceType);
        stringBuilder.append(" Position=");
        if (this.Position == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append(this.Position);
        }
        if (this.dCB) {
            stringBuilder.append(" UserAnnotation=true");
        } else {
            stringBuilder.append(" UserAnnotation=false");
        }
        stringBuilder.append(" Text=");
        if (this.bD == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append("'" + this.bD + "'");
        }
        return stringBuilder.toString();
    }
}

