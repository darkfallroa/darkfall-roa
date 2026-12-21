// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class jwb
extends JTabbedPane {
    public jwb(boolean bl2) {
        System.out.println("*** Power User :" + bl2);
        if (!bl2) {
            this.setEnabled(false);
        }
    }

    public void a(String string, JPanel jPanel) {
        this.addTab(string, jPanel);
    }

    public void bVo() {
        if (this.bVq()) {
            int n2 = this.getSelectedIndex();
            if (n2 < this.getTabCount() - 1) {
                int n3 = n2 + 1;
                this.setSelectedIndex(n3);
            } else {
                this.setSelectedIndex(0);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Validation Failed.\nPlease Check if Everything Filled Correctly", "Error", 0);
        }
    }

    public void bVp() {
        int n2 = this.getSelectedIndex();
        if (n2 > 0) {
            int n3 = n2 - 1;
            this.setSelectedIndex(n3);
        }
    }

    private boolean bVq() {
        return true;
    }

    public boolean bVr() {
        return this.getSelectedIndex() == this.getTabCount() - 1;
    }
}

