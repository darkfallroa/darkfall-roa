// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ezc
extends fbh
implements ekp {
    private int nhn = -1;
    private boolean isc = false;
    private int agmi = -1;
    private SFGUID[] agev = null;
    private int[] agmj = new int[0];

    ezc() {
        super(13905);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public boolean kue() {
        return this.isc;
    }

    public void awf(boolean bl) {
        this.isc = bl;
    }

    public int kuf() {
        return this.agmi;
    }

    public void cks(int n) {
        this.agmi = n;
    }

    public SFGUID[] kua() {
        return this.agev;
    }

    public void aaq(SFGUID[] sFGUIDArray) {
        this.agev = sFGUIDArray;
    }

    public int[] kug() {
        return this.agmj;
    }

    public void abo(int[] nArray) {
        this.agmj = nArray;
    }
}

