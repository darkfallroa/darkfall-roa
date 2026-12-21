// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class epp
extends ept
implements ekp {
    private int nhn = -1;
    private SFGUID afsz = null;
    private String afta = null;
    private String aftb = null;
    private String fjk = null;

    epp() {
        super(21508);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public String awc() {
        return this.fjk;
    }

    public void acy(String string) {
        this.fjk = string;
    }

    public String kqu() {
        return this.afta;
    }

    public void aun(String string) {
        this.afta = string;
    }

    public SFGUID kqv() {
        return this.afsz;
    }

    public void bgi(SFGUID sFGUID) {
        this.afsz = sFGUID;
    }

    public String kqw() {
        return this.aftb;
    }

    public void auo(String string) {
        this.aftb = string;
    }
}

