// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class epj
extends epb
implements ekp {
    public static int afst = 1;
    public static int afsu = 2;
    private int nhn = -1;
    private bpi afsv;
    private SFGUID afsw = SFGUID.DUMMY_GUID;

    epj() {
        super(17431);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public bpi kqt() {
        return this.afsv;
    }

    public void aaa(bpi bpi2) {
        this.afsv = bpi2;
    }

    public SFGUID fkx() {
        return this.afsw;
    }

    public void aru(SFGUID sFGUID) {
        this.afsw = sFGUID;
    }
}

