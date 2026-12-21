// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class msu
extends mtm {
    private SFGUID[] bnes = null;
    private int[] bnet = null;
    private float[] bneu = null;

    public msu() {
        this.bmzb = 529;
    }

    public SFGUID[] rov() {
        return this.bnes;
    }

    public void abb(SFGUID[] sFGUIDArray) {
        this.bnes = sFGUIDArray;
    }

    public int[] row() {
        return this.bnet;
    }

    public void add(int[] nArray) {
        this.bnet = nArray;
    }

    public float[] rox() {
        return this.bneu;
    }

    public void aam(float[] fArray) {
        this.bneu = fArray;
    }
}

