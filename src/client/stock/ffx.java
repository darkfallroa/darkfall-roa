// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ffx
extends fgl
implements ekp {
    private int nhn = -1;
    private SFGUID ahev = null;
    private SFGUID lpz = null;
    private String ahew = null;
    private SFGUID ahfd = null;
    private String lvc = null;
    private String lvd = null;
    private int ahfe = -1;
    private double lnr = -1.0;
    private long lvj = -1L;
    private SFVector3[] lsl = null;
    private String[] lsk = null;
    private int[] lvi = null;
    private boolean lvq;
    private int lve;

    ffx() {
        super(19971);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFGUID kxo() {
        return this.ahev;
    }

    public void bgy(SFGUID sFGUID) {
        this.ahev = sFGUID;
    }

    public SFGUID kxp() {
        return this.lpz;
    }

    public void bgz(SFGUID sFGUID) {
        this.lpz = sFGUID;
    }

    public String kxq() {
        return this.ahew;
    }

    public void auz(String string) {
        this.ahew = string;
    }

    public SFGUID kxr() {
        return this.ahfd;
    }

    public void bha(SFGUID sFGUID) {
        this.ahfd = sFGUID;
    }

    public double eij() {
        return this.lnr;
    }

    public void adb(double d) {
        this.lnr = d;
    }

    public String kxs() {
        return this.lvc;
    }

    public void ava(String string) {
        this.lvc = string;
    }

    public String kxt() {
        return this.lvd;
    }

    public void avb(String string) {
        this.lvd = string;
    }

    public int kxu() {
        return this.ahfe;
    }

    public void cml(int n) {
        this.ahfe = n;
    }

    public long kxv() {
        return this.lvj;
    }

    public void abk(long l) {
        this.lvj = l;
    }

    public SFVector3[] elq() {
        return this.lsl;
    }

    public void aab(SFVector3[] sFVector3Array) {
        this.lsl = sFVector3Array;
    }

    public String[] elp() {
        return this.lsk;
    }

    public void aah(String[] stringArray) {
        this.lsk = stringArray;
    }

    public final int[] kxw() {
        return this.lvi;
    }

    public final void abx(int[] nArray) {
        this.lvi = nArray;
    }

    public final boolean kxx() {
        return this.lvq;
    }

    public final void awn(boolean bl) {
        this.lvq = bl;
    }

    public final int kxy() {
        return this.lve;
    }

    public final void cmm(int n) {
        this.lve = n;
    }
}

