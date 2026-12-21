// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gxh
extends gxv {
    private int ajwp = 0;
    private String akav = null;
    private String akaw = null;

    public gxh() {
        super(11020);
    }

    public int log() {
        return this.ajwp;
    }

    public void ctw(int n) {
        this.ajwp = n;
    }

    public String los() {
        return this.akav;
    }

    public void awm(String string) {
        this.akav = string;
    }

    public String lot() {
        return this.akaw;
    }

    public void awn(String string) {
        this.akaw = string;
    }

    @Override
    public String toString() {
        return "Module: " + this.akav + ", DebugString: " + this.akaw;
    }
}

