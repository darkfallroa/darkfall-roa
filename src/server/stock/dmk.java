// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import spenefett.tools.logviewer.SFLogViewFilter$CheckTypes;
import spenefett.tools.logviewer.SFLogViewFilter$FilterTypes;

class dmk
extends AbstractAction {
    final /* synthetic */ cvi evC;

    dmk(cvi cvi2) {
        this.evC = cvi2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        String string = (String)cvi.a(this.evC).getSelectedItem();
        if (string == null) {
            dkh.c(5, "AddButton", "actionPerformed() FilterTypeName is invalid");
            return;
        }
        String string2 = (String)cvi.b(this.evC).getSelectedItem();
        if (string2 == null) {
            dkh.c(5, "AddButton", "actionPerformed() CheckTypeName is invalid");
            return;
        }
        int n2 = eoe.ih((String)cvi.c(this.evC).getSelectedItem());
        if (n2 < 0) {
            dkh.c(5, "AddButton", "actionPerformed() MinLogLevel is invalid");
            return;
        }
        String string3 = cvi.d(this.evC).getText();
        eoe eoe2 = new eoe();
        eoe2.a(SFLogViewFilter$FilterTypes.valueOf(string));
        eoe2.a(SFLogViewFilter$CheckTypes.valueOf(string2));
        eoe2.qX(n2);
        eoe2.setExpression(string3);
        eoe2.setEnabled(cvi.e(this.evC).isSelected());
        cvi.f(this.evC).add(eoe2);
        cvi.g(this.evC).addElement(eoe2);
        cvi.h(this.evC).setSelectedIndex(cvi.f(this.evC).size() - 1);
    }
}

