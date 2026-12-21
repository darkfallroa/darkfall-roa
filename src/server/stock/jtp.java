// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class jtp
extends cxd {
    private SFGUID[] jQq = null;
    private int[] jQr = null;
    private SFVector3[] cKs = null;
    private float[] cKr = null;

    jtp() {
        this.cd(1045);
    }

    public SFGUID[] bUw() {
        return this.jQq;
    }

    public void o(SFGUID[] sFGUIDArray) {
        this.jQq = sFGUIDArray;
    }

    public int[] bUx() {
        return this.jQr;
    }

    public void Y(int[] nArray) {
        this.jQr = nArray;
    }

    public SFVector3[] bFW() {
        return this.cKs;
    }

    public void i(SFVector3[] sFVector3Array) {
        this.cKs = sFVector3Array;
    }

    public float[] bUy() {
        return this.cKr;
    }

    public void k(float[] fArray) {
        this.cKr = fArray;
    }
}

