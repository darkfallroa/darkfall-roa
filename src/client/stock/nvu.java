// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

class nvu
extends ComponentAdapter {
    final /* synthetic */ nvt bwau;

    nvu(nvt nvt2) {
        this.bwau = nvt2;
    }

    @Override
    public void componentMoved(ComponentEvent componentEvent) {
        super.componentMoved(componentEvent);
        SFWorldbuilderGlobals.bvyb = new Point(this.bwau.getLocation());
    }

    @Override
    public void componentResized(ComponentEvent componentEvent) {
        SFWorldbuilderGlobals.MainWindowSize = new Dimension(this.bwau.getSize());
    }
}

