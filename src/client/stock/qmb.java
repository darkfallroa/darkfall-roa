// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentInventory;

class qmb
implements ndk {
    final /* synthetic */ hus[] cfsj;
    final /* synthetic */ SFComponentInventory cfsk;
    final /* synthetic */ jux cfsl;

    qmb(jux jux2, hus[] husArray, SFComponentInventory sFComponentInventory) {
        this.cfsl = jux2;
        this.cfsj = husArray;
        this.cfsk = sFComponentInventory;
    }

    @Override
    public void observeEvent() {
        qkb.aaa(jux.aae(this.cfsl), this.cfsj[0], this.cfsk);
    }
}

