// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayDeque;
import spenefett.gui.darkfall.components.SFComponentInventory;

public class qjz
implements ndk {
    final /* synthetic */ ArrayDeque cfkn;
    final /* synthetic */ double cfko;
    final /* synthetic */ SFComponentInventory cfkp;

    public qjz(SFComponentInventory sFComponentInventory, ArrayDeque arrayDeque, double d) {
        this.cfkp = sFComponentInventory;
        this.cfkn = arrayDeque;
        this.cfko = d;
    }

    @Override
    public void observeEvent() {
        this.cfkp.aaa(this.cfkn, this.cfko);
    }
}

