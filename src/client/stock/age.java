// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class age {
    public SFVector3 Position = null;
    public nir Rotation = null;
    public SFVector3 cyx = null;

    public age() {
    }

    public age(age age2) {
        if (age2 == null) {
            return;
        }
        if (age2.Position != null) {
            this.Position = new SFVector3(age2.Position);
        }
        if (age2.Rotation != null) {
            this.Rotation = new nir(age2.Rotation);
        }
        if (age2.cyx != null) {
            this.cyx = new SFVector3(age2.cyx);
        }
    }

    public age apw() {
        return new age(this);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPositionalInfo: Position=");
        stringBuilder.append(this.Position);
        stringBuilder.append(" Rotation=");
        stringBuilder.append(this.Rotation);
        stringBuilder.append(" Velocity=");
        stringBuilder.append(this.cyx);
        return stringBuilder.toString();
    }
}

