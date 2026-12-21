// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;

public class mqo
extends SFResourceResponseBase {
    private nmp[] bmyo;
    private SFGUID agm;
    private String ajso;
    private int agn;

    public mqo() {
        this.bmya = 5;
    }

    public String ezv() {
        return this.ajso;
    }

    public void awd(String string) {
        this.ajso = string;
    }

    public SFGUID qvs() {
        return this.agm;
    }

    public void blt(SFGUID sFGUID) {
        this.agm = sFGUID;
    }

    public int kph() {
        return this.agn;
    }

    public void cib(int n) {
        this.agn = n;
    }

    public nmp[] rnv() {
        return this.bmyo;
    }

    public void aab(nmp[] nmpArray) {
        this.bmyo = nmpArray;
    }
}

