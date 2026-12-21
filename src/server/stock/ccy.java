// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ccy
implements ActionListener {
    final /* synthetic */ geo dyL;

    ccy(geo geo2) {
        this.dyL = geo2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        geo.a(this.dyL, actionEvent);
    }
}

