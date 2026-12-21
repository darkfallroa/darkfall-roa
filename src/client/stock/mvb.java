// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.tools.logviewer.SFLogViewFilter;
import spenefett.tools.logviewer.SFLogViewFilter$CheckTypes;
import spenefett.tools.logviewer.SFLogViewFilter$FilterTypes;

class mvb
extends AbstractAction {
    final /* synthetic */ muz bnoy;

    mvb(muz muz2) {
        this.bnoy = muz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        SFLogViewFilter sFLogViewFilter = (SFLogViewFilter)this.bnoy.bnov.getSelectedValue();
        if (sFLogViewFilter == null) {
            return;
        }
        String string = (String)this.bnoy.bnoq.getSelectedItem();
        if (string == null) {
            nhv.aav(5, "ChangeButton", "actionPerformed() FilterTypeName is invalid");
            return;
        }
        String string2 = (String)this.bnoy.bnor.getSelectedItem();
        if (string2 == null) {
            nhv.aav(5, "ChangeButton", "actionPerformed() CheckTypeName is invalid");
            return;
        }
        int n = SFLogViewFilter.bns((String)this.bnoy.bnos.getSelectedItem());
        if (n < 0) {
            nhv.aav(5, "ChangeButton", "actionPerformed() MinLogLevel is invalid");
            return;
        }
        String string3 = this.bnoy.bnot.getText();
        sFLogViewFilter.aaa(SFLogViewFilter$FilterTypes.valueOf(string));
        sFLogViewFilter.aaa(SFLogViewFilter$CheckTypes.valueOf(string2));
        sFLogViewFilter.dvf(n);
        sFLogViewFilter.bnp(string3);
        sFLogViewFilter.setEnabled(this.bnoy.bnou.isSelected());
        int n2 = this.bnoy.bnov.getSelectedIndex();
        this.bnoy.bnow.removeElementAt(n2);
        this.bnoy.bnow.add(n2, sFLogViewFilter);
        this.bnoy.bnov.setSelectedIndex(n2);
    }
}

