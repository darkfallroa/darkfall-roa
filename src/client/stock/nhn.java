// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nhn {
    public static final nho btim = new nho();
    public final String btin;
    public final String btio;

    public nhn(String string, String string2) {
        assert (string != null);
        assert (string2 != null);
        this.btin = string;
        this.btio = string2;
    }

    public String toString() {
        return "[" + this.btin + "=" + this.btio + "]";
    }
}

