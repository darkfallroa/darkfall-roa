// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.tools.logviewer.SFLogViewFilter;

class mvc
extends AbstractAction {
    final /* synthetic */ muz bnoz;

    mvc(muz muz2) {
        this.bnoz = muz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        SFLogViewFilter sFLogViewFilter = (SFLogViewFilter)this.bnoz.bnov.getSelectedValue();
        if (sFLogViewFilter == null) {
            return;
        }
        int n = this.bnoz.bnov.getSelectedIndex();
        this.bnoz.bnop.remove(n);
        this.bnoz.bnow.remove(n);
    }
}

