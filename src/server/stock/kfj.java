// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.io.File;
import spenefett.gamelogic.framework.object.ai.ai_tools.SFInventoryFixer$SFInventoryFixerAction;

class kfj
extends ahe {
    final /* synthetic */ euo fTM;

    kfj(euo euo2) {
        this.fTM = euo2;
    }

    @Override
    public Object a() {
        double d2;
        String string = euo.f(this.fTM).getText();
        String string2 = string != null && !"".equalsIgnoreCase(string) ? string : null;
        double d3 = d2 = euo.k(this.fTM).isEnabled() ? (Double)euo.k(this.fTM).getValue() : -1.0;
        if (d2 == 0.0) {
            euo.l(this.fTM).setForeground(Color.RED);
            return "Amount cannot be 0(zero)";
        }
        SFInventoryFixer$SFInventoryFixerAction sFInventoryFixer$SFInventoryFixerAction = (SFInventoryFixer$SFInventoryFixerAction)((Object)euo.c(this.fTM).getSelectedItem());
        if (euo.i(this.fTM).isSelected()) {
            if (euo.m(this.fTM) == null || "".equalsIgnoreCase(euo.m(this.fTM).getName())) {
                euo.l(this.fTM).setForeground(Color.RED);
                return "Missing file name";
            }
            cok.b(euo.m(this.fTM), sFInventoryFixer$SFInventoryFixerAction, string2, d2);
        } else if (euo.h(this.fTM).isSelected()) {
            if (euo.m(this.fTM) == null || "".equalsIgnoreCase(euo.m(this.fTM).getName())) {
                euo.l(this.fTM).setForeground(Color.RED);
                return "Missing file name";
            }
            cok.a(euo.m(this.fTM), sFInventoryFixer$SFInventoryFixerAction, string2, d2);
        } else {
            File[] fileArray = new File[]{};
            File file = new File(cok.dRy);
            for (File file2 : fileArray = file.listFiles(new hp(this))) {
                cok.a(file2, sFInventoryFixer$SFInventoryFixerAction, string2, d2);
            }
        }
        euo.l(this.fTM).setForeground(Color.BLACK);
        return "Done";
    }

    @Override
    public void finished() {
        euo.a(this.fTM).setEnabled(true);
    }
}

