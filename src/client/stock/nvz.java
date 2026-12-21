// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

class nvz
extends WindowAdapter {
    final /* synthetic */ nvt bwbh;

    nvz(nvt nvt2) {
        this.bwbh = nvt2;
    }

    @Override
    public void windowClosing(WindowEvent windowEvent) {
        this.bwbh.teb();
    }
}

