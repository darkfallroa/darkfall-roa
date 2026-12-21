// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class mjo
extends mje {
    private SFGUID[] bldj = null;
    private int[] bldk = null;
    private SFVector3[] aghs = null;
    private float[] bldl = null;

    mjo() {
        this.clt(1045);
    }

    public SFGUID[] rfw() {
        return this.bldj;
    }

    public void aaz(SFGUID[] sFGUIDArray) {
        this.bldj = sFGUIDArray;
    }

    public int[] rfx() {
        return this.bldk;
    }

    public void acx(int[] nArray) {
        this.bldk = nArray;
    }

    public SFVector3[] laf() {
        return this.aghs;
    }

    public void aaf(SFVector3[] sFVector3Array) {
        this.aghs = sFVector3Array;
    }

    public float[] rfy() {
        return this.bldl;
    }

    public void aaj(float[] fArray) {
        this.bldl = fArray;
    }
}

