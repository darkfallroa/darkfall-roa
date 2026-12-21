// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;

public class edr
extends SFResourceResponseBase {
    private ov[] fgc;
    private SFGUID pt;
    private String rX;
    private int cW;

    public edr() {
        this.fuk = 5;
    }

    public String getErrorString() {
        return this.rX;
    }

    public void S(String string) {
        this.rX = string;
    }

    public SFGUID gJ() {
        return this.pt;
    }

    public void y(SFGUID sFGUID) {
        this.pt = sFGUID;
    }

    public int getResult() {
        return this.cW;
    }

    public void aM(int n2) {
        this.cW = n2;
    }

    public ov[] aAU() {
        return this.fgc;
    }

    public void b(ov[] ovArray) {
        this.fgc = ovArray;
    }
}

