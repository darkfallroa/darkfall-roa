// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class man
extends SFMiddlewareMessage {
    private String biwp = null;
    private int agaa = 0;
    private noo biwq = null;

    public String toString() {
        String string = "SFMiddlewareSQLResultMessage ConnectionName=" + this.biwp + " Context=" + this.agaa;
        string = this.biwq == null ? string + " Result=null" : string + " Result=" + String.valueOf(this.biwq);
        return string;
    }

    man() {
        super(260);
    }

    public String qra() {
        return this.biwp;
    }

    public void blg(String string) {
        this.biwp = string;
    }

    public int qqw() {
        return this.agaa;
    }

    public void dmf(int n) {
        this.agaa = n;
    }

    public noo qrc() {
        return this.biwq;
    }

    public void aau(noo noo2) {
        this.biwq = noo2;
    }
}

