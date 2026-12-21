// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.util.Map;
import javax.swing.AbstractAction;
import javax.swing.JOptionPane;

class hwu
extends AbstractAction {
    final /* synthetic */ hhn iDy;

    hwu(hhn hhn2, String string) {
        this.iDy = hhn2;
        super(string);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Object[] objectArray = hhn.i(this.iDy);
        String string = (String)JOptionPane.showInputDialog(this.iDy, "Select PaperdollItemMap", "Select Map", 3, null, objectArray, hhn.h(this.iDy));
        if (string == null) {
            return;
        }
        Integer n2 = (Integer)hsj.bwe().get(string);
        if (n2 == null) {
            dkh.c(5, "SFPaperDollTreeView.SelectPaperdollItemMap", "actionPerformed() No resourcetype was mapped to filename '" + string + "'");
            return;
        }
        int n3 = n2;
        Map map2 = hsj.AL(n3);
        if (map2 == null) {
            dkh.c(5, "SFPaperDollTreeView.SelectPaperdollItemMap", "actionPerformed() No PaperdollItemMap was mapped to resourcetype '" + hhn.a(this.iDy).getName(n3) + "'");
            return;
        }
        boolean bl2 = hhn.a(this.iDy).b(n3, lft.kYX, false);
        this.iDy.a(n3, string, map2, bl2);
    }
}

