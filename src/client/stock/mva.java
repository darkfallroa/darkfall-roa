// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.tools.logviewer.SFLogViewFilter;
import spenefett.tools.logviewer.SFLogViewFilter$CheckTypes;
import spenefett.tools.logviewer.SFLogViewFilter$FilterTypes;

class mva
extends AbstractAction {
    final /* synthetic */ muz bnox;

    mva(muz muz2) {
        this.bnox = muz2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = (String)this.bnox.bnoq.getSelectedItem();
        if (string == null) {
            nhv.aav(5, "AddButton", "actionPerformed() FilterTypeName is invalid");
            return;
        }
        String string2 = (String)this.bnox.bnor.getSelectedItem();
        if (string2 == null) {
            nhv.aav(5, "AddButton", "actionPerformed() CheckTypeName is invalid");
            return;
        }
        int n = SFLogViewFilter.bns((String)this.bnox.bnos.getSelectedItem());
        if (n < 0) {
            nhv.aav(5, "AddButton", "actionPerformed() MinLogLevel is invalid");
            return;
        }
        String string3 = this.bnox.bnot.getText();
        SFLogViewFilter sFLogViewFilter = new SFLogViewFilter();
        sFLogViewFilter.aaa(SFLogViewFilter$FilterTypes.valueOf(string));
        sFLogViewFilter.aaa(SFLogViewFilter$CheckTypes.valueOf(string2));
        sFLogViewFilter.dvf(n);
        sFLogViewFilter.bnp(string3);
        sFLogViewFilter.setEnabled(this.bnox.bnou.isSelected());
        this.bnox.bnop.add(sFLogViewFilter);
        this.bnox.bnow.addElement(sFLogViewFilter);
        this.bnox.bnov.setSelectedIndex(this.bnox.bnop.size() - 1);
    }
}

