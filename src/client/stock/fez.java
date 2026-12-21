// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class fez
extends SFMessageBase {
    public bpx[] ahcq;

    public static final fez aaa(fey fey2, SFGUID sFGUID, bpx[] bpxArray) {
        fez fez2 = (fez)fey2.chs(18178);
        fez2.aaa(sFGUID, bpxArray);
        return fez2;
    }

    public fez() {
        super(18178);
    }

    protected void aaa(SFGUID sFGUID, bpx[] bpxArray) {
        this.ahcq = bpxArray;
        this.aal(net.nlu);
        this.bfa(sFGUID);
    }
}

