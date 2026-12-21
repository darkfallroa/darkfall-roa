// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dph {
    public SFVector3 Position = null;
    public jei Rotation = null;
    public SFVector3 Vt = null;

    public dph() {
    }

    public dph(dph dph2) {
        if (dph2 == null) {
            return;
        }
        if (dph2.Position != null) {
            this.Position = new SFVector3(dph2.Position);
        }
        if (dph2.Rotation != null) {
            this.Rotation = new jei(dph2.Rotation);
        }
        if (dph2.Vt != null) {
            this.Vt = new SFVector3(dph2.Vt);
        }
    }

    public dph asf() {
        return new dph(this);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPositionalInfo: Position=");
        stringBuilder.append(this.Position);
        stringBuilder.append(" Rotation=");
        stringBuilder.append(this.Rotation);
        stringBuilder.append(" Velocity=");
        stringBuilder.append(this.Vt);
        return stringBuilder.toString();
    }
}

