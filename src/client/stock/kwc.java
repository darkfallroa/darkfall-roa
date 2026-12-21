// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IObserverTableHeaderButton;

class kwc
implements IObserverTableHeaderButton {
    final /* synthetic */ kwb bami;

    kwc(kwb kwb2) {
        this.bami = kwb2;
    }

    @Override
    public void aaa(int n, IObserverTableHeaderButton.SortOrder sortOrder) {
        for (kwd kwd2 : this.bami.bamf) {
            if (kwd2.ppv() == n) continue;
            kwd2.reset();
        }
        this.bami.bamg.aab(n, sortOrder);
    }
}

