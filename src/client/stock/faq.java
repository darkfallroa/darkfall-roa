// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class faq
extends fbh
implements ekp {
    private int nhn = -1;
    private String[] aghr = null;
    private SFGUID[] fux = null;

    public faq() {
        super(13936);
    }

    public String[] kuu() {
        return this.aghr;
    }

    public void aay(String[] stringArray) {
        this.aghr = stringArray;
    }

    public SFGUID[] btb() {
        return this.fux;
    }

    public void aac(SFGUID[] sFGUIDArray) {
        this.fux = sFGUIDArray;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }
}

