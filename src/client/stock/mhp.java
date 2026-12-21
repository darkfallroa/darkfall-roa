// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mhp
extends mhj {
    public static final int bkrr = 1;
    public static final int bkrs = 2;
    public static final int bkrt = 1;
    public static final int bkru = 2;
    public static final int bkrv = 4;
    private int bkrw = 0;
    private int bkrx = 0;
    private float Length = 0.0f;
    private boolean bkry = true;
    private boolean bkrz = false;
    private int ahkz = -1;
    private int ahla = -1;
    private SFVector3 avv = null;
    private SFVector3 Direction = null;
    private nir Rotation = null;
    private boolean bksa = true;
    public boolean bksb = false;
    public boolean bksc = false;

    mhp() {
        this.clt(2818);
    }

    public int rde() {
        return this.bkrw;
    }

    public void dpn(int n) {
        this.bkrw = n;
    }

    public int rdf() {
        return this.bkrx;
    }

    public void dpo(int n) {
        this.bkrx = n;
    }

    public int lac() {
        return this.ahkz;
    }

    public void cnd(int n) {
        this.ahkz = n;
    }

    public int lad() {
        return this.ahla;
    }

    public void cne(int n) {
        this.ahla = n;
    }

    public SFVector3 jhn() {
        return this.avv;
    }

    public void afs(SFVector3 sFVector3) {
        this.avv = sFVector3;
    }

    public SFVector3 jho() {
        return this.Direction;
    }

    public void agl(SFVector3 sFVector3) {
        this.Direction = sFVector3;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public float getLength() {
        return this.Length;
    }

    public void setLength(float f) {
        this.Length = f;
    }

    public boolean rdg() {
        return this.bkry;
    }

    public void bme(boolean bl) {
        this.bkry = bl;
    }

    public boolean rdh() {
        return this.bkrz;
    }

    public void bmf(boolean bl) {
        this.bkrz = bl;
    }

    public boolean rdi() {
        return this.bksa;
    }

    public void bmg(boolean bl) {
        this.bksa = bl;
    }
}

