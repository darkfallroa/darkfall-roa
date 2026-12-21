// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;

public class mqf
extends SFResourceResponseBase {
    private SFGUID eer = null;
    private String ajso = null;
    private int agn = 0;
    private int bmxn = 0;

    public mqf() {
        this.bmya = 6;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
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

    public int rno() {
        return this.bmxn;
    }

    public void duj(int n) {
        this.bmxn = n;
    }
}

