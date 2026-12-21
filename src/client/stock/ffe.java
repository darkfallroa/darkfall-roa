// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class ffe
extends SFMessageBase {
    public bpz ahcs;
    public int nhn;

    public static final ffe aaa(ndj ndj2, bpz bpz2) {
        assert (bpz2 != null);
        assert (bpz2.mfc != null);
        ffe ffe2 = (ffe)ndj2.atl(18181);
        ffe2.bfa(net.nlu);
        ffe2.ahcs = bpz2;
        return ffe2;
    }

    public ffe() {
        super(18181);
    }
}

