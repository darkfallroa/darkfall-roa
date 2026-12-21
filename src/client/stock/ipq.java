// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFIObserverForItemsMarket$Type;

class ipq
implements ndk {
    final /* synthetic */ ipi arlc;

    ipq(ipi ipi2) {
        this.arlc = ipi2;
    }

    @Override
    public void observeEvent() {
        this.arlc.aaa(SFIObserverForItemsMarket$Type.Buy);
    }
}

