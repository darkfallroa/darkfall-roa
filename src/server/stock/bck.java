// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class bck
extends SFMiddlewareMessage {
    private String bxM = null;
    private String aeO = null;
    private int bxN = 0;

    bck() {
        super(259);
    }

    public String IN() {
        return this.bxM;
    }

    public void dw(String string) {
        this.bxM = string;
    }

    public String getQuery() {
        return this.aeO;
    }

    public void dx(String string) {
        this.aeO = string;
    }

    public int getContext() {
        return this.bxN;
    }

    public void setContext(int n2) {
        this.bxN = n2;
    }
}

