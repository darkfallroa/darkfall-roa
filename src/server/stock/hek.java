// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class hek {
    public int Type = 0;
    public String Name = null;
    public String PrefixName = null;
    public String PostfixName = null;

    public abstract float getEnchantmentMagnitude();

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": Name='");
        stringBuilder.append(this.Name);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    public void validate() {
        if (this.Type <= 0) {
            throw new iyg("Type is invalid.");
        }
        if (this.Name == null || this.Name.trim().equals("")) {
            throw new iyg("Name is invalid.");
        }
        if (this.needsPrefixOrPostfixName()) {
            if (this.PrefixName == null) {
                throw new iyg("PrefixName is invalid.");
            }
            if (this.PostfixName == null) {
                throw new iyg("PostfixName is invalid.");
            }
            if (this.PrefixName.trim().equals("")) {
                this.PrefixName = null;
            }
            if (this.PostfixName.trim().equals("")) {
                this.PostfixName = null;
            }
        }
    }

    protected boolean needsPrefixOrPostfixName() {
        return true;
    }
}

