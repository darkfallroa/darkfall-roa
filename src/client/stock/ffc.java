// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ffc
extends SFMessageBase
implements ekp {
    public bpx ahcr;
    public int nhn;

    public static final ffc aaa(fey fey2, SFGUID sFGUID, bpx bpx2) {
        ffc ffc2 = (ffc)fey2.chs(18179);
        ffc2.aaa(sFGUID, bpx2);
        return ffc2;
    }

    public ffc() {
        super(18179);
    }

    protected final void aaa(SFGUID sFGUID, bpx bpx2) {
        this.aal(sFGUID);
        this.bfa(net.nlu);
        this.ahcr = bpx2;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    @Override
    public int hqo() {
        return this.nhn;
    }
}

