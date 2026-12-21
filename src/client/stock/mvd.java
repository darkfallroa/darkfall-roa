// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.tools.logviewer.SFLogViewFilter;

class mvd
extends AbstractAction {
    final /* synthetic */ muz bnpa;

    mvd(muz muz2) {
        this.bnpa = muz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        SFLogViewFilter[] sFLogViewFilterArray = this.bnpa.bnop.toArray(new SFLogViewFilter[this.bnpa.bnop.size()]);
        this.bnpa.bnoo.aaa(sFLogViewFilterArray);
        this.bnpa.setVisible(false);
    }
}

