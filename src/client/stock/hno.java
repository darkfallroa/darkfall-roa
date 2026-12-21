// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;

class hno
implements ndk {
    final /* synthetic */ hnl amby;

    hno(hnl hnl2) {
        this.amby = hnl2;
    }

    @Override
    public void observeEvent() {
        int n = this.amby.amay.bbks.pca();
        if (n == -1) {
            return;
        }
        String string = this.amby.amay.bbll.diy(n);
        SFItemListSortAndFilterFactory$ItemListOperationType sFItemListSortAndFilterFactory$ItemListOperationType = SFItemListSortAndFilterFactory$ItemListOperationType.fromLabel(string);
        if (sFItemListSortAndFilterFactory$ItemListOperationType == null) {
            return;
        }
        jcu jcu2 = SFItemListSortAndFilterFactory.aaa(sFItemListSortAndFilterFactory$ItemListOperationType);
        if (jcu2 == null) {
            return;
        }
        this.amby.amak.opn().aaa(jcu2);
        this.amby.mbg();
    }
}

