// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lgh {
    private String Name = null;
    private int Value = 0;

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public int getValue() {
        return this.Value;
    }

    public void setValue(int n2) {
        this.Value = n2;
    }

    public String toString() {
        return "SFEnumerationItem: Name='" + this.Name + "' Value=" + this.Value;
    }
}

