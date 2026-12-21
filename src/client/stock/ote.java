// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ote
implements ActionListener {
    final /* synthetic */ osn byqp;

    ote(osn osn2) {
        this.byqp = osn2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.byqp.bypq.auh(this.byqp.bypt.isSelected());
        this.byqp.tri();
    }
}

