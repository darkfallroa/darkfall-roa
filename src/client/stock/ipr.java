// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFIObserverForItemsMarket$Type;

class ipr
implements ndk {
    final /* synthetic */ ipi arlf;

    ipr(ipi ipi2) {
        this.arlf = ipi2;
    }

    @Override
    public void observeEvent() {
        this.arlf.aaa(SFIObserverForItemsMarket$Type.Sell);
    }
}

