// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ffz
extends fgl
implements ekp {
    public static final int ahfo = 0;
    public static final int ahfp = 1;
    public static final int ahfq = 2;
    public static final int ahfr = 3;
    public static final int ahfs = 4;
    private int nhn = -1;
    private boolean afsd = false;
    private SFGUID esz = null;
    private String fjk = null;
    private int ahft = 0;
    private double abks = 0.0;

    ffz() {
        super(19972);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public boolean kqb() {
        return this.afsd;
    }

    public void avm(boolean bl) {
        this.afsd = bl;
    }

    public SFGUID auz() {
        return this.esz;
    }

    public void ahp(SFGUID sFGUID) {
        this.esz = sFGUID;
    }

    public String awc() {
        return this.fjk;
    }

    public void acy(String string) {
        this.fjk = string;
    }

    public final int kyl() {
        return this.ahft;
    }

    public final void cmp(int n) {
        this.ahft = n;
    }

    public final double kym() {
        return this.abks;
    }

    public final void agk(double d) {
        this.abks = d;
    }
}

