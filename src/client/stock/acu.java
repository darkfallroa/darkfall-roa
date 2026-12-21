// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class acu
extends acf {
    private String Filename;
    private int ahs;
    private int aht;
    private String ahu;

    public acu(String string, int n, int n2, String string2) {
        this.Filename = string;
        this.ahs = n;
        this.aht = n2;
        this.ahu = string2;
    }

    public acu(String string, int n, int n2, String string2, Throwable throwable) {
        super(null, throwable);
        this.Filename = string;
        this.ahs = n;
        this.aht = n2;
        this.ahu = string2;
    }

    @Override
    public String getMessage() {
        assert (super.getMessage() == null);
        return this.Filename + ", Line " + this.ahs + ", Column " + this.aht + ": " + this.ahu;
    }
}

