// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class fua {
    public boolean gUk = false;

    public abstract boolean kP(int var1);

    public abstract String getPropertyName();

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SaveAttributeValue=");
        stringBuilder.append(this.gUk);
        return stringBuilder.toString();
    }
}

