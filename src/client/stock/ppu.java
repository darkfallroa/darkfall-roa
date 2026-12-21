// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

class ppu
implements ChangeListener {
    private nwe bwge;

    public ppu(ppq ppq2, nwe nwe2) {
        this.bwge = nwe2;
    }

    @Override
    public final void stateChanged(ChangeEvent changeEvent) {
        Color color = this.bwge.getColor();
    }
}

