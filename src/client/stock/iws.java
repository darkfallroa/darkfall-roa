// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

class iws
implements ndk {
    final /* synthetic */ iwr asmm;

    iws(iwr iwr2) {
        this.asmm = iwr2;
    }

    @Override
    public void observeEvent() {
        if (this.asmm.curj != null) {
            this.asmm.curj.bdx(nfb.brtk.aad(new nly(SFGameTime.getFormatedTimeRemaining(this.asmm.yim()))).fjh());
        }
        this.asmm.wab();
        this.asmm.yip();
    }
}

