// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;

public class ll
extends SFResourceResponseBase {
    private SFGUID bT = null;
    private String rX = null;
    private int cW = 0;
    private int rY = 0;

    public ll() {
        this.fuk = 6;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public String getErrorString() {
        return this.rX;
    }

    public void S(String string) {
        this.rX = string;
    }

    public int getResult() {
        return this.cW;
    }

    public void aM(int n2) {
        this.cW = n2;
    }

    public int hP() {
        return this.rY;
    }

    public void aN(int n2) {
        this.rY = n2;
    }
}

