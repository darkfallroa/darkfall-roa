// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;

public class exm
extends SFResourceResponseBase {
    private int cW;
    private String rX;
    private int ResourceType;
    private SFGUID bT = null;

    exm() {
        this.fuk = 1;
    }

    public int getResult() {
        return this.cW;
    }

    public String getErrorString() {
        return this.rX;
    }

    public int br() {
        return this.ResourceType;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }
}

