// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFVector3;

public class mqh
extends SFResourceResponseBase {
    private String ajso;
    private int agn;
    private SFVector3 bmxo;

    public mqh() {
        this.bmya = 2;
    }

    public String ezv() {
        return this.ajso;
    }

    public int kph() {
        return this.agn;
    }

    public SFVector3 rnp() {
        return this.bmxo;
    }

    public void aiu(SFVector3 sFVector3) {
        this.bmxo = sFVector3;
    }
}

