// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class ekn
extends SFMiddlewareMessage {
    private String bxM = null;
    private int bxN = 0;
    private hsy fqe = null;

    public String toString() {
        String string = "SFMiddlewareSQLResultMessage ConnectionName=" + this.bxM + " Context=" + this.bxN;
        string = this.fqe == null ? string + " Result=null" : string + " Result=" + this.fqe;
        return string;
    }

    ekn() {
        super(260);
    }

    public String IN() {
        return this.bxM;
    }

    public void dw(String string) {
        this.bxM = string;
    }

    public int getContext() {
        return this.bxN;
    }

    public void setContext(int n2) {
        this.bxN = n2;
    }

    public hsy aDP() {
        return this.fqe;
    }

    public void c(hsy hsy2) {
        this.fqe = hsy2;
    }
}

