// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ccw
implements ActionListener {
    final /* synthetic */ geo dyL;

    ccw(geo geo2) {
        this.dyL = geo2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        geo.d(this.dyL, actionEvent);
    }
}

