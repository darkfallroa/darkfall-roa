// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ccx {
    public static final ene dyN = new ene();
    public final String Name;
    public final String Value;

    public ccx(String string, String string2) {
        assert (string != null);
        assert (string2 != null);
        this.Name = string;
        this.Value = string2;
    }

    public String toString() {
        return "[" + this.Name + "=" + this.Value + "]";
    }
}

