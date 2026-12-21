// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ffd
extends SFMessageBase
implements ekp {
    public bpz ahcs;
    public int nhn;

    public static final ffd aaa(fey fey2, SFGUID sFGUID, bpz bpz2, int n) {
        ffd ffd2 = (ffd)fey2.chs(18180);
        ffd2.nhn = n;
        ffd2.aaa(sFGUID, bpz2);
        return ffd2;
    }

    public ffd() {
        super(18180);
    }

    protected final void aaa(SFGUID sFGUID, bpz bpz2) {
        this.aal(net.nlu);
        this.bfa(sFGUID);
        this.ahcs = bpz2;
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

