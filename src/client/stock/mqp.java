// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;

public class mqp
extends SFResourceResponseBase {
    SFGUID agm;
    String ajso;
    int agn;

    public SFGUID qvs() {
        return this.agm;
    }

    public void blt(SFGUID sFGUID) {
        this.agm = sFGUID;
    }

    public String ezv() {
        return this.ajso;
    }

    public void awd(String string) {
        this.ajso = string;
    }

    public int kph() {
        return this.agn;
    }

    public void cib(int n) {
        this.agn = n;
    }
}

