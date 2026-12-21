// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class erh
extends erv
implements ekp {
    private int nhn = -1;
    private SFGUID[] afvo = null;
    private String[] afvp = null;
    private boolean[] afvq = null;
    private boolean[] afvr = null;
    private int edf = -1;
    private int edg = -1;

    erh() {
        super(12834);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFGUID[] krg() {
        return this.afvo;
    }

    public void aam(SFGUID[] sFGUIDArray) {
        this.afvo = sFGUIDArray;
    }

    public String[] krh() {
        return this.afvp;
    }

    public void aaw(String[] stringArray) {
        this.afvp = stringArray;
    }

    public boolean[] kri() {
        return this.afvq;
    }

    public void aah(boolean[] blArray) {
        this.afvq = blArray;
    }

    public int fzc() {
        return this.edf;
    }

    public void cji(int n) {
        this.edf = n;
    }

    public int fzd() {
        return this.edg;
    }

    public void cjj(int n) {
        this.edg = n;
    }

    public boolean[] krj() {
        return this.afvr;
    }

    public void aai(boolean[] blArray) {
        this.afvr = blArray;
    }
}

