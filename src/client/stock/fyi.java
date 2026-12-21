// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fyi
extends fxx {
    public static final int ainl = 1;
    public static final int ainm = 2;
    public static final int ainn = 3;
    private boolean ServerObject = true;
    private boolean efy = false;
    private int ObjectType = -1;
    private int nhn = -1;
    private int gyv = -1;
    private int aino = -1;
    private SFGUID eer = null;
    private String efx = null;

    fyi() {
        super(11526);
    }

    @Override
    public boolean ano() {
        return this.ServerObject;
    }

    @Override
    public void ams(boolean bl) {
        this.ServerObject = bl;
    }

    public boolean bdy() {
        return this.efy;
    }

    public void adq(boolean bl) {
        this.efy = bl;
    }

    public int ccj() {
        return this.ObjectType;
    }

    public void amu(int n) {
        this.ObjectType = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public int cck() {
        return this.gyv;
    }

    public void amv(int n) {
        this.gyv = n;
    }

    public int lfs() {
        return this.aino;
    }

    public void cpl(int n) {
        this.aino = n;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public String bdx() {
        return this.efx;
    }

    public void adh(String string) {
        this.efx = string;
    }
}

