// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import java.awt.Point;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

class cdk
extends ComponentAdapter {
    final /* synthetic */ frh aNM;

    cdk(frh frh2) {
        this.aNM = frh2;
    }

    @Override
    public void componentMoved(ComponentEvent componentEvent) {
        super.componentMoved(componentEvent);
        act.ahi = new Point(this.aNM.getLocation());
    }

    @Override
    public void componentResized(ComponentEvent componentEvent) {
        act.MainWindowSize = new Dimension(this.aNM.getSize());
    }
}

