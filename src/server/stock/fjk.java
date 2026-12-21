// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFVector3;

public class fjk
extends SFResourceResponseBase {
    private String rX;
    private int cW;
    private SFVector3 gfe;

    public fjk() {
        this.fuk = 2;
    }

    public String getErrorString() {
        return this.rX;
    }

    public int getResult() {
        return this.cW;
    }

    public SFVector3 aQo() {
        return this.gfe;
    }

    public void bf(SFVector3 sFVector3) {
        this.gfe = sFVector3;
    }
}

