// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class ppp
implements ActionListener {
    final /* synthetic */ ppf cayr;

    ppp(ppf ppf2) {
        this.cayr = ppf2;
    }

    @Override
    public final void actionPerformed(ActionEvent actionEvent) {
        this.cayr.edt(Integer.parseInt((String)this.cayr.cayf.prk()));
    }
}

