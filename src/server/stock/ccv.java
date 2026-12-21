// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ccv
implements ActionListener {
    final /* synthetic */ geo dyL;

    ccv(geo geo2) {
        this.dyL = geo2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        geo.c(this.dyL, actionEvent);
    }
}

