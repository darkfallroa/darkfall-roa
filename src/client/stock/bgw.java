// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class bgw {
    public int ID;
    public String gnq;
    public int ResourceType;
    public int aigi;
    public SFVector3 Position;
    public boolean gnr;

    public bgw dqr() {
        bgw bgw2 = new bgw();
        bgw2.ID = this.ID;
        bgw2.gnq = this.gnq;
        bgw2.ResourceType = this.ResourceType;
        bgw2.aigi = this.aigi;
        bgw2.Position = this.Position.createCopy();
        bgw2.gnr = this.gnr;
        return bgw2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ID=");
        stringBuilder.append(this.ID);
        stringBuilder.append(" ResourceType=");
        stringBuilder.append(this.ResourceType);
        if (this.aigi != 0) {
            stringBuilder.append(" ComplexQuestID=");
            stringBuilder.append(this.aigi);
        }
        stringBuilder.append(" Position=");
        if (this.Position == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append(this.Position);
        }
        if (this.gnr) {
            stringBuilder.append(" UserAnnotation=true");
        } else {
            stringBuilder.append(" UserAnnotation=false");
        }
        stringBuilder.append(" Text=");
        if (this.gnq == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append("'" + this.gnq + "'");
        }
        return stringBuilder.toString();
    }
}

