// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.io.File;
import spenefett.gamelogic.framework.object.ai.ai_tools.SFInventoryFixer;
import spenefett.gamelogic.framework.object.ai.ai_tools.SFInventoryFixer$SFInventoryFixerAction;

class bbt
extends nvb {
    final /* synthetic */ bbs ibp;

    bbt(bbs bbs2) {
        this.ibp = bbs2;
    }

    @Override
    public Object cqc() {
        double d;
        String string = this.ibp.ibn.getText();
        String string2 = string != null && !"".equalsIgnoreCase(string) ? string : null;
        double d2 = d = this.ibp.iax.isEnabled() ? (Double)this.ibp.iax.getValue() : -1.0;
        if (d == 0.0) {
            this.ibp.ibo.setForeground(Color.RED);
            return "Amount cannot be 0(zero)";
        }
        SFInventoryFixer$SFInventoryFixerAction sFInventoryFixer$SFInventoryFixerAction = (SFInventoryFixer$SFInventoryFixerAction)((Object)this.ibp.iaw.getSelectedItem());
        if (this.ibp.ibm.isSelected()) {
            if (this.ibp.iav == null || "".equalsIgnoreCase(this.ibp.iav.getName())) {
                this.ibp.ibo.setForeground(Color.RED);
                return "Missing file name";
            }
            SFInventoryFixer.aab(this.ibp.iav, sFInventoryFixer$SFInventoryFixerAction, string2, d);
        } else if (this.ibp.ibh.isSelected()) {
            if (this.ibp.iav == null || "".equalsIgnoreCase(this.ibp.iav.getName())) {
                this.ibp.ibo.setForeground(Color.RED);
                return "Missing file name";
            }
            SFInventoryFixer.aaa(this.ibp.iav, sFInventoryFixer$SFInventoryFixerAction, string2, d);
        } else {
            File[] fileArray = new File[]{};
            File file = new File(SFInventoryFixer.iam);
            for (File file2 : fileArray = file.listFiles(new bbu(this))) {
                SFInventoryFixer.aaa(file2, sFInventoryFixer$SFInventoryFixerAction, string2, d);
            }
        }
        this.ibp.ibo.setForeground(Color.BLACK);
        return "Done";
    }

    @Override
    public void cqd() {
        this.ibp.ibc.setEnabled(true);
    }
}

