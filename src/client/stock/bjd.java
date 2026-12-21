// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

class bjd
implements ndj {
    private final ekn juf = new ekn();
    final /* synthetic */ bja jug;

    bjd(bja bja2) {
        this.jug = bja2;
    }

    public final SFMessageBase atk(int n) {
        SFMessageBase sFMessageBase = this.juf.chs(n);
        sFMessageBase.aal(bja.aac(this.jug));
        return sFMessageBase;
    }

    @Override
    public /* synthetic */ Object atl(int n) {
        return this.atk(n);
    }
}

