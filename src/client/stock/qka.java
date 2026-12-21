// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayDeque;
import spenefett.gui.darkfall.components.SFComponentInventory;

public class qka
implements ndk {
    final /* synthetic */ ArrayDeque cfkq;
    final /* synthetic */ double cfkr;
    final /* synthetic */ SFComponentInventory cfks;

    public qka(SFComponentInventory sFComponentInventory, ArrayDeque arrayDeque, double d) {
        this.cfks = sFComponentInventory;
        this.cfkq = arrayDeque;
        this.cfkr = d;
    }

    @Override
    public void observeEvent() {
        this.cfks.aaa(this.cfkq, this.cfkr);
    }
}

