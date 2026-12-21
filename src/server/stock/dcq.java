// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class dcq
implements ActionListener {
    final /* synthetic */ erv eox;

    dcq(erv erv2) {
        this.eox = erv2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        erv.f(this.eox, actionEvent);
    }
}

