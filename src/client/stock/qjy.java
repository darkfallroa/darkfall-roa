// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;

public class qjy
implements Runnable {
    final /* synthetic */ hsc[] cfkl;
    final /* synthetic */ hsc cfkm;

    public qjy(SFComponentInventory sFComponentInventory, hsc[] hscArray, hsc hsc2) {
        this.cfkl = hscArray;
        this.cfkm = hsc2;
    }

    @Override
    public void run() {
        SFGuiManagerDarkfall.aoff.aaa(this.cfkl, this.cfkm);
    }
}

