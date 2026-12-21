// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class flu
implements ActionListener {
    final /* synthetic */ bbl ggz;

    flu(bbl bbl2) {
        this.ggz = bbl2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        this.ggz.dispose();
    }
}

