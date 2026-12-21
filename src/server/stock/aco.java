// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class aco
extends iyg {
    private String Filename;
    private int aeW;
    private int aeX;
    private String aeY;

    public aco(String string, int n2, int n3, String string2) {
        this.Filename = string;
        this.aeW = n2;
        this.aeX = n3;
        this.aeY = string2;
    }

    public aco(String string, int n2, int n3, String string2, Throwable throwable) {
        super(null, throwable);
        this.Filename = string;
        this.aeW = n2;
        this.aeX = n3;
        this.aeY = string2;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return this.Filename + ", Line " + this.aeW + ", Column " + this.aeX + ": " + this.aeY;
    }
}

