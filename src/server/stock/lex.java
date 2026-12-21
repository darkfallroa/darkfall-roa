// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lex {
    public static final lex kWs = new lex("");
    private final String Name;

    public lex(String string) {
        assert (string != null);
        this.Name = string;
    }

    public final String getName() {
        return this.Name;
    }

    public String toString() {
        return null;
    }
}

