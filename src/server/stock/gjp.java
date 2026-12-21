// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class gjp
implements ActionListener {
    final /* synthetic */ bkz abr;

    gjp(bkz bkz2) {
        this.abr = bkz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        jsn jsn2 = new jsn();
        try {
            jsn2.R();
        }
        catch (Exception exception) {
            dkh.c(5, this.getClass().getName(), "createStatesTab() : error reloading attach  point file" + exception);
        }
    }
}

