// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;

public class klc
extends SFResourceResponseBase {
    SFGUID pt;
    String rX;
    int cW;

    public SFGUID gJ() {
        return this.pt;
    }

    public void y(SFGUID sFGUID) {
        this.pt = sFGUID;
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
}

