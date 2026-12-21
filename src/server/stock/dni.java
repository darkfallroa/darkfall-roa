// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class dni
implements ActionListener {
    final /* synthetic */ hff ewR;

    dni(hff hff2) {
        this.ewR = hff2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        hff.a(this.ewR, actionEvent);
    }
}

